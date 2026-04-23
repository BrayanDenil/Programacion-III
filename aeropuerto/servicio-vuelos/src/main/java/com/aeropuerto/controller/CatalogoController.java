package com.aeropuerto.controller;


import com.aeropuerto.dto.CrearClaseTipoRequest;
import com.aeropuerto.dto.CrearTipoUbicacionRequest;
import com.aeropuerto.entity.ClaseTipo;
import com.aeropuerto.entity.TipoUbicacion;
import com.aeropuerto.service.CatalogoService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CatalogoController {

    private final CatalogoService service;

    public CatalogoController(CatalogoService service) {
        this.service = service;
    }

    @GetMapping("/api/clases")
    public List<ClaseTipo> listarClases() {
        return service.listarClases();
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping("/api/clases")
    public ClaseTipo crearClase(@Valid @RequestBody CrearClaseTipoRequest req) {
        return service.crearClase(req);
    }

    @GetMapping("/api/tipos-ubicacion")
    public List<TipoUbicacion> listarTiposUbicacion() {
        return service.listarTiposUbicacion();
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping("/api/tipos-ubicacion")
    public TipoUbicacion crearTipoUbicacion(@Valid @RequestBody CrearTipoUbicacionRequest req) {
        return service.crearTipoUbicacion(req);
    }
}