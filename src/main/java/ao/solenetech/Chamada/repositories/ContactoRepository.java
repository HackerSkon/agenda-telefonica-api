package ao.solenetech.Chamada.repositories;

import ao.solenetech.Chamada.entity.Contacto;
import ao.solenetech.Chamada.entity.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContactoRepository extends JpaRepository<Contacto, UUID> {
    List<Contacto> findByUserUserId(UUID userId);

    Optional<Contacto> findByUserUserIdAndContactoId(UUID userId,UUID contactoI);
}
