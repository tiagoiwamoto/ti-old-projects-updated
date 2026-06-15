package io.tiagoiwamoto.enquete.entrypoint.dto;

import lombok.Builder;

@Builder
public record OpcaoEnqueteRecordResponse(
        Long id,
        String descricao,
        Long votos
) {
}