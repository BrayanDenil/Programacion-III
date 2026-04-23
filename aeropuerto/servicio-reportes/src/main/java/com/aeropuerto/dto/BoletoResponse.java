package com.aeropuerto.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BoletoResponse {
    private Long id;
    private Long idUsuario;
    private Long idVuelo;
    private String estado;
    private String tipoPasajero;
    private BigDecimal precioTotal;
}