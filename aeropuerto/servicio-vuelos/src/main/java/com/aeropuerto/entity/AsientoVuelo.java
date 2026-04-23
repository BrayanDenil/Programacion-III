package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "asiento_vuelo", schema = "configuracion")
@Data
public class AsientoVuelo {

    @EmbeddedId
    private AsientoVueloId id;

    @ManyToOne
    @MapsId("idAsiento")
    @JoinColumn(name = "id_asiento")
    private Asiento asiento;

    @ManyToOne
    @MapsId("idVuelo")
    @JoinColumn(name = "id_vuelo")
    private Vuelo vuelo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", columnDefinition = "estado_asiento_vuelo_enum")
    private EstadoAsientoVuelo estado;


    @Column(name = "fecha_salida")
    private LocalDateTime fechaSalida;


}