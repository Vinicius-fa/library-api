package com.example.library.controller;

import com.example.library.model.Livro;
import com.example.library.service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/livro")
public class LivroController {
    private LivroService livroService;

    public LivroController(LivroService livroService){
        this.livroService=livroService;
    }

    @GetMapping
    public List<Livro> listarLivros() {
        try {
            return livroService.listarLivros();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Livro buscaPorLivro(@RequestBody Livro livro, @PathVariable int id){
        try {
            return livroService.buscaPorLivro(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @PostMapping
    public Livro cadastrarLivro(@RequestBody Livro livro){
        try {
            return livroService.cadastrarLivro(livro);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/{id}")
    public Livro atualizarLivro(@RequestBody Livro livro, @PathVariable int id){
        try {
            return livroService.atualizarLivro(livro, id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void deletarLivro(@PathVariable int id){
        try {
            livroService.deletarLivro(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}