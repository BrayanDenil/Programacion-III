package com.aeropuerto.controller;


import com.aeropuerto.dto.CrearAerolineaRequest;
import com.aeropuerto.dto.CrearAutorizacionAeropuertoRequest;
import com.aeropuerto.entity.Aerolinea;
import com.aeropuerto.entity.AerolineaAeropuertoAutorizado;
import com.aeropuerto.service.AerolineaService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aerolineas")
@CrossOrigin(origins = "http://localhost:4200")
public class AerolineaController {

    private final AerolineaService service;

    public AerolineaController(AerolineaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aerolinea> listar() {
        return service.listar();
    }

    @PreAuthorize("hasAnyAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping
    public Aerolinea crear(@Valid @RequestBody CrearAerolineaRequest req) {
        return service.crear(req);
    }

    @PreAuthorize("hasAnyAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping("/autorizar-aeropuerto")
    public AerolineaAeropuertoAutorizado autorizarAeropuerto(@Valid @RequestBody CrearAutorizacionAeropuertoRequest req) {
        return service.autorizarAeropuerto(req);
    }
}