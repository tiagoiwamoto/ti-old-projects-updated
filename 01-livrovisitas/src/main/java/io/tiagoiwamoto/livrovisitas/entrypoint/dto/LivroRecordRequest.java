package io.tiagoiwamoto.livrovisitas.entrypoint.dto;

import lombok.Builder;

@Builder
public record LivroRecordRequest(
        String nome,
        String mensagem,
        String email,
        String pagina,
        String post
) {
}
