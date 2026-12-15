package pe.edu.segurtech.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.*;

@Entity
@Table(name = "cuentas_financieras")
@Getter
@Setter
@NoArgsConstructor
public class FinancialAccount {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_cuenta")
  Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_usuario")
  User user;

  @Column(name = "numero_cuenta", unique = true)
  String accountNumber;

  @Column(name = "tarjeta_asociada_cifrada")
  String encryptedCard;

  @Column(name = "vector_inicializacion_tarjeta")
  String iv;

  BigDecimal saldo = BigDecimal.ZERO;
  String estado = "HABILITADA";
}
