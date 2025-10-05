package com.inventario.poligran.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.inventario.poligran.model.Usuario;
import com.inventario.poligran.repository.UsuarioRepository;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Público
    @GetMapping("/publico")
    public String publico() {
        return "Este endpoint es público, no requiere autenticación.";
    }

    // Crear usuario (ADMIN)
    @PostMapping("/crear")
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword())); // encripta password
        return usuarioRepository.save(usuario);
    }

    // Listar usuarios (ADMIN)
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}

