package pe.edu.segurtech.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class InsufficientBalanceException extends RuntimeException {
  public InsufficientBalanceException() {
    super("Saldo insuficiente para completar la operación.");
  }
}
