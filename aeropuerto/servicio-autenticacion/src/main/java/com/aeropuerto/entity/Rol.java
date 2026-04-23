package com.aeropuerto.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "rol", schema = "security")
@Data
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;
}