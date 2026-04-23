package com.aeropuerto.service;


import com.aeropuerto.dto.*;
import com.aeropuerto.entity.*;
import com.aeropuerto.exception.*;
import com.aeropuerto.repository.*;
import com.aeropuerto.security.CurrentUser;
import com.aeropuerto.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.HexFormat;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioRolRepository usuarioRolRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final VerificacionTokenRepository verificacionTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final BitacoraRepository bitacoraRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final EmailService emailService;

    @Value("${app.refresh.days}")
    private long refreshDays;

    @Value("${app.security.max-failed-attempts}")
    private int maxFailedAttempts;

    @Value("${app.security.lock-minutes}")
    private int lockMinutes;

    public void register(RegisterRequest request, HttpServletRequest httpRequest) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("El correo ya está registrado");
        }

        if (usuarioRepository.existsByPasaporte(request.getPasaporte())) {
            throw new BadRequestException("El pasaporte ya está registrado");
        }

        validatePassword(request.getPassword());

        Usuario usuario = new Usuario();
        usuario.setPasaporte(request.getPasaporte());
        usuario.setNombreCompleto(request.getNombreCompleto());
        usuario.setFechaNacimiento(request.getFechaNacimiento());
        usuario.setNacionalidad(request.getNacionalidad());
        usuario.setEmail(request.getEmail());
        usuario.setCodigoArea(request.getCodigoArea());
        usuario.setTelefono(request.getTelefono());
        usuario.setTelefonoEmergencia(request.getTelefonoEmergencia());
        usuario.setDireccion(request.getDireccion());
        usuario.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        usuario.setEstado(false);
        usuario.setFechaCreacion(LocalDateTime.now());
        usuario.setIntentosFallidos(0);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Rol rolCliente = rolRepository.findByNombre("Cliente")
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        UsuarioRol ur = new UsuarioRol();
        UsuariosRolId id = new UsuariosRolId();
        id.setIdUsuario(usuarioGuardado.getId());
        id.setIdRol(rolCliente.getId());

        ur.setId(id);
        ur.setUsuario(usuarioGuardado);
        ur.setRol(rolCliente);
        usuarioRolRepository.save(ur);

        crearYEnviarTokenVerificacion(usuarioGuardado);
        saveBitacora(usuarioGuardado, "usuarios.usuario", "REGISTER",
                "Registro exitoso de usuario: " + usuarioGuardado.getEmail(), httpRequest);
    }

    public void verificarCuenta(String token) {
        VerificacionToken vt = verificacionTokenRepository.findByToken(token)
                .orElseThrow(() -> new BadRequestException("Token inválido"));

        if (Boolean.TRUE.equals(vt.getUsado()) || vt.getFechaExpiracion().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Token inválido o expirado");
        }

        Usuario usuario = usuarioRepository.findById(vt.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setEstado(true);
        usuarioRepository.save(usuario);

        vt.setUsado(true);
        verificacionTokenRepository.save(vt);
    }

    public void reenviarTokenVerificacion(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Usuario no encontrado"));

        if (Boolean.TRUE.equals(usuario.getEstado())) {
            throw new BadRequestException("La cuenta ya está verificada");
        }

        crearYEnviarTokenVerificacion(usuario);
    }

    public AuthResponse login(LoginRequest request, HttpServletRequest httpRequest) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Credenciales inválidas"));

        if (!Boolean.TRUE.equals(usuario.getEstado())) {
            throw new ForbiddenException("Debes verificar tu cuenta");
        }

        if (usuario.getBloqueadoHasta() != null && usuario.getBloqueadoHasta().isAfter(LocalDateTime.now())) {
            throw new ForbiddenException("Usuario bloqueado temporalmente");
        }

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPasswordHash())) {
            int intentos = usuario.getIntentosFallidos() == null ? 0 : usuario.getIntentosFallidos();
            intentos++;
            usuario.setIntentosFallidos(intentos);

            if (intentos >= maxFailedAttempts) {
                usuario.setBloqueadoHasta(LocalDateTime.now().plusMinutes(lockMinutes));
            }

            usuarioRepository.save(usuario);
            saveBitacora(usuario, "usuarios.usuario", "LOGIN_FAIL",
                    "Intento fallido de inicio de sesión para: " + usuario.getEmail(), httpRequest);
            throw new UnauthorizedException("Credenciales inválidas");
        }

        List<String> roles = usuarioRolRepository.findRolesByUsuarioId(usuario.getId());
        if (request.getRol() != null && !request.getRol().isBlank() && !roles.contains(request.getRol())) {
            throw new ForbiddenException("El usuario no tiene asignado el rol seleccionado");
        }

        usuario.setIntentosFallidos(0);
        usuario.setBloqueadoHasta(null);
        usuario.setUltimoLogin(LocalDateTime.now());
        usuarioRepository.save(usuario);

        List<String> tokenRoles = (request.getRol() != null && !request.getRol().isBlank())
                ? List.of(request.getRol())
                : roles;

        String accessToken = jwtService.generateToken(usuario.getId(), usuario.getEmail(), tokenRoles);
        String rawRefreshToken = UUID.randomUUID() + "." + UUID.randomUUID();

        RefreshToken rt = new RefreshToken();
        rt.setUsuario(usuario);
        rt.setTokenHash(hash(rawRefreshToken));
        rt.setExpiracion(LocalDateTime.now().plusDays(refreshDays));
        rt.setRevocado(false);
        rt.setFechaCreacion(LocalDateTime.now());
        rt.setIpCreacion(getClientIp(httpRequest));
        rt.setUserAgent(httpRequest.getHeader("User-Agent"));
        refreshTokenRepository.save(rt);

        saveBitacora(usuario, "security.refresh_token", "LOGIN_OK",
                "Inicio de sesión exitoso" + (request.getRol() != null ? " con rol: " + request.getRol() : ""), httpRequest);

        return new AuthResponse(
                accessToken,
                rawRefreshToken,
                "Bearer",
                900L,
                usuario.getNombreCompleto(),
                tokenRoles
        );
    }

    public AuthResponse refresh(String rawRefreshToken, HttpServletRequest httpRequest) {
        RefreshToken token = refreshTokenRepository
                .findByTokenHashAndRevocadoFalse(hash(rawRefreshToken))
                .orElseThrow(() -> new UnauthorizedException("Token inválido"));

        if (token.getExpiracion().isBefore(LocalDateTime.now())) {
            throw new UnauthorizedException("Refresh token expirado");
        }

        Usuario usuario = token.getUsuario();
        if (!Boolean.TRUE.equals(usuario.getEstado())) {
            throw new ForbiddenException("Usuario inactivo");
        }

        List<String> roles = usuarioRolRepository.findRolesByUsuarioId(usuario.getId());
        String newAccessToken = jwtService.generateToken(usuario.getId(), usuario.getEmail(), roles);

        saveBitacora(usuario, "security.refresh_token", "TOKEN_REFRESH",
                "Renovación exitosa de access token", httpRequest);

        return new AuthResponse(
                newAccessToken,
                rawRefreshToken,
                "Bearer",
                300L,
                usuario.getNombreCompleto(),
                roles
        );
    }

    public AuthResponse refresh(String rawRefreshToken) {
        return refresh(rawRefreshToken, null);
    }

    public void logout(String rawRefreshToken, HttpServletRequest httpRequest) {
        RefreshToken token = refreshTokenRepository
                .findByTokenHashAndRevocadoFalse(hash(rawRefreshToken))
                .orElseThrow(() -> new UnauthorizedException("Token inválido"));

        token.setRevocado(true);
        token.setFechaRevocacion(LocalDateTime.now());
        refreshTokenRepository.save(token);

        saveBitacora(token.getUsuario(), "security.refresh_token", "LOGOUT",
                "Cierre de sesión exitoso", httpRequest);
    }

    public void logoutAll(CurrentUser currentUser, HttpServletRequest httpRequest) {
        List<RefreshToken> tokens = refreshTokenRepository.findByUsuario_IdAndRevocadoFalse(currentUser.getIdUsuario());
        for (RefreshToken token : tokens) {
            token.setRevocado(true);
            token.setFechaRevocacion(LocalDateTime.now());
        }
        refreshTokenRepository.saveAll(tokens);

        Usuario usuario = usuarioRepository.findById(currentUser.getIdUsuario())
                .orElseThrow(() -> new UnauthorizedException("Usuario no encontrado"));

        saveBitacora(usuario, "security.refresh_token", "LOGOUT_ALL",
                "Cierre de todas las sesiones activas", httpRequest);
    }

    public MeResponse me(CurrentUser currentUser) {
        Usuario usuario = usuarioRepository.findById(currentUser.getIdUsuario())
                .orElseThrow(() -> new UnauthorizedException("Usuario no encontrado"));
        List<String> roles = usuarioRolRepository.findRolesByUsuarioId(usuario.getId());
        return new MeResponse(
                usuario.getId(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                roles,
                usuario.getEstado()
        );
    }

    public void solicitarRecuperacion(SolicitarRecuperacionRequest req) {
        Usuario usuario = usuarioRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = UUID.randomUUID().toString();

        PasswordResetToken prt = new PasswordResetToken();
        prt.setId(usuario.getId());
        prt.setToken(token);
        prt.setFechaExpiracion(LocalDateTime.now().plusHours(24));
        prt.setUsado(false);
        passwordResetTokenRepository.save(prt);

        emailService.enviarRecuperacionPassword(usuario.getEmail(), usuario.getNombreCompleto(), token);
    }

    public void resetPassword(ResetPasswordRequest req) {
        PasswordResetToken token = passwordResetTokenRepository.findByToken(req.getToken())
                .orElseThrow(() -> new RuntimeException("Token inválido"));

        if (Boolean.TRUE.equals(token.getUsado()) || token.getFechaExpiracion().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token inválido o expirado");
        }

        validatePassword(req.getNuevaPassword());

        Usuario usuario = usuarioRepository.findById(token.getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setPasswordHash(passwordEncoder.encode(req.getNuevaPassword()));
        usuarioRepository.save(usuario);

        token.setUsado(true);
        passwordResetTokenRepository.save(token);
    }

    private void crearYEnviarTokenVerificacion(Usuario usuario) {
        String token = UUID.randomUUID().toString();

        VerificacionToken vt = new VerificacionToken();
        vt.setIdUsuario(usuario.getId());
        vt.setToken(token);
        vt.setFechaExpiracion(LocalDateTime.now().plusHours(24));
        vt.setUsado(false);
        verificacionTokenRepository.save(vt);

        emailService.enviarTokenVerificacion(usuario.getEmail(), usuario.getNombreCompleto(), token);
    }

    private void validatePassword(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&._#\\-]).{6,}$";
        if (!password.matches(regex)) {
            throw new BadRequestException("La contraseña debe tener al menos una mayúscula, un número y un carácter especial");
        }
    }

    private String hash(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException("No se pudo generar el hash del token");
        }
    }

    private void saveBitacora(Usuario usuario, String tabla, String accion,
                              String descripcion, HttpServletRequest request) {
        if (request == null) {
            return;
        }

        Bitacora b = new Bitacora();
        b.setUsuario(usuario);
        b.setTablaAfectada(tabla);
        b.setAccion(accion);
        b.setDescripcion(descripcion);
        b.setFecha(LocalDateTime.now());
        b.setIpOrigen(getClientIp(request));
        b.setUserAgent(request.getHeader("User-Agent"));
        bitacoraRepository.save(b);
    }

    private String getClientIp(HttpServletRequest request) {
        if (request == null) {
            return null;
        }

        String forwardedFor = request.getHeader("X-Forwarded-For");
        if (forwardedFor != null && !forwardedFor.isBlank()) {
            return forwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
