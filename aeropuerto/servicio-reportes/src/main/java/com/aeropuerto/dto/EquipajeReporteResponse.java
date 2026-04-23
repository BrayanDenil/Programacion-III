package com.aeropuerto.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class EquipajeReporteResponse {
    private Long idVuelo;
    private Integer totalMaletas;
    private BigDecimal pesoTotal;
    private BigDecimal costoExtraTotal;
}