package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "aerolinea", schema = "vuelos")
@Data
public class Aerolinea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aerolinea")
    private Long id;

    private String nombre;
    private Boolean estado;
}