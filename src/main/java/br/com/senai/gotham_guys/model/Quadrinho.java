package com.gothamguys.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Quadrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String categoria;
    private BigDecimal preco;
    private Integer estoque;
    private Double avaliacao;

    // getters e setters
}