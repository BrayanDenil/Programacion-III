package com.aeropuerto.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "boleto", schema = "reservas")
@Data
public class Boleto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_boleto")
    private Long id;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "id_vuelo")
    private Long idVuelo;

    private String estado;

    @Column(name = "tipo_pasajero")
    private String tipoPasajero;

    @Column(name = "tiene_asiento")
    private Boolean tieneAsiento;

    @Column(name = "precio_total")
    private BigDecimal precioTotal;

    @Column(name = "id_clasetipo")
    private Long idClaseTipo;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "requiere_silla_ruedas")
    private Boolean requiereSillaRuedas;

    @Column(name = "requiere_asistencia_especial")
    private Boolean requiereAsistenciaEspecial;

    @Column(name = "observaciones_asistencia")
    private String observacionesAsistencia;

    @Column(name = "motivo_cancelacion")
    private String motivoCancelacion;
}