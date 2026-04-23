package com.aeropuerto.controller;


import com.aeropuerto.dto.CrearAeropuertoRequest;
import com.aeropuerto.entity.Aeropuerto;
import com.aeropuerto.service.AeropuertoService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aeropuertos")
public class AeropuertoController {

    private final AeropuertoService service;

    public AeropuertoController(AeropuertoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aeropuerto> listar() {
        return service.listar();
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping
    public Aeropuerto crear(@Valid @RequestBody CrearAeropuertoRequest req) {
        return service.crear(req);
    }
}