package com.example.library.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para registro ou atualização de um empréstimo")
public record EmprestimoRequest(
        @Schema(description = "ID do livro a ser emprestado", example = "1") int livro_id,
        @Schema(description = "ID do usuário que está realizando o empréstimo", example = "2") int usuario_id
) {}