package com.example.library.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidade que representa um usuário da biblioteca")
public class Usuario {

    @Schema(description = "ID único do usuário", example = "1")
    private int id;

    @Schema(description = "Nome completo do usuário", example = "João Silva")
    private String nome;

    @Schema(description = "Endereço de e-mail do usuário", example = "joao.silva@email.com")
    private String email;

    public Usuario() {
    }

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}