package com.example.library.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para cadastro ou atualização de um usuário")
public record UsuarioRequest(
        @Schema(description = "Nome completo do usuário", example = "João Silva") String nome,
        @Schema(description = "Endereço de e-mail do usuário", example = "joao.silva@email.com") String email
){}