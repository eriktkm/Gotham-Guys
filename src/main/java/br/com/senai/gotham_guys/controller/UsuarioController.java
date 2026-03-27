package com.gothamguys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.gothamguys.model.Usuario;
import com.gothamguys.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/register")
    public Usuario cadastrar(@RequestBody Usuario user) {
        return service.cadastrar(user);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario user) {
        return service.login(user.getEmail(), user.getSenha());
    }
}