package com.aeropuerto.controller;

import com.aeropuerto.dto.AgregarAsistenciaRequest;
import com.aeropuerto.dto.AsignarAsientoRequest;
import com.aeropuerto.dto.CrearBoletoRequest;
import com.aeropuerto.entity.Boleto;
import com.aeropuerto.entity.BoletoAsiento;
import com.aeropuerto.entity.BoletoAsistenciaEspecial;
import com.aeropuerto.security.CurrentUser;
import com.aeropuerto.service.BoletoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boletos")
public class BoletoController {

    private final BoletoService service;

    public BoletoController(BoletoService service) {
        this.service = service;
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @GetMapping
    public List<Boleto> listarMisBoletos(@AuthenticationPrincipal CurrentUser user) {
        return service.listarPorUsuario(user.getIdUsuario());
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea','AdministradorAerolinea')")
    @GetMapping("/vuelo/{idVuelo}")
    public List<Boleto> listarPorVuelo(@PathVariable Long idVuelo) {
        return service.listarPorVuelo(idVuelo);
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin','ConsultasAerolinea','AdministradorAerolinea')")
    @GetMapping("/{idBoleto}")
    public Boleto obtener(@PathVariable Long idBoleto) {
        return service.obtener(idBoleto);
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @PostMapping
    public Boleto crear(@AuthenticationPrincipal CurrentUser user,
                        @Valid @RequestBody CrearBoletoRequest req) {
        return service.crear(user.getIdUsuario(), req);
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @PostMapping("/{idBoleto}/asiento")
    public BoletoAsiento asignarAsiento(@PathVariable Long idBoleto,
                                        @Valid @RequestBody AsignarAsientoRequest req,
                                        @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return service.asignarAsiento(idBoleto, req, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @PostMapping("/{idBoleto}/asiento/automatico")
    public BoletoAsiento asignarAsientoAutomatico(@PathVariable Long idBoleto,
                                                  @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return service.asignarAsientoAutomatico(idBoleto, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('Cliente','SuperAdmin')")
    @PostMapping("/{idBoleto}/asistencias")
    public BoletoAsistenciaEspecial agregarAsistencia(@PathVariable Long idBoleto,
                                                      @Valid @RequestBody AgregarAsistenciaRequest req) {
        return service.agregarAsistencia(idBoleto, req);
    }
}
