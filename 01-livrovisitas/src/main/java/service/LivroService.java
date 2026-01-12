package service;

import entrypoint.LivroRecordResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mapper.LivroMapper;
import org.springframework.stereotype.Service;
import repository.LivroRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LivroService {

    private final LivroRepository repository;

    public List<LivroRecordResponse> recuperarComentariosDeUmPostDePagina(final String pagina, final String post){
        var comentarios = repository.findAllByPaginaAndPost(pagina, post);
        log.info("Comentarios recuperados do banco de dados: {}", comentarios.size());
        var comentariosConvertidos = comentarios.stream()
                .map(LivroMapper::toLivroRecordResponse)
                .toList();
        log.info("Comentarios recuperados do banco de dados: {}, Comentarios convertidos: {}", comentarios.size(), comentariosConvertidos.size());
        return comentariosConvertidos;
    }
}
