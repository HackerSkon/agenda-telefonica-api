package ao.solenetech.Chamada.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Contacto {
    @Id
    @GeneratedValue
    @Column(name = "contacto_id")
    private UUID contactoId;
    private String numero;
    private String nome;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Contacto() {
    }

    public Contacto(User user, String nome, String numero, UUID contactoId) {
        this.user = user;
        this.nome = nome;
        this.numero = numero;
        this.contactoId = contactoId;
    }

    public UUID getContactoId() {
        return contactoId;
    }

    public void setContactoId(UUID contactoId) {
        this.contactoId = contactoId;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
