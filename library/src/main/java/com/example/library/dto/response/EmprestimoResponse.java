package com.example.library.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "Dados retornados de um empréstimo")
public record EmprestimoResponse(
        @Schema(description = "ID único do empréstimo", example = "1") int id,
        @Schema(description = "ID do livro emprestado", example = "3") int livro_id,
        @Schema(description = "ID do usuário que realizou o empréstimo", example = "2") int usuario_id,
        @Schema(description = "Data em que o empréstimo foi realizado", example = "2025-03-16") LocalDate data_emprestimo,
        @Schema(description = "Data prevista para devolução (14 dias após o empréstimo)", example = "2025-03-30") LocalDate data_devolucao
) {}