package com.aeropuerto.repository;


import com.aeropuerto.entity.Aerolinea;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AerolineaRepository extends JpaRepository<Aerolinea, Long> {
}