package com.example.library.service;

import com.example.library.model.Usuario;
import com.example.library.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository=usuarioRepository;
    }

    public List<Usuario> listarUsuarios() throws SQLException {
        return usuarioRepository.findAll();
    }

    public Usuario buscaPorUsuario(int id) throws SQLException {
        return usuarioRepository.findUser(id);
    }

    public Usuario cadastrarUsuario(Usuario usuario) throws SQLException {
        return usuarioRepository.save(usuario);
    }

    public Usuario atualizarUsuario(Usuario usuario, int id) throws SQLException {
        usuario.setId(id);
        usuarioRepository.update(usuario);
        return usuario;
    }

    public void deletarUsuario(int id) throws SQLException {
        usuarioRepository.delete(id);
    }

}