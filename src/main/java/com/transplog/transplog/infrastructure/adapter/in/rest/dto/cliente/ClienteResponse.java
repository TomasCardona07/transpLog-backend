package com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente;

public record ClienteResponse(
    Integer id,
    String nombre,
    String telefono,
    String direccion
){}
