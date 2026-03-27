package com.gothamguys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gothamguys.model.Usuario;
import com.gothamguys.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public Usuario cadastrar(Usuario user) {
        if (user.getEmail().isEmpty() || user.getSenha().isEmpty()) {
            throw new RuntimeException("Campos obrigatórios");
        }
        return repository.save(user);
    }

    public Usuario login(String email, String senha) {
        Usuario user = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!user.getSenha().equals(senha)) {
            throw new RuntimeException("Senha inválida");
        }

        return user;
    }
}