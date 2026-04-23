package com.aeropuerto.dto;



import com.aeropuerto.entity.EstadoAsientoVuelo;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CambiarEstadoAsientoVueloRequest {
    @NotBlank
    private EstadoAsientoVuelo estado;
}