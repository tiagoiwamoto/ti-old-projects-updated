package io.tiagoiwamoto.contadoracessos.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_contador_acesso")
@Data
public class ContadorAcesso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pagina;
    private Long contador;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}