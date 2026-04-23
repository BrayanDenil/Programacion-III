package com.aeropuerto.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CrearVueloTarifaRequest {

    @NotNull
    private Long idClaseTipo;

    @NotNull
    private BigDecimal precio;
}