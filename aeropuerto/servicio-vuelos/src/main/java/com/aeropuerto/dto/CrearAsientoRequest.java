package com.aeropuerto.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CrearAsientoRequest {

    @NotNull
    private Integer fila;

    @NotBlank
    private String columna;

    @NotNull
    private Long idClaseTipo;

    @NotNull
    private Long idTipoUbicacion;
}