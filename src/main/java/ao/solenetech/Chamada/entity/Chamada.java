package ao.solenetech.Chamada.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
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

}
