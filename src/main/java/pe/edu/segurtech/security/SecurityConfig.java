package pe.edu.segurtech.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import pe.edu.segurtech.repository.UserRepository;
import pe.edu.segurtech.service.AuditService;

@Configuration
public class SecurityConfig {

  @Bean
  PasswordEncoder passwordEncoder() {
    return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
  }

  @Bean
  UserDetailsService userDetailsService(UserRepository users) {
    return username ->
        users
            .findByUsernameOrEmailIgnoreCase(username, username)
            .map(
                user ->
                    User.withUsername(user.getUsername())
                        .password(user.getPasswordHash())
                        .roles("USER")
                        .disabled(user.isBlocked() || !"ACTIVO".equals(user.getEstado()))
                        .build())
            .orElseThrow(() -> new UsernameNotFoundException("Credenciales inválidas."));
  }

  @Bean
  SecurityFilterChain filterChain(HttpSecurity http, UserRepository users, AuditService audit)
      throws Exception {
    return http.authorizeHttpRequests(
            auth ->
                auth.requestMatchers(
                        "/",
                        "/login",
                        "/crear-cuenta",
                        "/registro",
                        "/registro/**",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/favicon.ico")
                    .permitAll()
                    .anyRequest()
                    .authenticated())
        .formLogin(
            login ->
                login
                    .loginPage("/login")
                    .successHandler(
                        (request, response, authentication) -> {
                          users
                              .findByUsernameOrEmailIgnoreCase(
                                  authentication.getName(), authentication.getName())
                              .ifPresent(
                                  user -> {
                                    user.setFailedAttempts(0);
                                    users.save(user);
                                  });
                          audit.record(
                              authentication.getName(),
                              "LOGIN_CORRECTO",
                              null,
                              "Inicio de sesión.",
                              "INFO",
                              request.getRemoteAddr());
                          response.sendRedirect("/dashboard");
                        })
                    .failureHandler(
                        (request, response, exception) -> {
                          String username = request.getParameter("username");
                          String[] destination = {"/login?error"};
                          users
                              .findByUsernameOrEmailIgnoreCase(
                                  username == null ? "" : username,
                                  username == null ? "" : username)
                              .ifPresent(
                                  user -> {
                                    int attempts = user.getFailedAttempts() + 1;
                                    user.setFailedAttempts(attempts);
                                    if (attempts >= 5) {
                                      user.setBlocked(true);
                                      user.setEstado("BLOQUEADA");
                                      destination[0] = "/login?locked";
                                    }
                                    users.save(user);
                                    audit.record(
                                        user.getUsername(),
                                        attempts >= 5 ? "CUENTA_BLOQUEADA" : "LOGIN_FALLIDO",
                                        null,
                                        attempts >= 5
                                            ? "Cuenta bloqueada por cinco intentos fallidos."
                                            : "Credenciales rechazadas.",
                                        "WARN",
                                        request.getRemoteAddr());
                                  });
                          response.sendRedirect(destination[0]);
                        })
                    .permitAll())
        .logout(
            logout ->
                logout
                    .addLogoutHandler(
                        (request, response, authentication) -> {
                          if (authentication != null) {
                            audit.record(
                                authentication.getName(),
                                "LOGOUT",
                                null,
                                "Cierre de sesión.",
                                "INFO",
                                request.getRemoteAddr());
                          }
                        })
                    .logoutSuccessUrl("/login?logout")
                    .permitAll())
        .build();
  }
}
