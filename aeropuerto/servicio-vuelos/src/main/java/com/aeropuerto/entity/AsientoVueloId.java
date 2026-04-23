package com.aeropuerto.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data
public class AsientoVueloId implements Serializable {

    @Column(name = "id_asiento")
    private Long idAsiento;

    @Column(name = "id_vuelo")
    private Long idVuelo;
}