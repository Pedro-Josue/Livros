package com.example.Livros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Livros.model.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
