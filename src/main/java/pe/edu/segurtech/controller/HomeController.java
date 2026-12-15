package pe.edu.segurtech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
  @GetMapping({"/", "/login"})
  public String login() {
    return "auth/login";
  }

  @GetMapping("/crear-cuenta")
  public String createAccount() {
    return "redirect:/registro";
  }
}
