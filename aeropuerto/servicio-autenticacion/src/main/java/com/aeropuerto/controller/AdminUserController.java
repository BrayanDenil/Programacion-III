package com.aeropuerto.controller;

import com.aeropuerto.dto.AsignarRolRequest;
import com.aeropuerto.dto.CambiarEstadoUsuarioRequest;
import com.aeropuerto.dto.MeResponse;
import com.aeropuerto.dto.UsuarioAdminResponse;
import com.aeropuerto.service.AdminUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AdminUserController {

    private final AdminUserService adminUserService;

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @GetMapping
    public List<UsuarioAdminResponse> listarUsuarios() {
        return adminUserService.listarUsuarios();
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @PostMapping("/{idUsuario}/roles")
    public Map<String, String> asignarRol(@PathVariable Long idUsuario,
                                          @Valid @RequestBody AsignarRolRequest request) {
        adminUserService.asignarRol(idUsuario, request.getRol());
        return Map.of("message", "Rol asignado correctamente");
    }

    @PreAuthorize("hasAuthority('SuperAdmin')")
    @PutMapping("/{idUsuario}/estado")
    public Map<String, String> cambiarEstado(@PathVariable Long idUsuario,
                                             @Valid @RequestBody CambiarEstadoUsuarioRequest request) {
        adminUserService.cambiarEstado(idUsuario, request.getEstado());
        return Map.of("message", "Estado actualizado correctamente");
    }
}