package pe.edu.segurtech.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.segurtech.model.*;

public interface FinancialAccountRepository extends JpaRepository<FinancialAccount, Long> {
  List<FinancialAccount> findByUserUsername(String username);

  Optional<FinancialAccount> findByAccountNumber(String number);
}
