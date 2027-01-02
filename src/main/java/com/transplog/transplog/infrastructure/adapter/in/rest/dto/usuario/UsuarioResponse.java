package com.transplog.transplog.infrastructure.adapter.in.rest.dto.usuario;

import com.transplog.transplog.domain.enums.Rol;

public record UsuarioResponse(
    Integer id,
    String nombre,
    String usuario,
    Rol rol,
    Boolean activo
    
) {}
