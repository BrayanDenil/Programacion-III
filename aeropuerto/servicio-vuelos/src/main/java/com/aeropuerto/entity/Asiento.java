package com.aeropuerto.entity;



import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "asiento", schema = "configuracion")
@Data
public class Asiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asiento")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_avion")
    private Avion avion;

    private Integer fila;
    private String columna;
    private String codigo;

    @ManyToOne
    @JoinColumn(name = "id_clasetipo")
    private ClaseTipo claseTipo;

    @ManyToOne
    @JoinColumn(name = "id_tipoubicacion")
    private TipoUbicacion tipoUbicacion;
}