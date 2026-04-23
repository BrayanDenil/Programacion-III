package com.aeropuerto.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data
public class BoletoAsistenciaEspecialId implements Serializable {

    @Column(name = "id_boleto")
    private Long idBoleto;

    @Column(name = "id_tipo_asistencia")
    private Long idTipoAsistencia;
}