package com.aeropuerto.dto;

import lombok.Data;

@Data
public class VueloResponse {
    private Long id;
    private String numeroVuelo;
    private String estado;
}