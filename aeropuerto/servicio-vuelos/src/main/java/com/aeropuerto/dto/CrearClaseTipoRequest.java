package com.aeropuerto.dto;



import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CrearClaseTipoRequest {
    @NotBlank
    private String nombre;
}