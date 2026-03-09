package ao.solenetech.Chamada.service;

import ao.solenetech.Chamada.Dto.CreateChamadaDto;
import ao.solenetech.Chamada.entity.Chamada;
import ao.solenetech.Chamada.repositories.ChamadaRepository;
import ao.solenetech.Chamada.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ChamadaService {
    private ChamadaRepository chamadaRepository;
    private UserService userService;
    private UserRepository userRepository;

    public List<Chamada> getChamadasUser(String userId) {
        return chamadaRepository.getChamadasByUserId(UUID.fromString(userId));
    }

    public Chamada addChamada(String userId, CreateChamadaDto createChamadaDto) {
        var efetuar = userService.getUserById(userId)
                .orElseThrow(()-> new RuntimeException("User não encontrado"));
        var receber= userService.getUserById(createChamadaDto.receber())
                .orElseThrow(()-> new RuntimeException("User não encontrado"));
        Chamada chamada = new Chamada(
                null,
                efetuar,
                receber,
                createChamadaDto.status(),
                createChamadaDto.numero()
        );
        return chamadaRepository.save(chamada);
    }

    public List<Chamada> getChamadasUserRecebidas(String userId) {
        return chamadaRepository.getChamadasByUserIdReceBidas(UUID.fromString(userId));
    }
    public List<Chamada> getChamadasUserEfetuadas(String userId) {
        return chamadaRepository.getChamadasByUserIdEfetuadas(UUID.fromString(userId));
    }

    public Chamada getChamadaUser(String userId, String chamadaId) {
        return chamadaRepository.getChamadaByUserId(UUID.fromString(userId), UUID.fromString(chamadaId));
    }

    public void deleteChamadaUser(String userId, String chamadaId) {
        var chamada =chamadaRepository.getChamadaByUserId(UUID.fromString(userId), UUID.fromString(chamadaId));
        if(chamada != null) {
            chamadaRepository.delete(chamada);
        }
    }
}
