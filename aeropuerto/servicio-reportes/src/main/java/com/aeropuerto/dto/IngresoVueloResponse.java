package com.aeropuerto.dto;


import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class IngresoVueloResponse {
    private Long idVuelo;
    private BigDecimal totalIngresos;
    private Integer totalBoletos;
}