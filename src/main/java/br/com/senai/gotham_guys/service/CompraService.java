package com.gothamguys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gothamguys.model.*;
import com.gothamguys.repository.*;

@Service
public class CompraService {

    @Autowired
    private CompraRepository compraRepo;

    @Autowired
    private QuadrinhoRepository quadrinhoRepo;

    public Compra realizarCompra(Compra compra) {

        Quadrinho q = quadrinhoRepo.findById(compra.getQuadrinho().getId())
                .orElseThrow(() -> new RuntimeException("Quadrinho não encontrado"));

        if (q.getEstoque() < compra.getQuantidade()) {
            throw new RuntimeException("Estoque insuficiente");
        }

        // Atualiza estoque automaticamente
        q.setEstoque(q.getEstoque() - compra.getQuantidade());

        quadrinhoRepo.save(q);

        return compraRepo.save(compra);
    }
}