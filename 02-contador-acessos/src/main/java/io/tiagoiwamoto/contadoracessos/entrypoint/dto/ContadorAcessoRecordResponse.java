package io.tiagoiwamoto.contadoracessos.entrypoint.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ContadorAcessoRecordResponse(
        String pagina,
        Long contador,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}