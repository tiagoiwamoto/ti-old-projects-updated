package entrypoint;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record LivroRecordResponse(
        String nome,
        String mensagem,
        String email,
        String pagina,
        String post,
        LocalDateTime createdAt
) {
}
