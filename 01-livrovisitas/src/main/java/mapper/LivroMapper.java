package mapper;

import entity.Livro;
import entrypoint.LivroRecordResponse;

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
