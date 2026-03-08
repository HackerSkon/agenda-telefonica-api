package ao.solenetech.Chamada.Dto;

import java.util.UUID;

public record CreateMessagemUserDto(UUID receber, String numero, String texto) {
}
