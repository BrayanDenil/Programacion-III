package com.aeropuerto.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AsignarRolRequest {
    @NotBlank(message = "El rol es obligatorio")
    private String rol;

}
