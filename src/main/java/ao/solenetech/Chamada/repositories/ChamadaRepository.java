package ao.solenetech.Chamada.repositories;

import ao.solenetech.Chamada.entity.Chamada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ChamadaRepository extends JpaRepository<Chamada, UUID> {
    @Query("""
           SELECT c FROM Chamada c
           WHERE c.efectuar.userId = :userId
           OR c.receber.userId = :userId
           """)
    List<Chamada> getChamadasByUserId(@Param("userId") UUID userId);
    @Query("""
           SELECT c FROM Chamada c
           WHERE c.receber.userId = :userId
           """)
    List<Chamada> getChamadasByUserIdReceBidas(@Param("userId") UUID userId);
    @Query("""
           SELECT c FROM Chamada c
           WHERE c.efectuar.userId = :userId
           """)
    List<Chamada> getChamadasByUserIdEfetuadas(@Param("userId") UUID userId);

    @Query("""
           SELECT DISTINCT c FROM Chamada c
           WHERE (c.efectuar.userId = :userId
           OR c.receber.userId = :userId) 
           AND c.chamadaId =:chamadaId
           """)
    Chamada getChamadaByUserId(@Param("userId") UUID userId, @Param("chamadaId") UUID chamadaId);
}
