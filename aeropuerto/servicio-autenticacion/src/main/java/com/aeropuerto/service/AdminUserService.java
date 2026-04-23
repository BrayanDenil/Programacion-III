package com.aeropuerto.service;

import com.aeropuerto.dto.UsuarioAdminResponse;
import com.aeropuerto.entity.Rol;
import com.aeropuerto.entity.Usuario;
import com.aeropuerto.entity.UsuarioRol;
import com.aeropuerto.entity.UsuariosRolId;
import com.aeropuerto.repository.RolRepository;
import com.aeropuerto.repository.UsuarioRepository;
import com.aeropuerto.repository.UsuarioRolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUserService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioRolRepository usuarioRolRepository;

    public List<UsuarioAdminResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public void asignarRol(Long idUsuario, String nombreRol) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Rol rol = rolRepository.findByNombre(nombreRol)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        UsuariosRolId id = new UsuariosRolId();
        id.setIdUsuario(usuario.getId());
        id.setIdRol(rol.getId());

        if (usuarioRolRepository.existsById(id)) {
            throw new RuntimeException("El usuario ya tiene ese rol");
        }

        UsuarioRol usuarioRol = new UsuarioRol();
        usuarioRol.setId(id);
        usuarioRol.setUsuario(usuario);
        usuarioRol.setRol(rol);
        usuario.getEstado();
        usuarioRolRepository.save(usuarioRol);
    }

    public void cambiarEstado(Long idUsuario, Boolean estado) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setEstado(estado);
        usuarioRepository.save(usuario);
    }

    private UsuarioAdminResponse mapToResponse(Usuario usuario) {
        String rol = usuarioRolRepository.findRolesByUsuarioId(usuario.getId())
                .stream()
                .findFirst()
                .orElse(null);

        return UsuarioAdminResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombreCompleto())
                .email(usuario.getEmail())
                .rol(rol)
                .estado(usuario.getEstado())
                .build();
    }
}