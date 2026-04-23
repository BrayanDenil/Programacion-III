package com.aeropuerto.entity;



import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "vuelo_tarifa", schema = "vuelos")
@Data
public class VueloTarifa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vuelo_tarifa")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_vuelo")
    private Vuelo vuelo;

    @ManyToOne
    @JoinColumn(name = "id_clasetipo")
    private ClaseTipo claseTipo;

    private BigDecimal precio;
}