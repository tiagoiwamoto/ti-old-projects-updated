package io.tiagoiwamoto.enquete.entrypoint;

import io.tiagoiwamoto.enquete.entrypoint.dto.EnqueteRecordRequest;
import io.tiagoiwamoto.enquete.entrypoint.dto.EnqueteRecordResponse;
import io.tiagoiwamoto.enquete.service.EnqueteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enquetes")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201", "http://localhost:4202"})
public class EnqueteEntrypoint {

    private final EnqueteService enqueteService;

    @PostMapping
    public ResponseEntity<EnqueteRecordResponse> criar(@RequestBody EnqueteRecordRequest request) {
        var enquete = enqueteService.criarEnquete(request);
        return ResponseEntity.ok(enquete);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<EnqueteRecordResponse> buscar(@PathVariable(name = "id") Long id) {
        var enquete = enqueteService.buscarEnquete(id);
        return ResponseEntity.ok(enquete);
    }

    @GetMapping(path = "/ativas")
    public ResponseEntity<List<EnqueteRecordResponse>> listarAtivas() {
        var enquetes = enqueteService.listarEnquetesAtivas();
        return ResponseEntity.ok(enquetes);
    }

    @PostMapping(path = "/{enqueteId}/votar/{opcaoId}")
    public ResponseEntity<EnqueteRecordResponse> votar(@PathVariable(name = "enqueteId") Long enqueteId,
                                                       @PathVariable(name = "opcaoId") Long opcaoId) {
        var enquete = enqueteService.votar(enqueteId, opcaoId);
        return ResponseEntity.ok(enquete);
    }

    @PostMapping(path = "/{id}/desativar")
    public ResponseEntity<EnqueteRecordResponse> desativar(@PathVariable(name = "id") Long id) {
        var enquete = enqueteService.desativarEnquete(id);
        return ResponseEntity.ok(enquete);
    }

}