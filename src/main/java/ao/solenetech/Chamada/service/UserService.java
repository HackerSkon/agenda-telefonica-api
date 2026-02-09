package ao.solenetech.Chamada.service;

import ao.solenetech.Chamada.Dto.CreateUserDto;
import ao.solenetech.Chamada.entity.User;
import ao.solenetech.Chamada.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(CreateUserDto createUserDto) {
        var user = new User(
                null,
                createUserDto.nome(),
                createUserDto.numero(),
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        return userRepository.save(user);
    }

    public List<User> listUseres() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(String userId) {
        return userRepository.findById(UUID.fromString(userId));
    }
}
