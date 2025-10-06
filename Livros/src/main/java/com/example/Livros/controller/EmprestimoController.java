package com.example.Livros.controller;

import com.example.Livros.model.Emprestimo;
import com.example.Livros.model.Livro;
import com.example.Livros.model.Usuario;
import com.example.Livros.repository.EmprestimoRepository;
import com.example.Livros.repository.LivroRepository;
import com.example.Livros.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/emprestimos")
public class EmprestimoController {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public String listarEmprestimos(Model model) {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        model.addAttribute("emprestimos", emprestimos);
        return "emprestimos/listar";
    }

    @GetMapping("/novo")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("emprestimo", new Emprestimo());
        model.addAttribute("livros", livroRepository.findByStatus("disponível"));
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "emprestimos/form";
    }

    @PostMapping
    public String salvarEmprestimo(@Valid Emprestimo emprestimo, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("livros", livroRepository.findByStatus("disponível"));
            model.addAttribute("usuarios", usuarioRepository.findAll());
            return "emprestimos/form";
        }

        Livro livro = emprestimo.getLivro();
        livro.setStatus("emprestado");
        livroRepository.save(livro);

        // Validação: data de devolução > data de retirada
        if (emprestimo.getDataDevolucao().isBefore(emprestimo.getDataRetirada())) {
            result.rejectValue("dataDevolucao", "error.emprestimo", "A data de devolução deve ser posterior à retirada.");
            model.addAttribute("livros", livroRepository.findByStatus("disponível"));
            model.addAttribute("usuarios", usuarioRepository.findAll());
            return "emprestimos/form";
        }

        emprestimoRepository.save(emprestimo);
        return "redirect:/emprestimos";
    }

    @GetMapping("/devolver/{id}")
    public String devolverLivro(@PathVariable Long id) {
        Emprestimo emprestimo = emprestimoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Empréstimo inválido: " + id));
        Livro livro = emprestimo.getLivro();
        livro.setStatus("disponível");
        livroRepository.save(livro);
        emprestimoRepository.delete(emprestimo);
        return "redirect:/emprestimos";
    }
}
