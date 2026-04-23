package com.aeropuerto.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CrearTipoUbicacionRequest {
    @NotBlank
    private String nombre;
}