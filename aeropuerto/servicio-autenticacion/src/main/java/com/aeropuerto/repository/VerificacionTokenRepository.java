package com.aeropuerto.repository;

import com.aeropuerto.entity.VerificacionToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VerificacionTokenRepository extends JpaRepository<VerificacionToken,Long> {

    Optional<VerificacionToken> findByToken(String token);
}
