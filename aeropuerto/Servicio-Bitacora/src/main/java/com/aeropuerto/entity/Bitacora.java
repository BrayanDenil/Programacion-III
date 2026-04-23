package com.aeropuerto.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora", schema = "security")
@Data
public class Bitacora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bitacora")
    private Long id;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "tabla_afectada", nullable = false)
    private String tablaAfectada;

    @Column(nullable = false)
    private String accion;

    @Column(columnDefinition = "text")
    private String descripcion;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(name = "ip_origen")
    private String ipOrigen;

    @Column(name = "user_agent")
    private String userAgent;
}
