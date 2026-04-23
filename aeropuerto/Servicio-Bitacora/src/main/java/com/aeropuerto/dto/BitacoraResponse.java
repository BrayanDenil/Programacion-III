package com.aeropuerto.dto;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BitacoraResponse {
    private Long id;
    private Long idUsuario;
    private String tablaAfectada;
    private String accion;
    private String descripcion;
    private LocalDateTime fecha;
    private String ipOrigen;
    private String userAgent;
}