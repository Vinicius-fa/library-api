package com.example.library.mapper;

import com.example.library.dto.request.UsuarioRequest;
import com.example.library.dto.response.UsuarioResponse;
import com.example.library.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequest request) {
        Usuario entity = new Usuario();
        entity.setNome(request.nome());
        entity.setEmail(request.email());
        return entity;
    }

    public UsuarioResponse toResponse(Usuario entity) {
        return new UsuarioResponse(
                entity.getId(),
                entity.getNome(),
                entity.getEmail()
        );
    }
}
