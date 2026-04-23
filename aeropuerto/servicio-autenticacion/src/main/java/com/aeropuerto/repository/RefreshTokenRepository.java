package com.aeropuerto.repository;


import com.aeropuerto.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByTokenHashAndRevocadoFalse(String tokenHash);
    List<RefreshToken> findByUsuario_IdAndRevocadoFalse(Long idUsuario);
}