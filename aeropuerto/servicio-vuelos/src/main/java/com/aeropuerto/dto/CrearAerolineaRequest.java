package com.aeropuerto.dto;



import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CrearAerolineaRequest {
    @NotBlank
    private String nombre;
}