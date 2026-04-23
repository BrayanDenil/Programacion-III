package com.aeropuerto.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VerificarCorreoRequest {

    @NotBlank
    private String token;
}
