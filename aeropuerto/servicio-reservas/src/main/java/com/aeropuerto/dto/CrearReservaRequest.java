package com.aeropuerto.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CrearReservaRequest {

        @NotNull
        private Long idVuelo;

        @NotNull
        private Long idAsiento;

        @NotNull
        private LocalDateTime fechaSalida;
}