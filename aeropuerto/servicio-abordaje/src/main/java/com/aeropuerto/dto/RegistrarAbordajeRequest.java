package com.aeropuerto.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegistrarAbordajeRequest {

    @NotNull
    private Long idBoleto;

    private String observacion;
}
