package com.aeropuerto.dto;

import lombok.Data;

@Data
public class AsientoVueloDetalleResponse {
    private Long idAsiento;
    private Integer fila;
    private String columna;
    private String codigo;
    private String estado;
    private Long idClaseTipo;
    private String clase;
    private Long idTipoUbicacion;
    private String tipoUbicacion;
}
