package com.gothamguys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.gothamguys.model.Quadrinho;
import com.gothamguys.service.QuadrinhoService;

import java.util.List;

@RestController
@RequestMapping("/quadrinhos")
@CrossOrigin
public class QuadrinhoController {

    @Autowired
    private QuadrinhoService service;

    @GetMapping
    public List<Quadrinho> listar() {
        return service.listar();
    }

    @PostMapping
    public Quadrinho criar(@RequestBody Quadrinho q) {
        return service.salvar(q);
    }

    @PutMapping("/{id}")
    public Quadrinho atualizar(@PathVariable Long id, @RequestBody Quadrinho q) {
        return service.atualizar(id, q);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}