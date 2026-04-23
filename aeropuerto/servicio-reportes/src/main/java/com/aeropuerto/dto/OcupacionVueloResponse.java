package com.aeropuerto.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OcupacionVueloResponse {
    private Long idVuelo;
    private Integer totalBoletos;
    private Integer abordados;
    private Integer noAbordados;
}
