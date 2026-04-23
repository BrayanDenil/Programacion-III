package com.aeropuerto.controller;


import com.aeropuerto.dto.ConfirmarReservaRequest;
import com.aeropuerto.dto.CrearReservaRequest;
import com.aeropuerto.entity.Boleto;
import com.aeropuerto.entity.Reserva;
import com.aeropuerto.security.CurrentUser;
import com.aeropuerto.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @GetMapping
    public List<Reserva> listarMisReservas(@AuthenticationPrincipal CurrentUser user) {
        return service.listarPorUsuario(user.getIdUsuario());
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @GetMapping("/{idReserva}")
    public Reserva obtener(@PathVariable Long idReserva) {
        return service.obtener(idReserva);
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @PostMapping
    public Reserva crear(@AuthenticationPrincipal CurrentUser user,
                         @Valid @RequestBody CrearReservaRequest req,
                         @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return service.crear(user.getIdUsuario(), req, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @PostMapping("/{idReserva}/confirmar")
    public Boleto confirmar(@PathVariable Long idReserva,
                            @AuthenticationPrincipal CurrentUser user,
                            @Valid @RequestBody ConfirmarReservaRequest req,
                            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return service.confirmar(idReserva, user.getIdUsuario(), req, authHeader.substring(7));
    }
}