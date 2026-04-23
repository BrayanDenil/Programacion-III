package com.aeropuerto.controller;

import com.aeropuerto.dto.CrearPagoRequest;
import com.aeropuerto.dto.PagoResponse;
import com.aeropuerto.service.PagoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService service;

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @PostMapping
    public PagoResponse crear(@RequestBody @Valid CrearPagoRequest req,
                              @RequestHeader("Authorization") String token) {
        return service.crear(req, token.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAerolinea')")
    @PutMapping("/{id}/confirmar")
    public PagoResponse confirmar(@PathVariable Long id) {
        return service.confirmar(id);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAerolinea')")
    @PutMapping("/{id}/rechazar")
    public PagoResponse rechazar(@PathVariable Long id) {
        return service.rechazar(id);
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin','AdministradorAerolinea','ConsultasAerolinea')")
    @GetMapping("/boleto/{idBoleto}")
    public List<PagoResponse> listar(@PathVariable Long idBoleto) {
        return service.listarPorBoleto(idBoleto);
    }
}
