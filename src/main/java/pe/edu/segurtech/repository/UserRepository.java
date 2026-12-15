package pe.edu.segurtech.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.segurtech.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);

  Optional<User> findByUsernameOrEmailIgnoreCase(String username, String email);

  boolean existsByEmailIgnoreCase(String email);
}
