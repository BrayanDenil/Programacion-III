package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "reserva", schema = "reservas")
@Data
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reserva")
    private Long id;

    @Column(name = "id_vuelo")
    private Long idVuelo;

    @Column(name = "id_asiento")
    private Long idAsiento;

    private String estado;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "fecha_salida")
    private LocalDateTime fechaSalida;

    @Column(name = "fecha_expiracion")
    private LocalDateTime fechaExpiracion;
}