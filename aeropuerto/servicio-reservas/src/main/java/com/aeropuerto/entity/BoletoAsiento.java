package com.aeropuerto.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "boleto_asiento", schema = "reservas")
@Data
public class BoletoAsiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_boleto")
    private Long idBoleto;

    @Column(name = "id_segmento")
    private Long idSegmento;

    private Integer fila;
    private String columna;

    @Column(name = "id_asiento")
    private Long idAsiento;

    @Column(name = "id_vuelo")
    private Long idVuelo;
}