package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "aerolinea_aeropuerto_autorizado", schema = "vuelos")
@Data
public class AerolineaAeropuertoAutorizado {

    @EmbeddedId
    private AerolineaAeropuertoAutorizadoId id;

    @ManyToOne
    @MapsId("idAerolinea")
    @JoinColumn(name = "id_aerolinea")
    private Aerolinea aerolinea;

    @ManyToOne
    @MapsId("idAeropuerto")
    @JoinColumn(name = "id_aeropuerto")
    private Aeropuerto aeropuerto;
}