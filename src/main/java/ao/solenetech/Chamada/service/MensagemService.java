package ao.solenetech.Chamada.service;

import ao.solenetech.Chamada.Dto.CreatMensagemDto;
import ao.solenetech.Chamada.entity.Mensagem;
import ao.solenetech.Chamada.entity.User;
import ao.solenetech.Chamada.repositories.MensagemRepository;
import ao.solenetech.Chamada.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class MensagemService {
    private MensagemRepository mensagemRepository;
    private UserRepository userRepository;

    public Mensagem create(CreatMensagemDto creatMensagemDto) {
        User enviar = userRepository.findById(creatMensagemDto.enviar())
                .orElseThrow(() -> new RuntimeException("User not found"));

        User receber = userRepository.findById(creatMensagemDto.receber())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Mensagem mensagem = new Mensagem(
                null,
                enviar,
                receber,
                creatMensagemDto.numero(),
                creatMensagemDto.texto()
        );
        return mensagemRepository.save(mensagem);
    }

    public List<Mensagem> mensagens() {
        return mensagemRepository.findAll();
    }

    public List<Mensagem> mensagensEvviadas(String userId) {
        return mensagemRepository.findByEnviarUserId(UUID.fromString(userId));
    }

    public List<Mensagem> mensagensRecebidas(String userId) {
        return  mensagemRepository.findByReceberUserId(UUID.fromString(userId));
    }

    public List<Mensagem> mensagensUser(String userId) {
        return mensagemRepository.findAllByUser(UUID.fromString(userId));
    }
}
