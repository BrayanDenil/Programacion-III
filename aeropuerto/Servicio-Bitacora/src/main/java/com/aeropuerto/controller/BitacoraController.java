package com.aeropuerto.controller;


import com.aeropuerto.dto.BitacoraResponse;
import com.aeropuerto.dto.CrearBitacoraRequest;
import com.aeropuerto.security.CurrentUser;
import com.aeropuerto.service.BitacoraService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bitacora")
public class BitacoraController {

    private final BitacoraService service;

    public BitacoraController(BitacoraService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAerolinea','AdministradorAbordaje')")
    @PostMapping
    public BitacoraResponse crear(@Valid @RequestBody CrearBitacoraRequest req,
                                  @AuthenticationPrincipal CurrentUser user) {
        if (req.getIdUsuario() == null) {
            req.setIdUsuario(user.getIdUsuario());
        }
        return service.crear(req);
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @GetMapping
    public List<BitacoraResponse> listarTodo() {
        return service.listarTodo();
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @GetMapping("/{id}")
    public BitacoraResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @GetMapping("/usuario/{idUsuario}")
    public List<BitacoraResponse> listarPorUsuario(@PathVariable Long idUsuario) {
        return service.listarPorUsuario(idUsuario);
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @GetMapping("/tabla/{tabla}")
    public List<BitacoraResponse> listarPorTabla(@PathVariable String tabla) {
        return service.listarPorTabla(tabla);
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @GetMapping("/accion/{accion}")
    public List<BitacoraResponse> listarPorAccion(@PathVariable String accion) {
        return service.listarPorAccion(accion);
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @GetMapping("/rango")
    public List<BitacoraResponse> listarPorRango(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
        return service.listarPorRango(desde, hasta);
    }
}