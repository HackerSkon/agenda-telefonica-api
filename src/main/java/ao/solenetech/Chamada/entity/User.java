package ao.solenetech.Chamada.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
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


}
