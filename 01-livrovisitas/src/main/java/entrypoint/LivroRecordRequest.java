package entrypoint;

import lombok.Builder;

@Builder
public record LivroRecordRequest(
        Long id,
        String nome,
        String mensagem,
        String email,
        String pagina,
        String post
) {
}
