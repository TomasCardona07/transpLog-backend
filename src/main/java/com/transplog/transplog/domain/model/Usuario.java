package com.transplog.transplog.domain.model;

import com.transplog.transplog.domain.enums.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class Usuario {
    private Integer id;
    private String nombre;
    private String usuario;
    private String contrasena;
    private Rol rol;
    private Boolean activo;
}
