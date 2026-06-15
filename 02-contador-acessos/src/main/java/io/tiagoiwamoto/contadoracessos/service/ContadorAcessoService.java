package io.tiagoiwamoto.contadoracessos.service;

import io.tiagoiwamoto.contadoracessos.entity.ContadorAcesso;
import io.tiagoiwamoto.contadoracessos.entrypoint.dto.ContadorAcessoRecordResponse;
import io.tiagoiwamoto.contadoracessos.mapper.ContadorAcessoMappers;
import io.tiagoiwamoto.contadoracessos.repository.ContadorAcessoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContadorAcessoService {

    private final ContadorAcessoRepository repository;
    private final ContadorAcessoMappers mapper;

    public ContadorAcessoRecordResponse incrementarContador(final String pagina) {
        var contadorOpt = repository.findByPagina(pagina);
        
        if (contadorOpt.isPresent()) {
            var contador = contadorOpt.get();
            contador.setContador(contador.getContador() + 1);
            contador.setUpdatedAt(LocalDateTime.now());
            var contadorAtualizado = repository.save(contador);
            log.info("Contador incrementado para pagina: {}, novo valor: {}", pagina, contadorAtualizado.getContador());
            return mapper.toContadorAcessoRecordResponse(contadorAtualizado);
        } else {
            var novoContador = new ContadorAcesso();
            novoContador.setPagina(pagina);
            novoContador.setContador(1L);
            novoContador.setCreatedAt(LocalDateTime.now());
            novoContador.setUpdatedAt(LocalDateTime.now());
            var contadorSalvo = repository.save(novoContador);
            log.info("Novo contador criado para pagina: {}, valor inicial: 1", pagina);
            return mapper.toContadorAcessoRecordResponse(contadorSalvo);
        }
    }

    public ContadorAcessoRecordResponse buscarContador(final String pagina) {
        var contadorOpt = repository.findByPagina(pagina);
        if (contadorOpt.isPresent()) {
            return mapper.toContadorAcessoRecordResponse(contadorOpt.get());
        }
        throw new RuntimeException("Contador não encontrado para a página: " + pagina);
    }

    public List<ContadorAcessoRecordResponse> listarTodosContadores() {
        var contadores = repository.findAll();
        log.info("Total de contadores recuperados: {}", contadores.size());
        return contadores.stream()
                .map(mapper::toContadorAcessoRecordResponse)
                .toList();
    }
}