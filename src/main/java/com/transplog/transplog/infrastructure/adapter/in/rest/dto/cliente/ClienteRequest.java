package com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequest(
    @NotBlank(message = "El nombre es obligatorio")
    String nombre,

    @NotBlank(message = "El telefono es obligatorio")
    String telefono,

    @NotBlank(message = "La direccion es obligatoria")
    String direccion

) {}
