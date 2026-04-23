package com.aeropuerto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CrearAvionRequest {

    @NotBlank
    private String modelo;

    @NotNull
    private Integer capacidadTotal;

    @NotNull
    private Integer totalFilas;

    @NotNull
    private Integer totalColumnas;

    @NotNull
    private Long idAerolinea;
}