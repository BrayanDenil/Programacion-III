package com.aeropuerto.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CrearMaletaRequest {

    @NotNull
    private Long idBoleto;

    @NotNull
    private BigDecimal peso;

    @NotNull
    private Boolean esExtra;
}