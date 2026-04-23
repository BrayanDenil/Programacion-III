package com.aeropuerto.repository;

import com.aeropuerto.entity.Boleto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoletoRepository extends JpaRepository<Boleto, Long> {
    List<Boleto> findByIdUsuario(Long idUsuario);
    List<Boleto> findByIdVuelo(Long idVuelo);
}
