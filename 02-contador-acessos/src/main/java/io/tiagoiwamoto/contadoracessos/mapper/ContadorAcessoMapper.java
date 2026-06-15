package io.tiagoiwamoto.contadoracessos.mapper;

import io.tiagoiwamoto.contadoracessos.entity.ContadorAcesso;
import io.tiagoiwamoto.contadoracessos.entrypoint.dto.ContadorAcessoRecordResponse;

public class ContadorAcessoMapper {

    public static ContadorAcessoRecordResponse toContadorAcessoRecordResponse(final ContadorAcesso contadorAcesso) {
        return ContadorAcessoRecordResponse.builder()
                .pagina(contadorAcesso.getPagina())
                .contador(contadorAcesso.getContador())
                .createdAt(contadorAcesso.getCreatedAt())
                .updatedAt(contadorAcesso.getUpdatedAt())
                .build();
    }

}