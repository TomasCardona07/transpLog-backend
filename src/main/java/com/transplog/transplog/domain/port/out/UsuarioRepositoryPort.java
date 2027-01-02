package com.transplog.transplog.domain.port.out;

import com.transplog.transplog.domain.model.Usuario;

public interface UsuarioRepositoryPort {

    Usuario registrarUsuario(Usuario usuario);
    
    boolean existePorUsuario(String usuario);

}
