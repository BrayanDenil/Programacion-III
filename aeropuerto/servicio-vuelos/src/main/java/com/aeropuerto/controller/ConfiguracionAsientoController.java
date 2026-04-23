package com.aeropuerto.controller;

import com.aeropuerto.dto.AsientoMapaResponse;
import com.aeropuerto.dto.CambiarEstadoAsientoVueloRequest;
import com.aeropuerto.dto.CrearAsientoRequest;
import com.aeropuerto.entity.Asiento;
import com.aeropuerto.entity.AsientoVuelo;
import com.aeropuerto.service.ConfiguracionAsientoService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ConfiguracionAsientoController {

    private final ConfiguracionAsientoService service;

    public ConfiguracionAsientoController(ConfiguracionAsientoService service) {
        this.service = service;
    }

    @GetMapping("/api/aviones/{idAvion}/asientos")
    public List<Asiento> listarAsientosAvion(@PathVariable Long idAvion) {
        return service.listarAsientosPorAvion(idAvion);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAerolinea')")
    @PostMapping("/api/aviones/{idAvion}/asientos")
    public Asiento crearAsiento(@PathVariable Long idAvion, @Valid @RequestBody CrearAsientoRequest req) {
        return service.crearAsiento(idAvion, req);
    }

    @GetMapping("/api/vuelos/{idVuelo}/mapa-asientos")
    public List<AsientoMapaResponse> listarMapaAsientos(@PathVariable Long idVuelo) {
        return service.listarMapaAsientos(idVuelo);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAerolinea')")
    @PostMapping("/api/vuelos/{idVuelo}/generar-mapa-asientos")
    public void generarMapa(@PathVariable Long idVuelo) {
        service.generarMapaAsientos(idVuelo);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAerolinea')")
    @PutMapping("/api/vuelos/{idVuelo}/asientos/{idAsiento}/estado")
    public AsientoVuelo cambiarEstado(@PathVariable Long idVuelo,
                                      @PathVariable Long idAsiento,
                                      @Valid @RequestBody CambiarEstadoAsientoVueloRequest req) {
        return service.cambiarEstadoAsientoVuelo(idVuelo, idAsiento, req);
    }
}
