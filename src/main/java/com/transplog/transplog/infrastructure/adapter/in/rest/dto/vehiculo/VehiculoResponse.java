package com.transplog.transplog.infrastructure.adapter.in.rest.dto.vehiculo;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VehiculoResponse(
    Integer id,
    String placa,
    String tipo,
    BigDecimal capacidad,
    String estado,
    Boolean activo,
    LocalDate vencimientoSoat,
    LocalDate vencimientoTecno
) {}
