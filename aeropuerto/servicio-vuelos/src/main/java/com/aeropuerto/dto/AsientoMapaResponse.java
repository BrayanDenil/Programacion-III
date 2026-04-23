package com.aeropuerto.dto;

import com.aeropuerto.entity.EstadoAsientoVuelo;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AsientoMapaResponse {
    private Long idAsiento;
    private Integer fila;
    private String columna;
    private String codigo;
    private EstadoAsientoVuelo estado;
    private Long idClaseTipo;
    private String clase;
    private Long idTipoUbicacion;
    private String tipoUbicacion;


}
