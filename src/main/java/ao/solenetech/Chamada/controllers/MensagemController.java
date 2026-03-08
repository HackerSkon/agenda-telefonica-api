package ao.solenetech.Chamada.controllers;

import ao.solenetech.Chamada.Dto.CreatMensagemDto;
import ao.solenetech.Chamada.Dto.CreateMessagemUserDto;
import ao.solenetech.Chamada.Dto.UpdateMensagem;
import ao.solenetech.Chamada.entity.Mensagem;
import ao.solenetech.Chamada.service.MensagemService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@AllArgsConstructor
@RequestMapping("/v1/users")
public class MensagemController {

    public MensagemService mensagemService;

    @GetMapping("/{user_id}/mensagens/enviadas")
    public ResponseEntity<List<Mensagem>> getMensagensEnviadas(@PathVariable("user_id") String userId){
        var mensagens = mensagemService.mensagensEvviadas(userId);
        return  ResponseEntity.ok(mensagens);
    }

    @GetMapping("/{user_id}/mensagens/recebidas")
    public ResponseEntity<List<Mensagem>> getMensagensRecebidas(@PathVariable("user_id") String userId){
        var mensagens = mensagemService.mensagensRecebidas(userId);
        return  ResponseEntity.ok(mensagens);
    }

    @GetMapping("/{user_id}/mensagens")
    public ResponseEntity<List<Mensagem>> getMensagens(@PathVariable("user_id") String userId){
        var mensagens = mensagemService.mensagensUser(userId);
        return  ResponseEntity.ok(mensagens);
    }
    @PostMapping("/{user_id}/mensagens")
    public ResponseEntity<Mensagem> createMessagem(@PathVariable("user_id") String userId,
                                                   @RequestBody CreateMessagemUserDto createMessagemUserDto){
        var mensagem = mensagemService.createMensagemUser(userId,createMessagemUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(mensagem);
    }
    @GetMapping("/{user_id}/mensagens/{mensagem_id}")
    public ResponseEntity<Optional<Mensagem>> getMessagemUser(@PathVariable("user_id") String userId,
                                                              @PathVariable("mensagem_id") String mensagemId){
        var mensagem = mensagemService.getMensagemUser(UUID.fromString(userId),UUID.fromString(mensagemId));
        return ResponseEntity.ok(mensagem);
    }
    @PutMapping("/{user_id}/mensagens/{mensagem_id}")
    public ResponseEntity<Mensagem> UpdatMessagem(@PathVariable("user_id") String userId,
                                                  @PathVariable("mensagem_id") String mensagemId,
                                                  @RequestBody UpdateMensagem updateMensagem){
        var mensagem = mensagemService.updateMensagemUser(userId,mensagemId,updateMensagem );
        return ResponseEntity.status(HttpStatus.CREATED).body(mensagem);
    }
}
