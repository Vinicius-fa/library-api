package com.example.library.service;

import com.example.library.dto.request.LivroRequest;
import com.example.library.dto.response.LivroResponse;
import com.example.library.mapper.LivroMapper;
import com.example.library.model.Livro;
import com.example.library.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class LivroService {
    private final LivroRepository livroRepository;
    private final LivroMapper mapper;

    public LivroService(LivroRepository livroRepository, LivroMapper mapper){
        this.livroRepository=livroRepository;
        this.mapper = mapper;
    }

    public List<LivroResponse> listarLivros() throws SQLException {
        List<Livro> livros = livroRepository.findAll();

        return livros.stream().map(mapper::toResponse).toList();
    }

    public LivroResponse buscaPorLivro(int id) throws SQLException {
        Livro livro = livroRepository.findBook(id);

        return mapper.toResponse(livro);
    }

    public LivroResponse cadastrarLivro(LivroRequest request) throws SQLException {
        Livro livro = mapper.toEntity(request);

        Livro salvo = livroRepository.save(livro);

        return mapper.toResponse(salvo);
    }

    public LivroResponse atualizarLivro(LivroRequest request, int id) throws SQLException {
        Livro livro = mapper.toEntity(request);
        livro.setId(id);

        livroRepository.update(livro);

        return mapper.toResponse(livro);
    }

    public void deletarLivro(int id) throws SQLException {
        livroRepository.delete(id);
    }
}