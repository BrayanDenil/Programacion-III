package com.aeropuerto.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CancelarVueloRequest {
    @NotBlank
    private String motivo;
}