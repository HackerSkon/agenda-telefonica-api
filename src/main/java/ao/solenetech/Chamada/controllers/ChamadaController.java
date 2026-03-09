package ao.solenetech.Chamada.controllers;

import ao.solenetech.Chamada.Dto.CreateChamadaDto;
import ao.solenetech.Chamada.entity.Chamada;
import ao.solenetech.Chamada.service.ChamadaService;
import jdk.jfr.Registered;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("v1/users")
public class ChamadaController {

    private ChamadaService  chamadaService;

    @GetMapping("/{user_id}/chamadas")
    public ResponseEntity<List<Chamada>> getChamadas(@PathVariable("user_id") String userId) {
        var chamadas = chamadaService.getChamadasUser(userId);
        return ResponseEntity.ok(chamadas);
    }
    @PostMapping("/{user_id}/chamadas")
    public ResponseEntity<Chamada> efectuarChamada(@PathVariable("user_id") String userId,@RequestBody CreateChamadaDto createChamadaDto) {
        var chamada = chamadaService.addChamada(userId, createChamadaDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(chamada);
    }
    @GetMapping("/{user_id}/chamadas/recebidas")
    public ResponseEntity<List<Chamada>> getChamadasRecebidas(@PathVariable("user_id") String userId) {
        var chamadas = chamadaService.getChamadasUserRecebidas(userId);
        return ResponseEntity.ok(chamadas);
    }
    @GetMapping("/{user_id}/chamadas/efetuadas")
    public ResponseEntity<List<Chamada>> getChamadasEfetuadas(@PathVariable("user_id") String userId) {
        var chamadas = chamadaService.getChamadasUserEfetuadas(userId);
        return ResponseEntity.ok(chamadas);
    }
    @DeleteMapping("/{user_id}/chamadas/{chamada_id}")
    public ResponseEntity<Chamada> deleteChamada(@PathVariable("user_id") String userId, @PathVariable("chamada_id") String chamadaId) {
        chamadaService.deleteChamadaUser(userId, chamadaId);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{user_id}/chamadas/{chamada_id}")
    public ResponseEntity<Chamada> getChamadas(@PathVariable("user_id") String userId, @PathVariable("chamada_id") String chamadaId) {
        var chamada = chamadaService.getChamadaUser(userId, chamadaId);
        return ResponseEntity.ok(chamada);
    }

}
