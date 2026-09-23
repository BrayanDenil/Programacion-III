package com.aeropuerto.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tipo_tripulante", schema = "tripulacion")
@Data
public class TipoTripulante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_tripulante")
    private Long id;

    private String nombre;
}