package ao.solenetech.Chamada.Dto;

import java.util.UUID;

public record CreatMensagemDto(UUID enviar, UUID receber, String numero, String texto) {
}
