package com.aeropuerto.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CrearBoletoRequest {

    @NotNull
    private Long idVuelo;

    @NotNull
    private Long idClaseTipo;

    @NotNull
    private BigDecimal precioTotal;

    @NotNull
    private String tipoPasajero;

    private Boolean requiereSillaRuedas;
    private Boolean requiereAsistenciaEspecial;
    private String observacionesAsistencia;
}