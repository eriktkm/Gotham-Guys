package com.gothamguys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.gothamguys.model.Compra;
import com.gothamguys.service.CompraService;

@RestController
@RequestMapping("/compras")
@CrossOrigin
public class CompraController {

    @Autowired
    private CompraService service;

    @PostMapping
    public Compra comprar(@RequestBody Compra compra) {
        return service.realizarCompra(compra);
    }
}