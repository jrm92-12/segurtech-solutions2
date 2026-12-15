package pe.edu.segurtech.model;

import jakarta.persistence.*;
import java.time.Instant;
import lombok.*;

@Entity
@Table(name = "audit_events")
@Getter
@Setter
@NoArgsConstructor
public class AuditEvent {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  String actor;
  String action;
  String target;

  @Column(columnDefinition = "TEXT")
  String detail;

  String level;

  @Column(name = "origin_ip")
  String originIp;

  @Column(name = "created_at")
  Instant createdAt = Instant.now();
}
