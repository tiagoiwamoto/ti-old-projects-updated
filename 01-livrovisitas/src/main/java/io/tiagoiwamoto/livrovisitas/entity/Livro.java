package io.tiagoiwamoto.livrovisitas.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_livro")
@Data
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String mensagem;
    private String email;
    private String pagina;
    private String post;
    private LocalDateTime createdAt;

}
