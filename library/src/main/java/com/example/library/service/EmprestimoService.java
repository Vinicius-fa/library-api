package com.example.library.service;

import com.example.library.model.Emprestimo;
import com.example.library.repository.EmprestimoRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class EmprestimoService {

    private EmprestimoRepository emprestimoRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository){
        this.emprestimoRepository=emprestimoRepository;
    }

    public List<Emprestimo> listarEmprestimos() throws SQLException {
        return emprestimoRepository.findAll();
    }

    public Emprestimo buscaPorEmprestimo(int id) throws SQLException {
        return emprestimoRepository.findBook(id);
    }

    public Emprestimo cadastrarEmprestimo(Emprestimo emprestimo) throws SQLException {
        return emprestimoRepository.save(emprestimo);
    }

    public Emprestimo atualizarEmprestimo(Emprestimo emprestimo, int id) throws SQLException {
        emprestimo.setId(id);
        emprestimoRepository.update(emprestimo);
        return emprestimo;
    }

    public void deletarEmprestimo(int id) throws SQLException {
        emprestimoRepository.delete(id);
    }

}