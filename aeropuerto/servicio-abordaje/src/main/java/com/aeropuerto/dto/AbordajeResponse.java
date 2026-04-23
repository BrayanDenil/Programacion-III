package com.aeropuerto.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AbordajeResponse {
    private Long id;
    private Long idBoleto;
    private String estado;
    private LocalDateTime fechaAbordaje;
    private String observacion;
    private Long idUsuarioRegistro;
}