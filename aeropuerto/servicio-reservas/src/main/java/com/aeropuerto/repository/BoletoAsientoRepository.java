package com.aeropuerto.repository;
import com.aeropuerto.entity.BoletoAsiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BoletoAsientoRepository extends JpaRepository<BoletoAsiento, Long> {
    Optional<BoletoAsiento> findByIdBoleto(Long idBoleto);
}