package com.aeropuerto.controller;



import com.aeropuerto.dto.CrearAvionRequest;
import com.aeropuerto.entity.Avion;
import com.aeropuerto.service.AvionService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aviones")
public class AvionController {

    private final AvionService service;

    public AvionController(AvionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Avion> listar() {
        return service.listar();
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping
    public Avion crear(@Valid @RequestBody CrearAvionRequest req) {
        return service.crear(req);
    }
}