package com.example.library.mapper;

import com.example.library.dto.request.EmprestimoRequest;
import com.example.library.dto.response.EmprestimoResponse;
import com.example.library.model.Emprestimo;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class EmprestimoMapper {

    public Emprestimo toEntity(EmprestimoRequest request) {
        Emprestimo entity = new Emprestimo();
        entity.setLivro_id(request.livro_id());
        entity.setUsuario_id(request.usuario_id());
        entity.setData_emprestimo(LocalDate.now());
        entity.setData_devolucao(LocalDate.now().plusDays(14));
        return entity;
    }

    public EmprestimoResponse toResponse(Emprestimo entity) {
        return new EmprestimoResponse(
                entity.getId(),
                entity.getLivro_id(),
                entity.getUsuario_id(),
                entity.getData_emprestimo(),
                entity.getData_devolucao()
        );
    }
}