package com.aeropuerto.controller;


import com.aeropuerto.dto.CancelarVueloRequest;
import com.aeropuerto.dto.CrearVueloRequest;
import com.aeropuerto.dto.CrearVueloSegmentadoRequest;
import com.aeropuerto.dto.CrearVueloTarifaRequest;
import com.aeropuerto.entity.Vuelo;
import com.aeropuerto.entity.VueloSegmentado;
import com.aeropuerto.entity.VueloTarifa;
import com.aeropuerto.service.VueloService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vuelos")
public class VueloController {

    private final VueloService service;

    public VueloController(VueloService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vuelo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Vuelo obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping
    public Vuelo crear(@Valid @RequestBody CrearVueloRequest req) {
        return service.crear(req);
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PutMapping("/{id}/cancelar")
    public Vuelo cancelar(@PathVariable Long id, @Valid @RequestBody CancelarVueloRequest req) {
        return service.cancelar(id, req);
    }

    @GetMapping("/{id}/segmentos")
    public List<VueloSegmentado> listarSegmentos(@PathVariable Long id) {
        return service.listarSegmentos(id);
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping("/{id}/segmentos")
    public VueloSegmentado crearSegmento(@PathVariable Long id, @Valid @RequestBody CrearVueloSegmentadoRequest req) {
        return service.crearSegmento(id, req);
    }

    @GetMapping("/{id}/tarifas")
    public List<VueloTarifa> listarTarifas(@PathVariable Long id) {
        return service.listarTarifas(id);
    }

    @PreAuthorize("hasAuthority('AdministradorAerolinea', 'SuperAdmin')")
    @PostMapping("/{id}/tarifas")
    public VueloTarifa crearTarifa(@PathVariable Long id, @Valid @RequestBody CrearVueloTarifaRequest req) {
        return service.crearTarifa(id, req);
    }
}