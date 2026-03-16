package com.example.library.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidade que representa um livro no sistema")
public class Livro {

    @Schema(description = "ID único do livro", example = "1")
    private int id;

    @Schema(description = "Título do livro", example = "Dom Casmurro")
    private String titulo;

    @Schema(description = "Nome do autor", example = "Machado de Assis")
    private String autor;

    @Schema(description = "Ano de publicação", example = "1899")
    private int ano_publicacao;

    public Livro() {
    }

    public Livro(String titulo, String autor, int ano_publicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano_publicacao = ano_publicacao;
    }

    public Livro(int id, String titulo, String autor, int ano_publicacao) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano_publicacao = ano_publicacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAno_publicacao() {
        return ano_publicacao;
    }

    public void setAno_publicacao(int ano_publicacao) {
        this.ano_publicacao = ano_publicacao;
    }
}