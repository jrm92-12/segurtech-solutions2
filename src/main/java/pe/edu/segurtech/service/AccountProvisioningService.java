package pe.edu.segurtech.service;

import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.segurtech.model.FinancialAccount;
import pe.edu.segurtech.model.User;
import pe.edu.segurtech.repository.FinancialAccountRepository;
import pe.edu.segurtech.security.EncryptionService;

@Service
@RequiredArgsConstructor
public class AccountProvisioningService {
  private final FinancialAccountRepository accounts;
  private final EncryptionService encryption;

  @Transactional
  public FinancialAccount ensureAccount(User user) {
    return accounts.findByUserUsername(user.getUsername()).stream()
        .findFirst()
        .orElseGet(() -> createAccount(user));
  }

  private FinancialAccount createAccount(User user) {
    FinancialAccount account = new FinancialAccount();
    account.setUser(user);
    account.setAccountNumber(String.format("ST%06d", user.getId()));
    account.setEncryptedCard(encryption.encrypt("0000000000000000"));
    account.setIv("AES-GCM");
    account.setSaldo(new BigDecimal("100.00"));
    account.setEstado("HABILITADA");
    return accounts.save(account);
  }
}
