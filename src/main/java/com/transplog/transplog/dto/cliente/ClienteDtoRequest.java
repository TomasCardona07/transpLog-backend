package com.transplog.transplog.dto.cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ClienteDtoRequest(
    
    @NotBlank(message = "El nombre del cliente es obligatorio")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    String nombre,

    @NotBlank(message = "El telefono del cliente es obligatorio")
    @Size(max = 15, message = "El teléfono no puede superar los 15 caracteres")
    @Pattern(regexp = "^[0-9+\\-\\s]*$", message = "El teléfono solo debe contener números y símbolos válidos")
    String telefono,

    @NotBlank(message = "La direccion del cliente es obligatoria")
    @Size(max = 100, message = "La dirección no puede superar los 100 caracteres")
    String direccion
    
) {}
