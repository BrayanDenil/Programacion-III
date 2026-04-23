package com.aeropuerto.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtRoleUtil {

    @Value("${app.jwt.secret}")
    private String secret;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractEmail(String token) {
        return getClaims(token).get("email", String.class);
    }

    public String extractRol(String token) {
        var roles = getClaims(token).get("roles", java.util.List.class);
        return (roles == null || roles.isEmpty()) ? null : String.valueOf(roles.get(0));
    }

    public String sanitizeHeader(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Token requerido");
        }
        return authorizationHeader.substring(7);
    }

    public void requireRole(String authorizationHeader, String expectedRole) {
        String token = sanitizeHeader(authorizationHeader);
        String rol = extractRol(token);
        if (!expectedRole.equals(rol)) {
            throw new RuntimeException("No tiene permisos para esta operación");
        }
    }
}
