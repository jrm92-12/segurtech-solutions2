package pe.edu.segurtech.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.segurtech.model.AuditEvent;
import pe.edu.segurtech.repository.AuditEventRepository;

@Service
@RequiredArgsConstructor
public class AuditService {
  private final AuditEventRepository repository;

  public void record(
      String actor, String action, String target, String detail, String level, String ip) {
    AuditEvent e = new AuditEvent();
    e.setActor(actor);
    e.setAction(action);
    e.setTarget(target);
    e.setDetail(detail);
    e.setLevel(level);
    e.setOriginIp(ip);
    repository.save(e);
  }
}
