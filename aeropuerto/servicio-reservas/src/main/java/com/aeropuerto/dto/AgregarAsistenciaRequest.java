package com.aeropuerto.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AgregarAsistenciaRequest {

    @NotNull
    private Long idTipoAsistencia;

    private String observacion;
}