package pe.edu.segurtech.service;

import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.segurtech.exception.*;
import pe.edu.segurtech.model.*;
import pe.edu.segurtech.repository.*;
import pe.edu.segurtech.security.EncryptionService;

@Service
@RequiredArgsConstructor
public class TransferService {
  private final FinancialAccountRepository accounts;
  private final TransferRepository transfers;
  private final EncryptionService crypto;
  private final AuditService audit;

  @Transactional
  public void transfer(
      String username,
      String sourceNumber,
      String destinationNumber,
      BigDecimal amount,
      String description,
      String ip) {
    if (amount == null || amount.signum() <= 0)
      throw new TransferBusinessException("El monto debe ser mayor que cero.");
    if (sourceNumber.equals(destinationNumber))
      throw new TransferBusinessException("La cuenta origen y destino deben ser diferentes.");
    FinancialAccount source =
        accounts
            .findByAccountNumber(sourceNumber)
            .orElseThrow(() -> new TransferBusinessException("La cuenta origen no existe."));
    FinancialAccount dest =
        accounts
            .findByAccountNumber(destinationNumber)
            .orElseThrow(() -> new TransferBusinessException("La cuenta destino no existe."));
    if (!source.getUser().getUsername().equals(username))
      throw new TransferBusinessException("No tienes permiso sobre la cuenta origen.");
    if (!"HABILITADA".equals(source.getEstado()) || !"HABILITADA".equals(dest.getEstado()))
      throw new TransferBusinessException("Una de las cuentas no está habilitada.");
    if (source.getSaldo().compareTo(amount) < 0) throw new InsufficientBalanceException();
    source.setSaldo(source.getSaldo().subtract(amount));
    dest.setSaldo(dest.getSaldo().add(amount));
    Transfer t = new Transfer();
    t.setSource(source);
    t.setDestination(dest);
    t.setAmount(amount);
    t.setEncryptedDescription(crypto.encrypt(description == null ? "" : description));
    t.setOriginIp(ip);
    t.setStatus("EXITOSA");
    transfers.save(t);
    accounts.save(source);
    accounts.save(dest);
    audit.record(
        username,
        "TRANSFERENCIA_EXITOSA",
        sourceNumber + " -> " + destinationNumber,
        "Transferencia registrada por " + amount + ".",
        "INFO",
        ip);
  }
}
