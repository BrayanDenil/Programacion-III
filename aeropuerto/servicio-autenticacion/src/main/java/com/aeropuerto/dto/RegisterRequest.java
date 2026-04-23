package com.aeropuerto.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class RegisterRequest {
        @NotBlank
        private String pasaporte;
        @NotBlank
        private String nombreCompleto;
        private LocalDate fechaNacimiento;
        private String nacionalidad;
        @NotBlank
        @Email
        private String email;
        private String codigoArea;
        private String telefono;
        private String telefonoEmergencia;
        private String direccion;
        @NotBlank
        private String password;
}