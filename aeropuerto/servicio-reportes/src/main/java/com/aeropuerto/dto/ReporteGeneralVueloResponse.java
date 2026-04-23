package com.aeropuerto.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReporteGeneralVueloResponse {
    private IngresoVueloResponse ingresos;
    private AbordajeReporteResponse abordaje;
    private EquipajeReporteResponse equipaje;
    private OcupacionVueloResponse ocupacion;
}