package com.transplog.transplog.domain.service;

import com.transplog.transplog.domain.model.Usuario;
import com.transplog.transplog.domain.port.in.usuario.UsuarioUseCase;
import com.transplog.transplog.domain.port.out.PasswordHasherPort;
import com.transplog.transplog.domain.port.out.UsuarioRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UsuarioService implements UsuarioUseCase  {

    private final UsuarioRepositoryPort repositoryPort;
    private final PasswordHasherPort hasherPort;


    @Override
    public Usuario registrarUsuario(Usuario usuario) {
        if (repositoryPort.existePorUsuario(usuario.getUsuario())) {
            throw new IllegalArgumentException("El usuario ya existe");
        }
        
        usuario.setContrasena(hasherPort.encriptar(usuario.getContrasena()));
        usuario.setActivo(true);

        return repositoryPort.registrarUsuario(usuario);
    }
    
}
