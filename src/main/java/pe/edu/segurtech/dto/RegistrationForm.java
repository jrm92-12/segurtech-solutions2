package pe.edu.segurtech.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistrationForm {
  @NotBlank
  @Size(max = 80)
  private String nombres;

  @NotBlank
  @Size(max = 100)
  private String apellidos;

  @NotBlank
  @Size(min = 5, max = 50)
  private String username;

  @NotBlank
  @Email
  @Size(max = 100)
  private String email;

  @NotBlank
  @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 dígitos.")
  private String dni;

  @NotBlank
  @Pattern(regexp = "\\d{9}", message = "El teléfono debe tener 9 dígitos.")
  private String telefono;

  @NotBlank
  @Size(max = 180)
  private String direccion;

  @NotNull(message = "Indica tu fecha de nacimiento.")
  @Past(message = "La fecha de nacimiento debe ser válida.")
  private LocalDate fechaNacimiento;

  @NotBlank
  @Size(min = 10, max = 72)
  private String password;

  @NotBlank private String confirmPassword;

  private String captchaToken;
}
