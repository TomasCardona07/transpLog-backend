package com.transplog.transplog.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clientes")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cli")
    private Integer id;

    @Column(name = "nom_cli", nullable = false, length = 50)
    private String nombre;

    @Column(length = 15)
    private String telefono;

    @Column(length = 100)
    private String direccion;

    @Column(nullable = false)
    private Boolean activo;
}
