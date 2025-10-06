package com.example.Livros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Livros.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
