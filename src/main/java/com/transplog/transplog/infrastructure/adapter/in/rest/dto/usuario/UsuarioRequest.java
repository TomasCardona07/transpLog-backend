package com.transplog.transplog.infrastructure.adapter.in.rest.dto.usuario;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(

    @NotBlank(message = "El nombre es obligatorio")
    String nombre,

    @NotBlank(message = "El usuario es obligatorio")
    String usuario,

    @NotBlank(message = "La contraseña es obligatoria")
    String contrasena
){} 
