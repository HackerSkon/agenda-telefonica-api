package ao.solenetech.Chamada.service;

import ao.solenetech.Chamada.Dto.CreateContacto;
import ao.solenetech.Chamada.Dto.UpdateContacto;
import ao.solenetech.Chamada.entity.Contacto;
import ao.solenetech.Chamada.repositories.ContactoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ContactoService {
    private ContactoRepository contactoRepository;
    private UserService userService;
    public List<Contacto> getContactos(String userId) {
        return contactoRepository.findByUserUserId(UUID.fromString(userId));
    }

    public Contacto addContacto(CreateContacto createContacto, String userId) {
        var user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User não encontrado"));
        Contacto contacto = new Contacto(
                null,
                createContacto.numero(),
                createContacto.nome(),
                user
        );
        return contactoRepository.save(contacto);
    }

    public Optional<Contacto> getContacto(String userId, String contactId) {

            return contactoRepository.findByUserUserIdAndContactoId(
                    UUID.fromString(userId),
                    UUID.fromString(contactId)
            );
    }

    public Contacto atualizarContacto(UpdateContacto updateContacto, String userId, String contactoId) {
        var contacto =  contactoRepository.findByUserUserIdAndContactoId(UUID.fromString(userId), UUID.fromString(contactoId))
                .orElseThrow(()-> new RuntimeException("Contacto nao existe"));
        if(!updateContacto.nome().isEmpty())
            contacto.setNome(updateContacto.nome());
        if(!updateContacto.numero().isEmpty())
            contacto.setNumero(updateContacto.numero());
        return contactoRepository.save(contacto);
    }

    public void apagarContacto(String userId, String contactoId) {
        var contacto =  contactoRepository.findByUserUserIdAndContactoId(UUID.fromString(userId), UUID.fromString(contactoId))
                .orElseThrow(()-> new RuntimeException("Contacto nao existe"));
        contactoRepository.delete(contacto);
    }
}
