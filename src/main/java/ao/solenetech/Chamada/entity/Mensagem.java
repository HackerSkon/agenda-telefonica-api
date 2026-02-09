package ao.solenetech.Chamada.entity;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Mensagem {
    @Id
    @GeneratedValue
    @Column(name = "mensagem_id")
    private UUID mensagemId;

    @ManyToOne
    @JoinColumn(name = "enviar_id")
    private User enviar;

    @ManyToOne
    @JoinColumn(name = "receber_id")
    private User receber;

    private String numero;
    private String texto;

    public Mensagem() {
    }

    public Mensagem(UUID mensagemId, User enviar, User receber, String numero, String texto) {
        this.mensagemId = mensagemId;
        this.enviar = enviar;
        this.receber = receber;
        this.numero = numero;
        this.texto = texto;
    }

    public UUID getMensagemId() {
        return mensagemId;
    }

    public void setMensagemId(UUID mensagemId) {
        this.mensagemId = mensagemId;
    }

    public User getEnviar() {
        return enviar;
    }

    public void setEnviar(User enviar) {
        this.enviar = enviar;
    }

    public User getReceber() {
        return receber;
    }

    public void setReceber(User receber) {
        this.receber = receber;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
