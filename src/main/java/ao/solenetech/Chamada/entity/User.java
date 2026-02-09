package ao.solenetech.Chamada.entity;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
public class User {
    @Id
    @GeneratedValue
    @Column(name = "user_id")
    private UUID userId;

    private String nome;
    private String numero;

    @OneToMany(mappedBy = "user")
    private List<Contacto> contactos;

    @OneToMany(mappedBy = "enviar")
    private List<Mensagem> mensagensEnviadas;

    @OneToMany(mappedBy = "receber")
    private List<Mensagem> mensagensRecebidas;

    @OneToMany(mappedBy = "efectuar")
    private List<Chamada> chamadasFeitas;

    @OneToMany(mappedBy = "receber")
    private List<Chamada> chamadasRecebidas;

    public User() {
    }

    public User(UUID userId, String nome, String numero, List<Contacto> contactos, List<Mensagem> mensagensEnviadas, List<Mensagem> mensagensRecebidas, List<Chamada> chamadasFeitas, List<Chamada> chamadasRecebidas) {
        this.userId = userId;
        this.nome = nome;
        this.numero = numero;
        this.contactos = contactos;
        this.mensagensEnviadas = mensagensEnviadas;
        this.mensagensRecebidas = mensagensRecebidas;
        this.chamadasFeitas = chamadasFeitas;
        this.chamadasRecebidas = chamadasRecebidas;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public List<Contacto> getContactos() {
        return contactos;
    }

    public void setContactos(List<Contacto> contactos) {
        this.contactos = contactos;
    }

    public List<Mensagem> getMensagensEnviadas() {
        return mensagensEnviadas;
    }

    public void setMensagensEnviadas(List<Mensagem> mensagensEnviadas) {
        this.mensagensEnviadas = mensagensEnviadas;
    }

    public List<Mensagem> getMensagensRecebidas() {
        return mensagensRecebidas;
    }

    public void setMensagensRecebidas(List<Mensagem> mensagensRecebidas) {
        this.mensagensRecebidas = mensagensRecebidas;
    }

    public List<Chamada> getChamadasFeitas() {
        return chamadasFeitas;
    }

    public void setChamadasFeitas(List<Chamada> chamadasFeitas) {
        this.chamadasFeitas = chamadasFeitas;
    }

    public List<Chamada> getChamadasRecebidas() {
        return chamadasRecebidas;
    }

    public void setChamadasRecebidas(List<Chamada> chamadasRecebidas) {
        this.chamadasRecebidas = chamadasRecebidas;
    }
}
