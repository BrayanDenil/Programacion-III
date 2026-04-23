package com.aeropuerto.dto;


import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class MaletaResponse {
    private Long id;
    private Long idBoleto;
    private BigDecimal peso;
    private Boolean esExtra;
    private BigDecimal costoExtra;
}