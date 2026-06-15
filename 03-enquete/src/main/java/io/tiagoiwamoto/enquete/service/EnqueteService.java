package io.tiagoiwamoto.enquete.service;

import io.tiagoiwamoto.enquete.entity.Enquete;
import io.tiagoiwamoto.enquete.entity.OpcaoEnquete;
import io.tiagoiwamoto.enquete.entrypoint.dto.EnqueteRecordRequest;
import io.tiagoiwamoto.enquete.entrypoint.dto.EnqueteRecordResponse;
import io.tiagoiwamoto.enquete.mapper.EnqueteMapper;
import io.tiagoiwamoto.enquete.repository.EnqueteRepository;
import io.tiagoiwamoto.enquete.repository.OpcaoEnqueteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EnqueteService {

    private final EnqueteRepository enqueteRepository;
    private final OpcaoEnqueteRepository opcaoEnqueteRepository;

    public EnqueteRecordResponse criarEnquete(final EnqueteRecordRequest request) {
        var enquete = new Enquete();
        enquete.setPergunta(request.pergunta());
        enquete.setAtiva(true);
        enquete.setCreatedAt(LocalDateTime.now());
        enquete.setUpdatedAt(LocalDateTime.now());

        var opcoes = request.opcoes().stream()
                .map(descricao -> {
                    var opcao = new OpcaoEnquete();
                    opcao.setDescricao(descricao);
                    opcao.setVotos(0L);
                    opcao.setEnquete(enquete);
                    return opcao;
                })
                .toList();

        enquete.setOpcoes(opcoes);
        var enqueteSalva = enqueteRepository.save(enquete);
        log.info("Enquete criada com sucesso: {}", enqueteSalva.getPergunta());
        return EnqueteMapper.toEnqueteRecordResponse(enqueteSalva);
    }

    public EnqueteRecordResponse buscarEnquete(final Long id) {
        var enquete = enqueteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enquete não encontrada: " + id));
        return EnqueteMapper.toEnqueteRecordResponse(enquete);
    }

    public List<EnqueteRecordResponse> listarEnquetesAtivas() {
        var enquetes = enqueteRepository.findByAtivaTrue();
        log.info("Total de enquetes ativas: {}", enquetes.size());
        return enquetes.stream()
                .map(EnqueteMapper::toEnqueteRecordResponse)
                .toList();
    }

    @Transactional
    public EnqueteRecordResponse votar(final Long enqueteId, final Long opcaoId) {
        var enquete = enqueteRepository.findByIdAndAtivaTrue(enqueteId)
                .orElseThrow(() -> new RuntimeException("Enquete não encontrada ou inativa: " + enqueteId));

        var opcao = opcaoEnqueteRepository.findByIdAndEnqueteId(opcaoId, enqueteId)
                .orElseThrow(() -> new RuntimeException("Opção não encontrada para esta enquete: " + opcaoId));

        opcao.setVotos(opcao.getVotos() + 1);
        opcaoEnqueteRepository.save(opcao);
        enquete.setUpdatedAt(LocalDateTime.now());
        enqueteRepository.save(enquete);

        log.info("Voto registrado para enquete {}, opção {}", enqueteId, opcaoId);
        return EnqueteMapper.toEnqueteRecordResponse(enquete);
    }

    public EnqueteRecordResponse desativarEnquete(final Long id) {
        var enquete = enqueteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enquete não encontrada: " + id));
        
        enquete.setAtiva(false);
        enquete.setUpdatedAt(LocalDateTime.now());
        var enqueteAtualizada = enqueteRepository.save(enquete);
        
        log.info("Enquete desativada: {}", enqueteAtualizada.getPergunta());
        return EnqueteMapper.toEnqueteRecordResponse(enqueteAtualizada);
    }
}