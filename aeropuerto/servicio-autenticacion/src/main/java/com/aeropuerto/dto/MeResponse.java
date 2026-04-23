package com.aeropuerto.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeResponse {

    private Long id;
    private String nombre;
    private String email;
    private List<String> roles;
    private Boolean estado;
}