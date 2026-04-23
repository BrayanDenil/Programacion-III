package com.aeropuerto.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CrearAutorizacionAeropuertoRequest {
    @NotNull
    private Long idAerolinea;
    @NotNull
    private Long idAeropuerto;
}