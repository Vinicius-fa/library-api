package com.example.library.service;

import com.example.library.dto.request.UsuarioRequest;
import com.example.library.dto.response.UsuarioResponse;
import com.example.library.mapper.UsuarioMapper;
import com.example.library.model.Usuario;
import com.example.library.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper mapper;

    public UsuarioService(UsuarioRepository usuarioRepository, UsuarioMapper mapper) {
        this.usuarioRepository = usuarioRepository;
        this.mapper = mapper;
    }

    public List<UsuarioResponse> listarUsuarios() throws SQLException {
        List<Usuario> usuarios = usuarioRepository.findAll();

        return usuarios.stream().map(mapper::toResponse).toList();
    }

    public UsuarioResponse buscaPorUsuario(int id) throws SQLException {
        Usuario usuario = usuarioRepository.findUser(id);

        return mapper.toResponse(usuario);
    }

    public UsuarioResponse cadastrarUsuario(UsuarioRequest request) throws SQLException {
        Usuario usuario = mapper.toEntity(request);

        Usuario salvo = usuarioRepository.save(usuario);

        return mapper.toResponse(salvo);
    }

    public UsuarioResponse atualizarUsuario(UsuarioRequest request, int id) throws SQLException {
        Usuario usuario = mapper.toEntity(request);
        usuario.setId(id);

        usuarioRepository.update(usuario);

        return mapper.toResponse(usuario);
    }

    public void deletarUsuario(int id) throws SQLException {
        usuarioRepository.delete(id);
    }

}