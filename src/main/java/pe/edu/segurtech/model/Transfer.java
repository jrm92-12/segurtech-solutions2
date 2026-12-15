package pe.edu.segurtech.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.*;

@Entity
@Table(name = "transferencias")
@Getter
@Setter
@NoArgsConstructor
public class Transfer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_transferencia")
  private Long id;

  @ManyToOne
  @JoinColumn(name = "id_cuenta_origen")
  private FinancialAccount source;

  @ManyToOne
  @JoinColumn(name = "id_cuenta_destino")
  private FinancialAccount destination;

  @Column(name = "monto")
  private BigDecimal amount;

  @Column(name = "descripcion_cifrada")
  private String encryptedDescription;

  @Column(name = "fecha_operacion")
  private Instant createdAt = Instant.now();

  @Column(name = "ip_origen")
  private String originIp;

  @Column(name = "estado_operacion")
  private String status;
}
