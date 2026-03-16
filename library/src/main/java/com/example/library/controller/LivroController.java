package com.example.library.controller;

import com.example.library.dto.request.LivroRequest;
import com.example.library.dto.response.LivroResponse;
import com.example.library.service.LivroService;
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
@RequestMapping("/livro")
@Tag(name = "Livros", description = "Endpoints para gerenciamento de livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @Operation(summary = "Listar todos os livros", description = "Retorna uma lista com todos os livros cadastrados")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = LivroResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @GetMapping
    public List<LivroResponse> listarLivros() {
        try {
            return livroService.listarLivros();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Buscar livro por ID", description = "Retorna os dados de um livro a partir do seu ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Livro encontrado",
                    content = @Content(schema = @Schema(implementation = LivroResponse.class))),
            @ApiResponse(responseCode = "404", description = "Livro não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @GetMapping("/{id}")
    public LivroResponse buscaPorLivro(
            @Parameter(description = "ID do livro", required = true) @PathVariable int id) {
        try {
            return livroService.buscaPorLivro(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Cadastrar livro", description = "Cadastra um novo livro no sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Livro cadastrado com sucesso",
                    content = @Content(schema = @Schema(implementation = LivroResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LivroResponse cadastrarLivro(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do livro a ser cadastrado", required = true,
                    content = @Content(schema = @Schema(implementation = LivroRequest.class)))
            @RequestBody LivroRequest livro) {
        try {
            return livroService.cadastrarLivro(livro);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Atualizar livro", description = "Atualiza os dados de um livro existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Livro atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = LivroResponse.class))),
            @ApiResponse(responseCode = "404", description = "Livro não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @PutMapping("/{id}")
    public LivroResponse atualizarLivro(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novos dados do livro", required = true,
                    content = @Content(schema = @Schema(implementation = LivroRequest.class)))
            @RequestBody LivroRequest livro,
            @Parameter(description = "ID do livro a ser atualizado", required = true) @PathVariable int id) {
        try {
            return livroService.atualizarLivro(livro, id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Deletar livro", description = "Remove um livro do sistema pelo seu ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Livro deletado com sucesso", content = @Content),
            @ApiResponse(responseCode = "404", description = "Livro não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarLivro(
            @Parameter(description = "ID do livro a ser deletado", required = true) @PathVariable int id) {
        try {
            livroService.deletarLivro(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}