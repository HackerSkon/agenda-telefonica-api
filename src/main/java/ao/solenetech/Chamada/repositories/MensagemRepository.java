package ao.solenetech.Chamada.repositories;

import ao.solenetech.Chamada.entity.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MensagemRepository extends JpaRepository<Mensagem, UUID> {
    List<Mensagem> findByEnviarUserId(UUID userId);
    List<Mensagem> findByReceberUserId(UUID userId);
    @Query("""
           SELECT m FROM Mensagem m
           WHERE m.enviar.userId = :userId
           OR m.receber.userId = :userId
           """)
    List<Mensagem> findAllByUser(UUID userId);
    @Query("""
       SELECT DISTINCT m FROM Mensagem m
       WHERE m.mensagemId = :mensagemId
       AND (m.enviar.userId = :userId OR m.receber.userId = :userId)
       """)
    Optional<Mensagem> findByUserMessage(UUID userId, UUID mensagemId);
}
