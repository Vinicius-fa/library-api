package com.example.library.controller;

import com.example.library.dto.request.EmprestimoRequest;
import com.example.library.dto.response.EmprestimoResponse;
import com.example.library.service.EmprestimoService;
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
@RequestMapping("/emprestimo")
@Tag(name = "Empréstimos", description = "Endpoints para gerenciamento de empréstimos de livros")
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @Operation(summary = "Listar todos os empréstimos", description = "Retorna uma lista com todos os empréstimos registrados")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = EmprestimoResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @GetMapping
    public List<EmprestimoResponse> listarEmprestimos() {
        try {
            return emprestimoService.listarEmprestimos();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Buscar empréstimo por ID", description = "Retorna os dados de um empréstimo a partir do seu ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Empréstimo encontrado",
                    content = @Content(schema = @Schema(implementation = EmprestimoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Empréstimo não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @GetMapping("/{id}")
    public EmprestimoResponse buscaPorEmprestimo(
            @Parameter(description = "ID do empréstimo", required = true) @PathVariable int id) {
        try {
            return emprestimoService.buscaPorEmprestimo(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Registrar empréstimo", description = "Registra um novo empréstimo. A data de empréstimo é definida como a data atual e a data de devolução é calculada automaticamente para 14 dias depois.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Empréstimo registrado com sucesso",
                    content = @Content(schema = @Schema(implementation = EmprestimoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmprestimoResponse cadastrarEmprestimo(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do empréstimo a ser registrado", required = true,
                    content = @Content(schema = @Schema(implementation = EmprestimoRequest.class)))
            @RequestBody EmprestimoRequest emprestimo) {
        try {
            return emprestimoService.cadastrarEmprestimo(emprestimo);
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Atualizar empréstimo", description = "Atualiza os dados de um empréstimo existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Empréstimo atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = EmprestimoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Empréstimo não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @PutMapping("/{id}")
    public EmprestimoResponse atualizarEmprestimo(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novos dados do empréstimo", required = true,
                    content = @Content(schema = @Schema(implementation = EmprestimoRequest.class)))
            @RequestBody EmprestimoRequest emprestimo,
            @Parameter(description = "ID do empréstimo a ser atualizado", required = true) @PathVariable int id) {
        try {
            return emprestimoService.atualizarEmprestimo(emprestimo, id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Operation(summary = "Deletar empréstimo", description = "Remove um empréstimo do sistema pelo seu ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Empréstimo deletado com sucesso", content = @Content),
            @ApiResponse(responseCode = "404", description = "Empréstimo não encontrado", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content)
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarEmprestimo(
            @Parameter(description = "ID do empréstimo a ser deletado", required = true) @PathVariable int id) {
        try {
            emprestimoService.deletarEmprestimo(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}