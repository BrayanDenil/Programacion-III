package com.aeropuerto.repository;
import com.aeropuerto.entity.Abordaje;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AbordajeRepository extends JpaRepository<Abordaje, Long> {
    Optional<Abordaje> findByIdBoleto(Long idBoleto);
    List<Abordaje> findByIdUsuarioRegistro(Long idUsuarioRegistro);
}