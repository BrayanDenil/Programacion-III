package com.aeropuerto.gateway;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;

@Component
public class JwtFilter implements GlobalFilter, Ordered {

    @Value("${app.jwt.secret}")
    private String secret;

    private boolean isPublicPath(String path) {
        return path.startsWith("/api/auth/")
                || path.equals("/api/auth")
                || path.startsWith("/api/vuelos/")
                || path.equals("/api/vuelos")
                || path.startsWith("/api/aerolineas/")
                || path.equals("/api/aerolineas")
                || path.startsWith("/api/aeropuertos/")
                || path.equals("/api/aeropuertos")
                || path.startsWith("/api/aviones/")
                || path.equals("/api/aviones")
                || path.startsWith("/api/clases/")
                || path.equals("/api/clases")
                || path.startsWith("/api/tipos-ubicacion/")
                || path.equals("/api/tipos-ubicacion");
    }

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();

        if (isPublicPath(path)) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String token = authHeader.substring(7);
        try {
            Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token);
            return chain.filter(exchange);
        } catch (Exception ex) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
