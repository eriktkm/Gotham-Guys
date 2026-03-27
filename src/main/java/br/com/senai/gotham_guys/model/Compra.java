package com.gothamguys.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime data;

    private String formaPagamento;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Quadrinho quadrinho;

    private Integer quantidade;

    // getters e setters
}