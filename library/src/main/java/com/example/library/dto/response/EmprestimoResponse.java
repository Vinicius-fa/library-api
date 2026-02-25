package com.example.library.dto.response;

import java.time.LocalDate;

public record EmprestimoResponse(
        int id,
        int livro_id,
        int usuario_id,
        LocalDate data_emprestimo,
        LocalDate data_devolucao
) {}
