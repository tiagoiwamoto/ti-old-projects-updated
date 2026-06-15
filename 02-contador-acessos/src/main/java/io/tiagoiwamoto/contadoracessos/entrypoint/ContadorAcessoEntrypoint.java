package io.tiagoiwamoto.contadoracessos.entrypoint;

import io.tiagoiwamoto.contadoracessos.entrypoint.dto.ContadorAcessoRecordResponse;
import io.tiagoiwamoto.contadoracessos.service.ContadorAcessoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contador-acessos")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201", "http://localhost:4202"})
public class ContadorAcessoEntrypoint {

    private final ContadorAcessoService contadorAcessoService;

    @PostMapping(path = "/incrementar/{pagina}")
    public ResponseEntity<ContadorAcessoRecordResponse> incrementar(@PathVariable(name = "pagina") String pagina) {
        var contador = contadorAcessoService.incrementarContador(pagina);
        return ResponseEntity.ok(contador);
    }

    @GetMapping(path = "/buscar/{pagina}")
    public ResponseEntity<ContadorAcessoRecordResponse> buscar(@PathVariable(name = "pagina") String pagina) {
        var contador = contadorAcessoService.buscarContador(pagina);
        return ResponseEntity.ok(contador);
    }

    @GetMapping(path = "/listar")
    public ResponseEntity<List<ContadorAcessoRecordResponse>> listar() {
        var contadores = contadorAcessoService.listarTodosContadores();
        return ResponseEntity.ok(contadores);
    }

}