package com.example.library.service;

import com.example.library.dto.request.EmprestimoRequest;
import com.example.library.dto.response.EmprestimoResponse;
import com.example.library.mapper.EmprestimoMapper;
import com.example.library.model.Emprestimo;
import com.example.library.repository.EmprestimoRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final EmprestimoMapper mapper;

    public EmprestimoService(EmprestimoRepository emprestimoRepository, EmprestimoMapper mapper){
        this.emprestimoRepository=emprestimoRepository;
        this.mapper = mapper;
    }

    public List<EmprestimoResponse> listarEmprestimos() throws SQLException {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();

        return emprestimos.stream().map(mapper::toResponse).toList();
    }

    public EmprestimoResponse buscaPorEmprestimo(int id) throws SQLException {
        Emprestimo emprestimo = emprestimoRepository.findBook(id);

        return mapper.toResponse(emprestimo);
    }

    public EmprestimoResponse cadastrarEmprestimo(EmprestimoRequest request) throws SQLException {
        Emprestimo emprestimo = mapper.toEntity(request);

        Emprestimo salvo = emprestimoRepository.save(emprestimo);

        return mapper.toResponse(salvo);
    }

    public EmprestimoResponse atualizarEmprestimo(EmprestimoRequest request, int id) throws SQLException {
        Emprestimo emprestimo = mapper.toEntity(request);
        emprestimo.setId(id);

        emprestimoRepository.update(emprestimo);

        return mapper.toResponse(emprestimo);
    }

    public void deletarEmprestimo(int id) throws SQLException {
        emprestimoRepository.delete(id);
    }

}