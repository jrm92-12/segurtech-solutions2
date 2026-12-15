package pe.edu.segurtech.exception;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(InsufficientBalanceException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public String insufficientBalance(InsufficientBalanceException exception, Model model) {
    return controlledError(model, "Operación no realizada", exception.getMessage(), 409);
  }

  @ExceptionHandler(TransferBusinessException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public String businessError(TransferBusinessException exception, Model model) {
    return controlledError(model, "Revisa la operación", exception.getMessage(), 400);
  }

  @ExceptionHandler(AccessDeniedException.class)
  @ResponseStatus(HttpStatus.FORBIDDEN)
  public String accessDenied(Model model) {
    return controlledError(
        model, "Acceso no permitido", "No tienes permiso para realizar esta acción.", 403);
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public String unexpectedError(Model model) {
    return controlledError(
        model,
        "No podemos completar la operación",
        "Ocurrió un problema. Inténtalo nuevamente en unos momentos.",
        500);
  }

  private String controlledError(Model model, String title, String message, int status) {
    model.addAttribute("errorTitle", title);
    model.addAttribute("errorMessage", message);
    model.addAttribute("errorStatus", status);
    return "error/controlled";
  }
}
