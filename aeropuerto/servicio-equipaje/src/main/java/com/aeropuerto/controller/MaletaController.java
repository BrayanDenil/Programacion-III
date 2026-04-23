package com.aeropuerto.controller;

import com.aeropuerto.dto.ActualizarMaletaRequest;
import com.aeropuerto.dto.CrearMaletaRequest;
import com.aeropuerto.dto.MaletaResponse;
import com.aeropuerto.security.CurrentUser;
import com.aeropuerto.service.EquipajeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/equipaje")
public class MaletaController {

    private final EquipajeService service;

    public MaletaController(EquipajeService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin','AdministradorAerolinea')")
    @PostMapping
    public MaletaResponse crear(@Valid @RequestBody CrearMaletaRequest req,
                                @AuthenticationPrincipal CurrentUser user,
                                @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        boolean esAdmin = user.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("SuperAdmin") || a.getAuthority().equals("AdministradorAerolinea"));

        return service.crear(req, user.getIdUsuario(), esAdmin, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin','AdministradorAerolinea','ConsultasAerolinea')")
    @GetMapping("/{idMaleta}")
    public MaletaResponse obtener(@PathVariable Long idMaleta) {
        return service.obtener(idMaleta);
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin','AdministradorAerolinea','ConsultasAerolinea')")
    @GetMapping("/boleto/{idBoleto}")
    public List<MaletaResponse> listarPorBoleto(@PathVariable Long idBoleto) {
        return service.listarPorBoleto(idBoleto);
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin','AdministradorAerolinea')")
    @PutMapping("/{idMaleta}")
    public MaletaResponse actualizar(@PathVariable Long idMaleta,
                                     @Valid @RequestBody ActualizarMaletaRequest req,
                                     @AuthenticationPrincipal CurrentUser user,
                                     @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        boolean esAdmin = user.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("SuperAdmin") || a.getAuthority().equals("AdministradorAerolinea"));

        return service.actualizar(idMaleta, req, user.getIdUsuario(), esAdmin, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin','AdministradorAerolinea')")
    @DeleteMapping("/{idMaleta}")
    public Map<String, String> eliminar(@PathVariable Long idMaleta,
                                        @AuthenticationPrincipal CurrentUser user,
                                        @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        boolean esAdmin = user.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("SuperAdmin") || a.getAuthority().equals("AdministradorAerolinea"));

        service.eliminar(idMaleta, user.getIdUsuario(), esAdmin, authHeader.substring(7));
        return Map.of("message", "Maleta eliminada correctamente");
    }
}