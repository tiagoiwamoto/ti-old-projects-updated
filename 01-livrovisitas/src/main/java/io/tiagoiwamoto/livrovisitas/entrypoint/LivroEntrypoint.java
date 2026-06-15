package io.tiagoiwamoto.livrovisitas.entrypoint;

import io.tiagoiwamoto.livrovisitas.entrypoint.dto.LivroRecordRequest;
import io.tiagoiwamoto.livrovisitas.entrypoint.dto.LivroRecordResponse;
import io.tiagoiwamoto.livrovisitas.service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201", "http://localhost:4202"})
public class LivroEntrypoint {

    private final LivroService livroService;

    @GetMapping(path = "/pagina/{pagina}/post/{post}")
    public ResponseEntity<List<LivroRecordResponse>> index(@PathVariable(name = "pagina") String pagina,
                                                           @PathVariable(name = "post") String post) {

        var comentarios = livroService.recuperarComentariosDeUmPostDePagina(pagina, post);

        return ResponseEntity.ok(comentarios);
    }

    @PostMapping
    public ResponseEntity<LivroRecordResponse> criar(@RequestBody LivroRecordRequest request) {
        var comentario = livroService.criarComentario(request);
        return ResponseEntity.ok(comentario);
    }

}
