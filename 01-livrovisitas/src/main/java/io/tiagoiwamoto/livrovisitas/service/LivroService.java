package io.tiagoiwamoto.livrovisitas.service;

import io.tiagoiwamoto.livrovisitas.entrypoint.dto.LivroRecordRequest;
import io.tiagoiwamoto.livrovisitas.entrypoint.dto.LivroRecordResponse;
import io.tiagoiwamoto.livrovisitas.entity.Livro;
import io.tiagoiwamoto.livrovisitas.mapper.LivroMappers;
import io.tiagoiwamoto.livrovisitas.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LivroService {

    private final LivroRepository repository;
    private final LivroMappers mapper;

    public List<LivroRecordResponse> recuperarComentariosDeUmPostDePagina(final String pagina, final String post){
        var comentarios = repository.findAllByPaginaAndPost(pagina, post);
        log.info("Comentarios recuperados do banco de dados: {}", comentarios.size());
        var comentariosConvertidos = comentarios.stream()
                .map(mapper::toLivroRecordResponse)
                .toList();
        log.info("Comentarios recuperados do banco de dados: {}, Comentarios convertidos: {}", comentarios.size(), comentariosConvertidos.size());
        return comentariosConvertidos;
    }

    public LivroRecordResponse criarComentario(LivroRecordRequest request) {
        log.info("Criando novo comentário para página: {}, post: {}", request.pagina(), request.post());
        
        Livro livro = new Livro();
        livro.setNome(request.nome());
        livro.setMensagem(request.mensagem());
        livro.setEmail(request.email());
        livro.setPagina(request.pagina());
        livro.setPost(request.post());
        livro.setCreatedAt(LocalDateTime.now());
        
        Livro salvo = repository.save(livro);
        log.info("Comentário salvo com sucesso, ID: {}", salvo.getId());
        
        return mapper.toLivroRecordResponse(salvo);
    }
}
