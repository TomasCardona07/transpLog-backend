package com.transplog.transplog.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class Cliente {

    private Integer id;
    private String nombre;
    private String telefono;
    private String direccion;
    private Boolean activo;


    public void validar(){
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (telefono == null || telefono.isBlank()) {
           throw new IllegalArgumentException("El teléfono es obligatorio");
        }

        if (direccion == null || direccion.isBlank()) {
           throw new IllegalArgumentException("La dirección es obligatoria");
        }
    }

}
