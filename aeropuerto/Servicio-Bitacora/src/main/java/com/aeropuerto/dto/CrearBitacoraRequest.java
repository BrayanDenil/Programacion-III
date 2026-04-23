package com.aeropuerto.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CrearBitacoraRequest {

    private Long idUsuario;

    @NotBlank
    private String tablaAfectada;

    @NotBlank
    private String accion;

    private String descripcion;
    private String ipOrigen;
    private String userAgent;
}