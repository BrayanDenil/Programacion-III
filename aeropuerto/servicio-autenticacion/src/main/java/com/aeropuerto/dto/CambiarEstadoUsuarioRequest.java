package com.aeropuerto.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CambiarEstadoUsuarioRequest {

    @NotNull(message = "El estado es obligatorio")
    private Boolean estado;
}
