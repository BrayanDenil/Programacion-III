package com.aeropuerto.repository;

import com.aeropuerto.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PagoRepository extends JpaRepository<Pago, Long> {

    List<Pago> findByIdBoleto(Long idBoleto);

    Optional<Pago> findFirstByIdBoletoOrderByFechaDesc(Long idBoleto);
}
