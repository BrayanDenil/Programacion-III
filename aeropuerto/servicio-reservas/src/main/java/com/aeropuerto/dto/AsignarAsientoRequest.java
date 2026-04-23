package com.aeropuerto.dto;

import lombok.Data;

@Data
public class AsignarAsientoRequest {

    private Long idAsiento;
    private Long idVuelo;
    private Long idSegmento;
    private Integer fila;
    private String columna;
}