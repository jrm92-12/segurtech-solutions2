package pe.edu.segurtech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.segurtech.model.AuditEvent;

public interface AuditEventRepository extends JpaRepository<AuditEvent, Long> {}
