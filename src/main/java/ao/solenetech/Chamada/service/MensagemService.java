package ao.solenetech.Chamada.service;

import ao.solenetech.Chamada.Dto.CreatMensagemDto;
import ao.solenetech.Chamada.Dto.CreateMessagemUserDto;
import ao.solenetech.Chamada.Dto.UpdateMensagem;
import ao.solenetech.Chamada.entity.Mensagem;
import ao.solenetech.Chamada.entity.User;
import ao.solenetech.Chamada.repositories.MensagemRepository;
import ao.solenetech.Chamada.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class MensagemService {
    private MensagemRepository mensagemRepository;
    private UserRepository userRepository;

    public Mensagem create(CreatMensagemDto creatMensagemDto) {
        User enviar = userRepository.findById(creatMensagemDto.enviar())
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));

        User receber = userRepository.findById(creatMensagemDto.receber())
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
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

    public Mensagem createMensagemUser(String userId, CreateMessagemUserDto createMessagemUserDto) {
        var enviar = userRepository.findById(UUID.fromString(userId))
                .orElseThrow(()-> new RuntimeException("Usuario não encontrado"));
        var  receber = userRepository.findById(UUID.fromString(userId))
                .orElseThrow(()-> new RuntimeException("Usuario não encontrado"));

        Mensagem mensagem = new Mensagem(
                null,
                enviar,
                receber,
                createMessagemUserDto.numero(),
                createMessagemUserDto.texto()
        );
        return mensagemRepository.save(mensagem);
    }

    public Optional<Mensagem> getMensagemUser(UUID userId, UUID mensagemId) {
        return  mensagemRepository.findByUserMessage(userId, mensagemId);
    }

    public Mensagem updateMensagemUser(String userId, String mensagemId, UpdateMensagem updateMensagem) {
        var mensagem = mensagemRepository.findByUserMessage(UUID.fromString(userId),UUID.fromString(mensagemId))
                .orElseThrow(()-> new RuntimeException("mensagem nao encontrada"));
        if(!updateMensagem.texto().isEmpty())
            mensagem.setTexto(updateMensagem.texto());
        return mensagemRepository.save(mensagem);
    }
}
