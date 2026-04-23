package com.aeropuerto.dto;


import lombok.Data;

@Data
public class BoletoResponse {
    private Long id;
    private Long idUsuario;
    private Long idVuelo;
    private String estado;
}