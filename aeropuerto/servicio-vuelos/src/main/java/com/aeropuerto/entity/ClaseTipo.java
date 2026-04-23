package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "clasetipo", schema = "configuracion")
@Data
public class ClaseTipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_clasetipo")
    private Long id;

    private String nombre;
}