package com.danilo.prova.model;

import com.danilo.prova.controller.StatusProduto;
import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "PRODUTOS")
@Table(name = "TB_PRODUTOS")
@Data
public class ProdutoModel {

    //geração automática de ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //variaveis de características
    private Long id;
    private String nome;
    private String descricao;
    private Double preco;

    //status predefinido como enum, ou seja, aceita 3 status
    @Enumerated(EnumType.STRING)
    private StatusProduto status;

}
