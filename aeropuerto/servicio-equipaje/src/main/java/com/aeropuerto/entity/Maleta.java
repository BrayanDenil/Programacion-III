package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "maleta", schema = "equipaje")
@Data
public class Maleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_maleta")
    private Long id;

    @Column(name = "id_boleto", nullable = false)
    private Long idBoleto;

    @Column(nullable = false)
    private BigDecimal peso;

    @Column(name = "es_extra", nullable = false)
    private Boolean esExtra;

    @Column(name = "costo_extra", nullable = false)
    private BigDecimal costoExtra;
}
