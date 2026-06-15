package io.tiagoiwamoto.contadoracessos.entrypoint.dto;

import lombok.Builder;

@Builder
public record ContadorAcessoRecordRequest(
        String pagina
) {
}