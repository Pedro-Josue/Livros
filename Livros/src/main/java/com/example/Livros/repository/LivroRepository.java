package com.example.Livros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Livros.model.Livro;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByStatus(String status);
}
