package com.aeropuerto.dto;



import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CrearVueloSegmentadoRequest {

    @NotNull
    private Integer numeroSegmento;

    @NotNull
    private Long idAeropuertoOrigen;

    @NotNull
    private Long idAeropuertoDestino;

    @NotNull
    private LocalDateTime fechaSalida;

    private LocalDateTime fechaLlegada;
    private Integer duracion;
}