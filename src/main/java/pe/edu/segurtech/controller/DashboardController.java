package pe.edu.segurtech.controller;

import java.security.Principal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pe.edu.segurtech.repository.FinancialAccountRepository;
import pe.edu.segurtech.repository.UserRepository;
import pe.edu.segurtech.service.AccountProvisioningService;
import pe.edu.segurtech.repository.TransferRepository;

@Controller
@RequiredArgsConstructor
public class DashboardController {
  private final FinancialAccountRepository accounts;
  private final UserRepository users;
  private final AccountProvisioningService accountProvisioning;
  private final TransferRepository transfers;

  @GetMapping("/dashboard")
  public String dashboard(Principal principal, Model model) {
    var user = users.findByUsernameOrEmailIgnoreCase(principal.getName(), principal.getName())
        .orElseThrow();
    accountProvisioning.ensureAccount(user);
    model.addAttribute("username", user.getUsername());
    model.addAttribute("accounts", accounts.findByUserUsername(user.getUsername()));
    model.addAttribute(
        "transfers",
        transfers.findMovementsForUser(user.getUsername()));
    return "dashboard/main";
  }
}
