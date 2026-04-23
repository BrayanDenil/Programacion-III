package com.aeropuerto.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AbordajeItemResponse {
    private Long id;
    private Long idBoleto;
    private String estado;
    private LocalDateTime fechaAbordaje;
    private String observacion;
    private Long idUsuarioRegistro;
}