package ao.solenetech.Chamada.entity;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Chamada {
    @Id
    @GeneratedValue
    @Column(name = "chamada_id")
    private UUID chamadaId;

    @ManyToOne
    @JoinColumn(name = "efetuar_id")
    private User efectuar;

    @ManyToOne
    @JoinColumn(name = "receber_id")
    private User receber;

    private String status;
    private String numero;

    public Chamada() {
    }

    public Chamada(UUID chamadaId, User efectuar, User receber, String status, String numero) {
        this.chamadaId = chamadaId;
        this.efectuar = efectuar;
        this.receber = receber;
        this.status = status;
        this.numero = numero;
    }
}
