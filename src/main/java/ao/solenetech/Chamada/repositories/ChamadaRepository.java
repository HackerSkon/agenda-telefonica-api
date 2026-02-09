package ao.solenetech.Chamada.repositories;

import ao.solenetech.Chamada.entity.Chamada;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ChamadaRepository extends JpaRepository<Chamada, UUID> {
}
