package com.example.library.dto.response;

public record LivroResponse (
        int id,
        String titulo,
        String autor,
        int ano_publicacao
){}
