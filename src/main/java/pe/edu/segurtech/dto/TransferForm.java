package pe.edu.segurtech.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
public class TransferForm {
  @NotBlank private String sourceAccount;
  @NotBlank private String destinationAccount;

  @NotNull
  @DecimalMin("0.01")
  private BigDecimal amount;

  @Size(max = 500)
  private String description;
}
