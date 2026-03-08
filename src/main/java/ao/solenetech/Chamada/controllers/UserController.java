package ao.solenetech.Chamada.controllers;

import ao.solenetech.Chamada.Dto.CreateMessagemUserDto;
import ao.solenetech.Chamada.Dto.CreateUserDto;
import ao.solenetech.Chamada.Dto.UpdatUserDto;
import ao.solenetech.Chamada.entity.Mensagem;
import ao.solenetech.Chamada.entity.User;
import ao.solenetech.Chamada.repositories.UserRepository;
import ao.solenetech.Chamada.service.MensagemService;
import ao.solenetech.Chamada.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/v1/users")
public class UserController {
    private UserService userService;
    private UserRepository userRepository;
    private MensagemService mensagemService;

    @PostMapping
    private ResponseEntity<User> createUser(@RequestBody CreateUserDto createUserDto){
        var user = userService.createUser(createUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    @GetMapping
    private ResponseEntity<List<User>> getUsers(){
        var users= userService.listUseres();
        return  ResponseEntity.ok(users);
    }

    @GetMapping("/{user_id}")
    public ResponseEntity<User> getUserById(@PathVariable("user_id") String userId){
        var user = userService.getUserById(userId);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{user_id}")
    public void updateUserById(@PathVariable("user_id") String userId, UpdatUserDto updateUserDto) {
        var userPresent = userRepository.findById(UUID.fromString(userId));
        if(userPresent.isPresent()){
            var user = userPresent.get();

            if(updateUserDto.nome() != null)
                user.setNome(updateUserDto.nome());
            userRepository.save(user);
        }
    }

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

}
