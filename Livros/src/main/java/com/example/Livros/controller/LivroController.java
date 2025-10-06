package com.example.Livros.controller;

import com.example.Livros.model.Livro;
import com.example.Livros.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    @GetMapping
    public String listarLivros(Model model) {
        List<Livro> livros = livroRepository.findAll();
        model.addAttribute("livros", livros);
        return "templates.livros/listar"; // página de listagem
    }

    @GetMapping("/novo")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("livro", new Livro());
        return "templates.livros/form";
    }

    @PostMapping
    public String salvarLivro(@Valid Livro livro, BindingResult result) {
        if (result.hasErrors()) {
            return "templates.livros/form";
        }
        livro.setStatus("disponível");
        livroRepository.save(livro);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String editarLivro(@PathVariable Long id, Model model) {
        Livro livro = livroRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("livro", livro);
        return "templates.livros/form";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizarLivro(@PathVariable Long id, @Valid Livro livro, BindingResult result) {
        if (result.hasErrors()) {
            livro.setId(id);
            return "templates.livros/form";
        }
        livroRepository.save(livro);
        return "redirect:/livros";
    }

    @GetMapping("/excluir/{id}")
    public String excluirLivro(@PathVariable Long id) {
        livroRepository.deleteById(id);
        return "redirect:/livros";
    }

    @GetMapping("/disponiveis")
    public String listarDisponiveis(Model model) {
        List<Livro> livros = livroRepository.findByStatus("disponível");
        model.addAttribute("livros", livros);
        return "templates.livros/listar";
    }
}
