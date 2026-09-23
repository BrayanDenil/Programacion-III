package com.aeropuerto.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DisponibilidadAsientosResponse {
    private Long idVuelo;
    private Long totalAsientos;
    private Long asientosLibres;
    private Long asientosReservados;
    private Long asientosVendidos;
    private Double porcentajeOcupacion;
}