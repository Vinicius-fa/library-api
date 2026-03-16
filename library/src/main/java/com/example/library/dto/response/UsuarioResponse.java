package com.example.library.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornados de um usuário")
public record UsuarioResponse(
        @Schema(description = "ID único do usuário", example = "1") int id,
        @Schema(description = "Nome completo do usuário", example = "João Silva") String nome,
        @Schema(description = "Endereço de e-mail do usuário", example = "joao.silva@email.com") String email
){}