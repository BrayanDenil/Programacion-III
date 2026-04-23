package com.aeropuerto.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioAdminResponse {

        private Long id;
        private String nombre;
        private String email;
        private String rol;
        private Boolean estado;
    }

