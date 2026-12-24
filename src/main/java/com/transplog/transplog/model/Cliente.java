package com.transplog.transplog.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clientes")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer id;

    @Column(name = "nom_cliente", nullable = false, length = 50)
    private String nombre;

    @Column(length = 15)
    private String telefono;

    @Column(length = 100)
    private String direccion;
}
