package com.transplog.transplog.service;

import org.springframework.stereotype.Service;

import com.transplog.transplog.dto.usuario.UsuarioDtoRequest;
import com.transplog.transplog.dto.usuario.UsuarioDtoResponse;
import com.transplog.transplog.model.Usuario;
import com.transplog.transplog.repository.UsuarioRepository;

import jakarta.transaction.Transactional;

@Service
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    private UsuarioDtoResponse convertirADto(Usuario usuario){
        return new UsuarioDtoResponse(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getUsuario(),
            usuario.getRol().getNombre()
        );
    }

    @Transactional
    public UsuarioDtoResponse registrarUsuario(UsuarioDtoRequest request){
        
    }
}
