package io.tiagoiwamoto.contadoracessos.mapper;

import io.tiagoiwamoto.contadoracessos.entity.ContadorAcesso;
import io.tiagoiwamoto.contadoracessos.entrypoint.dto.ContadorAcessoRecordResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContadorAcessoMappers {

    ContadorAcessoRecordResponse toContadorAcessoRecordResponse(final ContadorAcesso contadorAcesso);

}