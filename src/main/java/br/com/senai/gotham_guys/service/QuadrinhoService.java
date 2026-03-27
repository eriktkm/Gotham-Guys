package com.gothamguys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gothamguys.model.Quadrinho;
import com.gothamguys.repository.QuadrinhoRepository;

import java.util.List;

@Service
public class QuadrinhoService {

    @Autowired
    private QuadrinhoRepository repository;

    public List<Quadrinho> listar() {
        return repository.findAll();
    }

    public Quadrinho salvar(Quadrinho q) {
        if (q.getTitulo() == null || q.getTitulo().isEmpty()) {
            throw new RuntimeException("Título não pode ser vazio");
        }
        return repository.save(q);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public Quadrinho atualizar(Long id, Quadrinho novo) {
        Quadrinho q = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quadrinho não encontrado"));

        q.setTitulo(novo.getTitulo());
        q.setCategoria(novo.getCategoria());
        q.setPreco(novo.getPreco());
        q.setEstoque(novo.getEstoque());
        q.setAvaliacao(novo.getAvaliacao());

        return repository.save(q);
    }
}