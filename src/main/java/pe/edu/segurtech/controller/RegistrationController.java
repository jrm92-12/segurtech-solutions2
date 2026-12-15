package pe.edu.segurtech.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import pe.edu.segurtech.dto.RegistrationForm;
import pe.edu.segurtech.model.User;
import pe.edu.segurtech.repository.UserRepository;
import pe.edu.segurtech.security.CaptchaService;
import pe.edu.segurtech.security.EncryptionService;
import pe.edu.segurtech.service.AccountProvisioningService;

@Controller
@RequiredArgsConstructor
public class RegistrationController {
  private final UserRepository users;
  private final PasswordEncoder encoder;
  private final CaptchaService captcha;
  private final EncryptionService encryption;
  private final AccountProvisioningService accountProvisioning;
  @Value("${app.captcha.enabled:false}")
  private boolean captchaEnabled;

  @Value("${app.captcha.site-key:}")
  private String captchaSiteKey;

  @GetMapping({"/registro", "/css/crear-cuenta"})
  public String form(Model model) {
    model.addAttribute("registrationForm", new RegistrationForm());
    model.addAttribute("captchaEnabled", captchaEnabled);
    model.addAttribute("captchaSiteKey", captchaSiteKey);
    return "auth/register";
  }

  @PostMapping({"/registro", "/css/crear-cuenta"})
  public String register(@Valid @ModelAttribute RegistrationForm form, BindingResult errors,
      HttpServletRequest request, Model model) {
    if (!captcha.isValid(form.getCaptchaToken(), request.getRemoteAddr())) {
      errors.reject("captcha", "Confirma que no eres un robot para continuar.");
    }
    if (!form.getPassword().equals(form.getConfirmPassword())) {
      errors.rejectValue("confirmPassword", "mismatch", "Las contraseñas no coinciden.");
    }
    if (users.findByUsername(form.getUsername().trim()).isPresent()) {
      errors.rejectValue("username", "duplicate", "Ese usuario ya está registrado.");
    }
    if (users.existsByEmailIgnoreCase(form.getEmail().trim())) {
      errors.rejectValue("email", "duplicate", "Ese correo ya está registrado.");
    }
    if (errors.hasErrors()) {
      model.addAttribute("captchaEnabled", captchaEnabled);
      model.addAttribute("captchaSiteKey", captchaSiteKey);
      return "auth/register";
    }
    User user = new User();
    user.setNombres(form.getNombres().trim());
    user.setApellidos(form.getApellidos().trim());
    user.setUsername(form.getUsername().trim());
    user.setEmail(form.getEmail().trim().toLowerCase());
    user.setDniCifrado(encryption.encrypt(form.getDni().trim()));
    user.setTelefonoCifrado(encryption.encrypt(form.getTelefono().trim()));
    user.setDireccionCifrada(encryption.encrypt(form.getDireccion().trim()));
    user.setFechaNacimiento(form.getFechaNacimiento());
    user.setPasswordHash(encoder.encode(form.getPassword()));
    User saved = users.save(user);
    accountProvisioning.ensureAccount(saved);
    return "redirect:/login?registered";
  }
}
