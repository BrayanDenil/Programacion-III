package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "avion", schema = "vuelos")
@Data
public class Avion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_avion")
    private Long id;

    private String modelo;

    @Column(name = "capacidad_total")
    private Integer capacidadTotal;

    @Column(name = "total_filas")
    private Integer totalFilas;

    @Column(name = "total_columnas")
    private Integer totalColumnas;

    private Boolean estado;

    @ManyToOne
    @JoinColumn(name = "id_aerolinea")
    private Aerolinea aerolinea;
}