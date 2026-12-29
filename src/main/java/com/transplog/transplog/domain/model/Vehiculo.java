package com.transplog.transplog.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.transplog.transplog.domain.enums.EstadoVehiculo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
public class Vehiculo {

    private Integer id;
    private String placa;
    private String tipo;
    private BigDecimal capacidad;
    private EstadoVehiculo estado;
    private Boolean activo;
    private LocalDate vencimientoSoat;
    private LocalDate vencimientoTecno;

    public void validar() {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("La placa es obligatoria");
        }

        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("El tipo de vehículo es obligatorio");
        }

        if (capacidad == null || capacidad.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a cero");
        }

        if (vencimientoSoat == null) {
            throw new IllegalArgumentException("La fecha de vencimiento del SOAT es obligatoria");
        }

        if (vencimientoTecno == null) {
            throw new IllegalArgumentException("La fecha de vencimiento de la tecnomecánica es obligatoria");
        }
    }

}