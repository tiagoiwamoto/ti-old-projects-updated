package io.tiagoiwamoto.enquete.mapper;

import io.tiagoiwamoto.enquete.entity.Enquete;
import io.tiagoiwamoto.enquete.entity.OpcaoEnquete;
import io.tiagoiwamoto.enquete.entrypoint.dto.EnqueteRecordResponse;
import io.tiagoiwamoto.enquete.entrypoint.dto.OpcaoEnqueteRecordResponse;

public class EnqueteMapper {

    public static EnqueteRecordResponse toEnqueteRecordResponse(final Enquete enquete) {
        var opcoesResponse = enquete.getOpcoes().stream()
                .map(EnqueteMapper::toOpcaoEnqueteRecordResponse)
                .toList();

        return EnqueteRecordResponse.builder()
                .id(enquete.getId())
                .pergunta(enquete.getPergunta())
                .ativa(enquete.getAtiva())
                .createdAt(enquete.getCreatedAt())
                .updatedAt(enquete.getUpdatedAt())
                .opcoes(opcoesResponse)
                .build();
    }

    public static OpcaoEnqueteRecordResponse toOpcaoEnqueteRecordResponse(final OpcaoEnquete opcao) {
        return OpcaoEnqueteRecordResponse.builder()
                .id(opcao.getId())
                .descricao(opcao.getDescricao())
                .votos(opcao.getVotos())
                .build();
    }

}