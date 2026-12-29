package com.transplog.transplog.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

import com.transplog.transplog.domain.enums.EstadoVehiculo;

@Entity
@Table(name = "vehiculos")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class VehiculoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 10)
    private String placa;

    @Column(length = 50)
    private String tipo;

    @Column(precision = 10, scale = 2)
    private BigDecimal capacidad;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private EstadoVehiculo estado;

    @Column(nullable = false)
    private Boolean activo;

    @Column(name = "vencimiento_soat")
    private LocalDate vencimientoSoat;

    @Column(name = "vencimiento_tecno")
    private LocalDate vencimientoTecno;
}