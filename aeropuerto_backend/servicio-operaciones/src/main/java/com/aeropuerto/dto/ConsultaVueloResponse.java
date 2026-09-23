package com.aeropuerto.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ConsultaVueloResponse {

    private String numeroVuelo;

    private String modeloAvion;

    private String aerolinea;

    private String origen;

    private String destino;

    private LocalDateTime fechaSalida;

    private LocalDateTime fechaLlegada;

    private String estado;
}