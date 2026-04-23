package com.aeropuerto.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AbordajeReporteResponse {
    private Long idVuelo;
    private Integer abordados;
    private Integer noAbordados;
}
