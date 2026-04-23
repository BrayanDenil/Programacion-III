package com.aeropuerto.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data
public class AerolineaAeropuertoAutorizadoId implements Serializable {

    @Column(name = "id_aerolinea")
    private Long idAerolinea;

    @Column(name = "id_aeropuerto")
    private Long idAeropuerto;
}