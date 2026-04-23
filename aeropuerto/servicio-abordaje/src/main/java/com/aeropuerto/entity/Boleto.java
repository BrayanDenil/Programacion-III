package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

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
}