package ao.solenetech.Chamada.repositories;

import ao.solenetech.Chamada.entity.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MensagemRepository extends JpaRepository<Mensagem, UUID> {
    List<Mensagem> findByEnviarUserId(UUID userId);
    List<Mensagem> findByReceberUserId(UUID userId);
}
