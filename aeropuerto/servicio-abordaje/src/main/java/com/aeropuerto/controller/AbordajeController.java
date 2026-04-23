package com.aeropuerto.controller;


import com.aeropuerto.dto.AbordajeResponse;
import com.aeropuerto.dto.CerrarAbordajeVueloRequest;
import com.aeropuerto.dto.RegistrarAbordajeRequest;
import com.aeropuerto.security.CurrentUser;
import com.aeropuerto.service.AbordajeService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/abordajes")
public class AbordajeController {

    private final AbordajeService service;

    public AbordajeController(AbordajeService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAbordaje')")
    @PostMapping
    public AbordajeResponse registrar(@AuthenticationPrincipal CurrentUser user,
                                      @Valid @RequestBody RegistrarAbordajeRequest req) {
        return service.registrar(user.getIdUsuario(), req);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAbordaje')")
    @GetMapping("/boleto/{idBoleto}")
    public AbordajeResponse obtenerPorBoleto(@PathVariable Long idBoleto) {
        return service.obtenerPorBoleto(idBoleto);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAbordaje','ConsultasAerolinea')")
    @GetMapping("/vuelo/{idVuelo}")
    public List<AbordajeResponse> listarPorVuelo(@PathVariable Long idVuelo) {
        return service.listarPorVuelo(idVuelo);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','AdministradorAbordaje')")
    @PostMapping("/cerrar-vuelo")
    public Map<String, Object> cerrarAbordajeVuelo(@Valid @RequestBody CerrarAbordajeVueloRequest req) {
        int cancelados = service.cerrarAbordajeVuelo(req);
        return Map.of(
                "message", "Cierre de abordaje completado",
                "boletosCancelados", cancelados
        );
    }
}