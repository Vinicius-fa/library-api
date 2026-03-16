package com.example.library.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "Entidade que representa um empréstimo de livro")
public class Emprestimo {

    @Schema(description = "ID único do empréstimo", example = "1")
    private int id;

    @Schema(description = "ID do livro emprestado", example = "3")
    private int livro_id;

    @Schema(description = "ID do usuário que realizou o empréstimo", example = "2")
    private int usuario_id;

    @Schema(description = "Data em que o empréstimo foi realizado", example = "2025-03-16")
    private LocalDate data_emprestimo;

    @Schema(description = "Data prevista para devolução (14 dias após o empréstimo)", example = "2025-03-30")
    private LocalDate data_devolucao;

    public Emprestimo() {
    }

    public Emprestimo(int livro_id, int usuario_id, LocalDate data_emprestimo, LocalDate data_devolucao) {
        this.livro_id = livro_id;
        this.usuario_id = usuario_id;
        this.data_emprestimo = data_emprestimo;
        this.data_devolucao = data_devolucao;
    }

    public Emprestimo(int id, int livro_id, int usuario_id, LocalDate data_emprestimo, LocalDate data_devolucao) {
        this.id = id;
        this.livro_id = livro_id;
        this.usuario_id = usuario_id;
        this.data_emprestimo = data_emprestimo;
        this.data_devolucao = data_devolucao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLivro_id() {
        return livro_id;
    }

    public void setLivro_id(int livro_id) {
        this.livro_id = livro_id;
    }

    public int getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(int usuario_id) {
        this.usuario_id = usuario_id;
    }

    public LocalDate getData_emprestimo() {
        return data_emprestimo;
    }

    public void setData_emprestimo(LocalDate data_emprestimo) {
        this.data_emprestimo = data_emprestimo;
    }

    public LocalDate getData_devolucao() {
        return data_devolucao;
    }

    public void setData_devolucao(LocalDate data_devolucao) {
        this.data_devolucao = data_devolucao;
    }
}