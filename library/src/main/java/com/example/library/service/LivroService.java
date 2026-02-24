package com.example.library.service;

import com.example.library.model.Livro;
import com.example.library.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class LivroService {
    private LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository=livroRepository;
    }

    public List<Livro> listarLivros() throws SQLException {
        return livroRepository.findAll();
    }

    public Livro buscaPorLivro(int id) throws SQLException {
        return livroRepository.findBook(id);
    }

    public Livro cadastrarLivro(Livro livro) throws SQLException {
        return livroRepository.save(livro);
    }

    public Livro atualizarLivro(Livro livro, int id) throws SQLException {
        livro.setId(id);
        livroRepository.update(livro);
        return livro;
    }

    public void deletarLivro(int id) throws SQLException {
        livroRepository.delete(id);
    }
}