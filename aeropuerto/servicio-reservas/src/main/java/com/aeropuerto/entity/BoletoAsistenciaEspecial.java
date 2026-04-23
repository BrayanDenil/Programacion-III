package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "boleto_asistencia_especial", schema = "reservas")
@Data
public class BoletoAsistenciaEspecial {

    @EmbeddedId
    private BoletoAsistenciaEspecialId id;

    @Column(name = "observacion")
    private String observacion;
}