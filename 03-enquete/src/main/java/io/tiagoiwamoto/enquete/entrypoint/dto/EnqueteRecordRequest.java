package io.tiagoiwamoto.enquete.entrypoint.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record EnqueteRecordRequest(
        String pergunta,
        List<String> opcoes
) {
}