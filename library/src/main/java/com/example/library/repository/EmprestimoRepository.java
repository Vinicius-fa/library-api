package com.example.library.repository;
import com.example.library.model.Emprestimo;
import com.example.library.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmprestimoRepository {

    public List<Emprestimo> findAll() throws SQLException {
        String sql = "SELECT id, livro_id, usuario_id, data_emprestimo, data_devolucao FROM emprestimo";
        List<Emprestimo> lista_emprestimos = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                lista_emprestimos.add(searchLoan(rs));
            }
            return lista_emprestimos;
        }
    }

    public Emprestimo findBook(int id) throws SQLException {
        String sql = "SELECT id, livro_id, uduario_id, data_emprestimo, data_devolucao FROM emprestimo WHERE id = ?";
        Emprestimo emprestimo = new Emprestimo();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                emprestimo = searchLoan(rs);
            }
            return emprestimo;
        }
    }

    public Emprestimo save(Emprestimo emprestimo) throws SQLException {
        String sql = "INSERT INTO emprestimo(livro_id, usuario_id, data_emprestimo, data_devolucao) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stmt.setInt(1, emprestimo.getLivro_id());
            stmt.setInt(2, emprestimo.getUsuario_id());
            stmt.setTimestamp(3, Timestamp.valueOf(emprestimo.getData_emprestimo().atStartOfDay()));
            stmt.setTimestamp(4, Timestamp.valueOf(emprestimo.getData_devolucao().atStartOfDay()));
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()){
                emprestimo.setId(rs.getInt(1));
                return emprestimo;
            }

        }
        throw new RuntimeException("Erro ao inserir o empréstimo!");
    }

    public void update(Emprestimo emprestimo) throws SQLException {
        String sql = "UPDATE emprestimo SET livro_id = ?, usuario_id = ?, data_emprestimo = ?, data_devolucao = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, emprestimo.getLivro_id());
            stmt.setInt(2, emprestimo.getUsuario_id());
            stmt.setTimestamp(3, Timestamp.valueOf(emprestimo.getData_emprestimo().atStartOfDay()));
            stmt.setTimestamp(4, Timestamp.valueOf(emprestimo.getData_devolucao().atStartOfDay()));
            stmt.setInt(5, emprestimo.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM emprestimo WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Emprestimo searchLoan(ResultSet rs) throws SQLException {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(rs.getInt("id"));
        emprestimo.setLivro_id(rs.getInt("livro_id"));
        emprestimo.setUsuario_id(rs.getInt("usuario_id"));
        emprestimo.setData_emprestimo(rs.getTimestamp("data_emprestimo").toLocalDateTime().toLocalDate());
        emprestimo.setData_devolucao(rs.getTimestamp("data_devolucao").toLocalDateTime().toLocalDate());
        return emprestimo;
    }

}