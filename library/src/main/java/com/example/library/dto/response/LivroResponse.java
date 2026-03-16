package com.example.library.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornados de um livro")
public record LivroResponse(
        @Schema(description = "ID único do livro", example = "1") int id,
        @Schema(description = "Título do livro", example = "Dom Casmurro") String titulo,
        @Schema(description = "Nome do autor", example = "Machado de Assis") String autor,
        @Schema(description = "Ano de publicação", example = "1899") int ano_publicacao
){}