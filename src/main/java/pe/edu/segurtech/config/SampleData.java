package pe.edu.segurtech.config;

import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import pe.edu.segurtech.model.FinancialAccount;
import pe.edu.segurtech.model.User;
import pe.edu.segurtech.repository.FinancialAccountRepository;
import pe.edu.segurtech.repository.UserRepository;
import pe.edu.segurtech.security.EncryptionService;

@Configuration
public class SampleData {
  @Bean
  CommandLineRunner seed(
      UserRepository users,
      FinancialAccountRepository accounts,
      PasswordEncoder encoder,
      EncryptionService encryption) {
    return args -> {
      if (users.count() > 0) return;
      User carlos = new User();
      carlos.setUsername("Carlos Mendoza");
      carlos.setEmail("carlosmendoza@segurtech.test");
      carlos.setNombres("Carlos");
      carlos.setApellidos("Mendoza");
      carlos.setDniCifrado(encryption.encrypt("70000001"));
      carlos.setTelefonoCifrado(encryption.encrypt("900000001"));
      carlos.setDireccionCifrada(encryption.encrypt("Av. Central 100"));
      carlos.setFechaNacimiento(java.time.LocalDate.of(1995, 5, 10));
      carlos.setPasswordHash(encoder.encode("ClaveSegura2026!"));
      users.save(carlos);
      User maria = new User();
      maria.setUsername("Maria Salazar");
      maria.setEmail("mariasalazar@segurtech.test");
      maria.setNombres("Maria");
      maria.setApellidos("Salazar");
      maria.setDniCifrado(encryption.encrypt("70000002"));
      maria.setTelefonoCifrado(encryption.encrypt("900000002"));
      maria.setDireccionCifrada(encryption.encrypt("Jr. Los Olivos 200"));
      maria.setFechaNacimiento(java.time.LocalDate.of(1997, 8, 22));
      maria.setPasswordHash(encoder.encode("ClaveSegura2026!"));
      users.save(maria);
      FinancialAccount a = new FinancialAccount();
      a.setUser(carlos);
      a.setAccountNumber("ST100001");
      a.setEncryptedCard("GCM1:pendiente");
      a.setIv("pendiente");
      a.setSaldo(new BigDecimal("2500.00"));
      accounts.save(a);
      FinancialAccount b = new FinancialAccount();
      b.setUser(maria);
      b.setAccountNumber("ST100002");
      b.setEncryptedCard("GCM1:pendiente");
      b.setIv("pendiente");
      b.setSaldo(new BigDecimal("800.00"));
      accounts.save(b);
    };
  }
}
