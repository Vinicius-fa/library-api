package com.example.library.repository;
import com.example.library.model.Livro;
import com.example.library.utils.Conexao;
import org.springframework.stereotype.Repository;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class LivroRepository {

    public List<Livro> findAll() throws SQLException {
        String sql = "SELECT id, titulo, autor, ano_publicacao FROM livro";
        List<Livro> lista_livros = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                lista_livros.add(searchBook(rs));
            }
            return lista_livros;
        }
    }

    public Livro findBook(int id) throws SQLException {
        String sql = "SELECT id, titulo, autor, ano_publicacao FROM livro WHERE id = ?";
        Livro livro = new Livro();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()){
                livro = searchBook(rs);
            }
        }
        return livro;
    }

    public Livro save(Livro livro) throws SQLException {
        String sql = "INSERT INTO livro(titulo, autor, ano_publicacao) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAno_publicacao());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()){
                livro.setId(rs.getInt(1));
                return livro;
            }

        }
        throw new RuntimeException("Erro ao inserir o livro!");
    }

    public void update(Livro livro) throws SQLException {
        String sql = "UPDATE livro SET titulo = ?, autor = ?, ano_publicacao = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAno_publicacao());
            stmt.setInt(4, livro.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM livro WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Livro searchBook(ResultSet rs) throws SQLException {
        Livro livro = new Livro();
        livro.setId(rs.getInt("id"));
        livro.setTitulo(rs.getString("titulo"));
        livro.setAutor(rs.getString("autor"));
        livro.setAno_publicacao(rs.getInt("ano_publicacao"));
        return livro;
    }

}