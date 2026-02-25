package com.example.library.dto.request;

public record LivroRequest(
        String titulo,
        String autor,
        int ano_publicacao
) {}
