package pe.edu.segurtech.repository;

import java.util.*;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.segurtech.model.Transfer;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
  List<Transfer> findBySourceUserUsernameOrderByCreatedAtDesc(String username);

  @Query(
      "select t from Transfer t "
          + "join fetch t.source source join fetch source.user sourceUser "
          + "join fetch t.destination destination join fetch destination.user destinationUser "
          + "where sourceUser.username = :username or destinationUser.username = :username "
          + "order by t.createdAt desc")
  List<Transfer> findMovementsForUser(@Param("username") String username);
}
