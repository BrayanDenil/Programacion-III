package com.aeropuerto.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CrearVueloRequest {

    private String numeroVuelo;

    @NotNull
    private LocalDateTime fechaSalida;

    private LocalDateTime fechaLlegada;

    @NotNull
    private Long idAvion;

    @NotNull
    private Long idAerolinea;

    @NotNull
    private Long idAeropuertoOrigen;

    @NotNull
    private Long idAeropuertoDestino;

    private Long idEquipoTripulacion;
    private Boolean equipaje;
}