package pe.edu.segurtech.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.security.Principal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.edu.segurtech.dto.TransferForm;
import pe.edu.segurtech.repository.FinancialAccountRepository;
import pe.edu.segurtech.service.TransferService;

@Controller
@RequiredArgsConstructor
public class TransferController {
  private final FinancialAccountRepository accounts;
  private final TransferService transfers;

  @GetMapping("/transferencias/nueva")
  public String form(Principal principal, Model model) {
    model.addAttribute("accounts", accounts.findByUserUsername(principal.getName()));
    model.addAttribute("transferForm", new TransferForm());
    return "transfer/main";
  }

  @PostMapping("/transferencias")
  public String transfer(
      @Valid @ModelAttribute TransferForm form,
      BindingResult errors,
      Principal principal,
      HttpServletRequest request,
      Model model,
      RedirectAttributes flash) {
    if (errors.hasErrors()) {
      model.addAttribute("accounts", accounts.findByUserUsername(principal.getName()));
      return "transfer/main";
    }
    try {
      transfers.transfer(
          principal.getName(),
          form.getSourceAccount(),
          form.getDestinationAccount(),
          form.getAmount(),
          form.getDescription(),
          request.getRemoteAddr());
      flash.addFlashAttribute("success", "Transferencia realizada con éxito.");
      return "redirect:/dashboard";
    } catch (RuntimeException ex) {
      model.addAttribute("accounts", accounts.findByUserUsername(principal.getName()));
      model.addAttribute("error", ex.getMessage());
      return "transfer/main";
    }
  }
}
