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
public class Mensagem {
    @Id
    @GeneratedValue
    @Column(name = "mensagem_id")
    private UUID mensagemId;

    @ManyToOne
    @JoinColumn(name = "enviar_id")
    @JsonIgnore
    private User enviar;

    @ManyToOne
    @JoinColumn(name = "receber_id")
    @JsonIgnore
    private User receber;

    private String numero;
    private String texto;
}
