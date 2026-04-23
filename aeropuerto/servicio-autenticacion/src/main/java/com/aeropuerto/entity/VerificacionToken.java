package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name="verificacion_token", schema = "security")
@Data
public class VerificacionToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_verificacion_token")
    private Long id;

    @Column(name= "id_usuario",nullable = false)
    private Long idUsuario;


    @Column(nullable= false, unique= true)
    private String token;


    @Column(name= "fecha_expiracion")
    private LocalDateTime fechaExpiracion;


    @Column(nullable = false)
    private Boolean usado= false;





}
