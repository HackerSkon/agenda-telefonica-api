package ao.solenetech.Chamada.controllers;

import ao.solenetech.Chamada.Dto.CreateContacto;
import ao.solenetech.Chamada.Dto.UpdateContacto;
import ao.solenetech.Chamada.entity.Contacto;
import ao.solenetech.Chamada.service.ContactoService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("v1/users")
public class ContactoController {
    private ContactoService contactoService;

    @GetMapping("/{user_id}/contactos")
    public ResponseEntity<List<Contacto>> getContactos(@PathVariable("user_id") String userId) {
        var contactos = contactoService.getContactos(userId);
        return ResponseEntity.ok(contactos);
    }

    @PostMapping("{user_id}/contactos")
    public ResponseEntity<Contacto> addContacto(@PathVariable("user_id") String userId,@RequestBody CreateContacto createContacto) {
        var  contacto = contactoService.addContacto(createContacto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(contacto);
    }
    @GetMapping("/{user_id}/contactos/{contacto_id}")
    public ResponseEntity<Contacto> getContacto(@PathVariable("user_id") String userId,
                                                @PathVariable("contacto_id") String contactId) {
        var contacto = contactoService.getContacto(userId, contactId);
        if(contacto.isPresent())
            return ResponseEntity.ok(contacto.get());
        return ResponseEntity.notFound().build();
    }
    @PutMapping("{user_id}/contactos/{contacto_id}")
    public ResponseEntity<Contacto> atualizarContacto(@PathVariable("user_id") String userId, @PathVariable("contacto_id") String contactoId,@RequestBody UpdateContacto updateContacto) {
        var  contacto = contactoService.atualizarContacto(updateContacto, userId,contactoId);
        return ResponseEntity.status(HttpStatus.CREATED).body(contacto);
    }
    @DeleteMapping ("{user_id}/contactos/{contacto_id}")
    public ResponseEntity<Contacto> deleteContacto(@PathVariable("user_id") String userId, @PathVariable("contacto_id") String contactoId) {
        contactoService.apagarContacto( userId,contactoId);
        return ResponseEntity.noContent().build();
    }

}
