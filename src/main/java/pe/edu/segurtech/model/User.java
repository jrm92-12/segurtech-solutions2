package pe.edu.segurtech.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_usuario")
  Long id;

  @Column(unique = true, nullable = false)
  String username;

  @Column(unique = true, nullable = false)
  String email;

  @Column(name = "nombres", nullable = false)
  String nombres;

  @Column(name = "apellidos", nullable = false)
  String apellidos;

  @Column(name = "dni_cifrado", nullable = false, length = 512)
  String dniCifrado;

  @Column(name = "telefono_cifrado", nullable = false, length = 512)
  String telefonoCifrado;

  @Column(name = "direccion_cifrada", nullable = false, length = 512)
  String direccionCifrada;

  @Column(name = "fecha_nacimiento", nullable = false)
  LocalDate fechaNacimiento;

  @Column(name = "password_hash", nullable = false)
  String passwordHash;

  @Column(nullable = false)
  String estado = "ACTIVO";

  @Column(name = "intentos_fallidos")
  int failedAttempts;

  @Column(name = "cuenta_bloqueada")
  boolean blocked;
}
