package com.example.library.mapper;

import com.example.library.dto.request.LivroRequest;
import com.example.library.dto.response.LivroResponse;
import com.example.library.model.Livro;
import org.springframework.stereotype.Component;

@Component
public class LivroMapper {

    public Livro toEntity(LivroRequest request) {
        Livro entity = new Livro();
        entity.setAutor(request.autor());
        entity.setTitulo(request.titulo());
        entity.setAno_publicacao(request.ano_publicacao());
        return entity;
    }

    public LivroResponse toResponse(Livro entity){
        return new LivroResponse(
                entity.getId(),
                entity.getTitulo(),
                entity.getAutor(),
                entity.getAno_publicacao()
        );
    }
}
