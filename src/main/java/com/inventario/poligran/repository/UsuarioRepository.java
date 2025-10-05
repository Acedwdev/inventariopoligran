package com.inventario.poligran.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventario.poligran.model.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}

