package com.aeropuerto.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "equipo_tripulacion", schema = "tripulacion")
@Data
public class EquipoTripulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo_tripulacion")
    private Long id;

    @Column(name = "id_aerolinea")
    private Long idAerolinea;

    private Boolean estado;
}