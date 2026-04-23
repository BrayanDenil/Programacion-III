package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "abordaje", schema = "reservas")
@Data
public class Abordaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_abordaje")
    private Long id;

    @Column(name = "id_boleto", unique = true, nullable = false)
    private Long idBoleto;

    private String estado;

    @Column(name = "fecha_abordaje")
    private LocalDateTime fechaAbordaje;

    private String observacion;

    @Column(name = "id_usuario_registro")
    private Long idUsuarioRegistro;
}