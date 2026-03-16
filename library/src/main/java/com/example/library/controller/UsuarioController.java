package com.example.library.controller;

import com.example.library.dto.request.UsuarioRequest;
import com.example.library.dto.response.UsuarioResponse;
import com.example.library.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/usuario")
@Tag(name = "Usuários", description = "Endpoints para gerenciamento de usuários")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(summary = "Listar todos os usuários", description = "Retorna uma lista com todos os usuários cadastrados")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = UsuarioResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @GetMapping
    public List<UsuarioResponse> listarUsuarios() {
        try {
            return usuarioService.listarUsuarios();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Buscar usuário por ID", description = "Retorna os dados de um usuário a partir do seu ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário encontrado",
                    content = @Content(schema = @Schema(implementation = UsuarioResponse.class))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @GetMapping("/{id}")
    public UsuarioResponse buscaPorUsuario(
            @Parameter(description = "ID do usuário", required = true) @PathVariable int id) {
        try {
            return usuarioService.buscaPorUsuario(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Cadastrar usuário", description = "Cadastra um novo usuário no sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuário cadastrado com sucesso",
                    content = @Content(schema = @Schema(implementation = UsuarioResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse cadastrarUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do usuário a ser cadastrado", required = true,
                    content = @Content(schema = @Schema(implementation = UsuarioRequest.class)))
            @RequestBody UsuarioRequest usuario) {
        try {
            return usuarioService.cadastrarUsuario(usuario);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Atualizar usuário", description = "Atualiza os dados de um usuário existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = UsuarioResponse.class))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @PutMapping("/{id}")
    public UsuarioResponse atualizarUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novos dados do usuário", required = true,
                    content = @Content(schema = @Schema(implementation = UsuarioRequest.class)))
            @RequestBody UsuarioRequest usuario,
            @Parameter(description = "ID do usuário a ser atualizado", required = true) @PathVariable int id) {
        try {
            return usuarioService.atualizarUsuario(usuario, id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Deletar usuário", description = "Remove um usuário do sistema pelo seu ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usuário deletado com sucesso", content = @Content),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarUsuario(
            @Parameter(description = "ID do usuário a ser deletado", required = true) @PathVariable int id) {
        try {
            usuarioService.deletarUsuario(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}