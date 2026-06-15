package io.tiagoiwamoto.contadoracessos.repository;

import io.tiagoiwamoto.contadoracessos.entity.ContadorAcesso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContadorAcessoRepository extends JpaRepository<ContadorAcesso, Long> {

    Optional<ContadorAcesso> findByPagina(String pagina);

}