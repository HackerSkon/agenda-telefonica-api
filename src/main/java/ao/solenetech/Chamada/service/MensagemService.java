package ao.solenetech.Chamada.service;

import ao.solenetech.Chamada.Dto.CreatMensagemDto;
import ao.solenetech.Chamada.entity.Mensagem;
import ao.solenetech.Chamada.entity.User;
import ao.solenetech.Chamada.repositories.MensagemRepository;
import ao.solenetech.Chamada.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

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
}
