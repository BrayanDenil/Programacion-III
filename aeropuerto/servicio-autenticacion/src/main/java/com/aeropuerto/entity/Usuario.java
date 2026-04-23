package com.aeropuerto.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuario", schema = "usuarios")
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long id;


    @NotBlank(message = "El pasaporte es obligatorio")
    @Size(max = 15, message = "El pasaporte no puede tener más de 15 caracteres")
    @Column(nullable = false, unique = true, length = 20)
    private String pasaporte;

    @NotBlank(message = "El nombre completo es obligatorio")
    @Column(name = "nombre_completo", nullable = false, length = 100)
    private String nombreCompleto;


    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;


    @NotBlank(message = "La nacionalidad es obligatoria")
    @Column(length = 50)
    private String nacionalidad;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo inválido")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank(message = "El código de área es obligatorio")
    @Column(name = "codigo_area", length = 10)
    private String codigoArea;




    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "\\d{8}", message = "El teléfono debe tener 8 dígitos")
    @Column(length = 20)
    private String telefono;

    @NotBlank(message = "El teléfono de emergencia es obligatorio")
    @Column(name = "telefono_emergencia", length = 20)
    private String telefonoEmergencia;

    @NotBlank(message = "La dirección es obligatoria")
    @Column(columnDefinition = "text")
    private String direccion;



    @Column(nullable = false)
    private Boolean estado = true;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @NotBlank(message = "La contraseña es obligatoria")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{6,}$",
            message = "La contraseña debe incluir mayúscula, número, carácter especial y mínimo 6 caracteres"
    )
    @Column(name = "password_hash")
    private String passwordHash;


    @Column(name = "ultimo_login")
    private LocalDateTime ultimoLogin;

    @Column(name = "intentos_fallidos", nullable = false)
    private Integer intentosFallidos = 0;

    @Column(name = "bloqueado_hasta")
    private LocalDateTime bloqueadoHasta;
}