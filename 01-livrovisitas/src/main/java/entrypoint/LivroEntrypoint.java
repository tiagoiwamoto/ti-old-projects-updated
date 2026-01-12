package entrypoint;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.LivroService;

import java.util.List;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroEntrypoint {

    private final LivroService livroService;

    @GetMapping(path = "/pagina/{pagina}/post/{post}")
    public ResponseEntity<List<LivroRecordResponse>> index(@PathVariable(name = "pagina") String pagina,
                                                          @PathVariable(name = "post") String post) {

        var comentarios = livroService.recuperarComentariosDeUmPostDePagina(pagina, post);

        return ResponseEntity.ok(comentarios);
    }

}
