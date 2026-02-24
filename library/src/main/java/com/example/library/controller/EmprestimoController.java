package com.example.library.controller;

import com.example.library.model.Emprestimo;
import com.example.library.service.EmprestimoService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/emprestimo")
public class EmprestimoController {

    private EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService){
        this.emprestimoService=emprestimoService;
    }

    @GetMapping
    public List<Emprestimo> listarEmprestimos() {
        try {
            return emprestimoService.listarEmprestimos();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Emprestimo buscaPorEmprestimo(@RequestBody Emprestimo emprestimo, @PathVariable int id){
        try {
            return emprestimoService.buscaPorEmprestimo(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @PostMapping
    public Emprestimo cadastrarEmprestimo(@RequestBody Emprestimo emprestimo){
        try {
            return emprestimoService.cadastrarEmprestimo(emprestimo);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/{id}")
    public Emprestimo atualizarEmprestimo(@RequestBody Emprestimo emprestimo, @PathVariable int id){
        try {
            return emprestimoService.atualizarEmprestimo(emprestimo, id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void deletarEmprestimo(@PathVariable int id){
        try {
            emprestimoService.deletarEmprestimo(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}