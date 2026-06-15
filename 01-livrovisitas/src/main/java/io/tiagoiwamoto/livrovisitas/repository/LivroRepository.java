package io.tiagoiwamoto.livrovisitas.repository;

import io.tiagoiwamoto.livrovisitas.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findAllByPaginaAndPost(String pagina, String post);

}
