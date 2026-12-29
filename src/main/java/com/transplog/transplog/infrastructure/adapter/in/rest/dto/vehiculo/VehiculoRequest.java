package com.transplog.transplog.infrastructure.adapter.in.rest.dto.vehiculo;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record VehiculoRequest(

    @NotBlank(message = "La placa es obligatoria")
    @Size(max = 10, message = "La placa no puede superar los 10 caracteres")
    String placa,

    @NotBlank(message = "El tipo de vehículo es obligatorio")
    @Size(max = 50, message = "El tipo no puede superar los 50 caracteres")
    String tipo,

    @NotNull(message = "La capacidad es obligatoria")
    @DecimalMin(value = "0.01", inclusive = true, message = "La capacidad debe ser mayor a 0")
    @Digits(integer = 8, fraction = 2, message = "La capacidad debe tener máximo 8 enteros y 2 decimales")
    BigDecimal capacidad,

    @NotNull(message = "La fecha de vencimiento del SOAT es obligatoria")
    LocalDate vencimientoSoat,
    
    @NotNull(message = "La fecha de vencimiento de la tecnomecánica es obligatoria")
    LocalDate vencimientoTecno
) {}
