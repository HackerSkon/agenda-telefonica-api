package ao.solenetech.Chamada.repositories;

import ao.solenetech.Chamada.entity.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ContactoRepository extends JpaRepository<Contacto, UUID> {
}
