package ao.solenetech.Chamada.controllers;

import ao.solenetech.Chamada.Dto.CreatMensagemDto;
import ao.solenetech.Chamada.entity.Mensagem;
import ao.solenetech.Chamada.service.MensagemService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/v1/mensagens")
public class MensagemController {
    public MensagemService mensagemService;
    @PostMapping
    public ResponseEntity<Mensagem> createMensagem(@RequestBody CreatMensagemDto creatMensagemDto) {
        var mensagem = mensagemService.create(creatMensagemDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(mensagem);
    }

}
