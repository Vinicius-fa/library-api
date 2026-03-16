package com.example.library.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para cadastro ou atualização de um livro")
public record LivroRequest(
        @Schema(description = "Título do livro", example = "Dom Casmurro") String titulo,
        @Schema(description = "Nome do autor", example = "Machado de Assis") String autor,
        @Schema(description = "Ano de publicação", example = "1899") int ano_publicacao
) {}