package pe.edu.segurtech.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class TransferBusinessException extends RuntimeException {
  public TransferBusinessException(String message) {
    super(message);
  }
}
