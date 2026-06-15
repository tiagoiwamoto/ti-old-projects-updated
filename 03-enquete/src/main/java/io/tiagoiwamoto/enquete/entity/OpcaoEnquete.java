package io.tiagoiwamoto.enquete.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tbl_opcao_enquete")
@Data
public class OpcaoEnquete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private Long votos;

    @ManyToOne
    @JoinColumn(name = "enquete_id")
    private Enquete enquete;

}