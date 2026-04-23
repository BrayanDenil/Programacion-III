package com.aeropuerto.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CrearAeropuertoRequest {
    @NotBlank
    private String nombre;
    private String ciudad;
    private String pais;
}