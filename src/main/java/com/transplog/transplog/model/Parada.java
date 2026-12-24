package com.transplog.transplog.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "paradas")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Parada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @Column(length = 100)
    private String direccion;

    private Integer orden;

    @Column(length = 20)
    private String estado;
}
