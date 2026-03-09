package ao.solenetech.Chamada.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
    @JsonIgnore
    private User efectuar;

    @ManyToOne
    @JoinColumn(name = "receber_id")
    @JsonIgnore
    private User receber;

    private String status;
    private String numero;

}
