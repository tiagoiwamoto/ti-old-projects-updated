package io.tiagoiwamoto.livrovisitas.mapper;

import io.tiagoiwamoto.livrovisitas.entity.Livro;
import io.tiagoiwamoto.livrovisitas.entrypoint.dto.LivroRecordResponse;

public class LivroMapper {

    public static LivroRecordResponse toLivroRecordResponse(final Livro livro) {
        return LivroRecordResponse.builder()
                .nome(livro.getNome())
                .email(livro.getEmail())
                .mensagem(livro.getMensagem())
                .pagina(livro.getPagina())
                .post(livro.getPost())
                .createdAt(livro.getCreatedAt())
                .build();
    }

}
