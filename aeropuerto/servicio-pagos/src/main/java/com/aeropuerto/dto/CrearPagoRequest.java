package com.aeropuerto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CrearPagoRequest {

    @NotNull
    private Long idBoleto;

    @NotNull
    private BigDecimal monto;

    @NotBlank
    private String metodo;
}