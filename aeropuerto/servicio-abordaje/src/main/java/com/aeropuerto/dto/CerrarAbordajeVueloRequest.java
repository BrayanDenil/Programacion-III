package com.aeropuerto.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CerrarAbordajeVueloRequest {

    @NotNull
    private Long idVuelo;
}