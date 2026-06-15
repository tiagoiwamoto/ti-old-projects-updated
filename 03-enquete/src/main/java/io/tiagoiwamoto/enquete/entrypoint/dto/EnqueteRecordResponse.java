package io.tiagoiwamoto.enquete.entrypoint.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record EnqueteRecordResponse(
        Long id,
        String pergunta,
        Boolean ativa,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<OpcaoEnqueteRecordResponse> opcoes
) {
}