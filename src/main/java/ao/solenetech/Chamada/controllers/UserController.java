package ao.solenetech.Chamada.controllers;

import ao.solenetech.Chamada.Dto.CreateUserDto;
import ao.solenetech.Chamada.Dto.UpdatUserDto;
import ao.solenetech.Chamada.entity.User;
import ao.solenetech.Chamada.repositories.UserRepository;
import ao.solenetech.Chamada.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/v1/users")
public class UserController {
    private UserService userService;
    private UserRepository userRepository;

    public UserController(UserService userService) {
        this.userService = userService;
    }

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
    public void updateUserById(String userId, UpdatUserDto updateUserDto) {
        var userPresent = userRepository.findById(UUID.fromString(userId));
        if(userPresent.isPresent()){
            var user = userPresent.get();

            if(updateUserDto.nome() != null)
                user.setNome(updateUserDto.nome());


            userRepository.save(user);
        }

    }

}
