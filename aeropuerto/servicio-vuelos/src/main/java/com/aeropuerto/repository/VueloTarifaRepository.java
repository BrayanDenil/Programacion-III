package com.aeropuerto.repository;

import com.aeropuerto.entity.VueloTarifa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VueloTarifaRepository extends JpaRepository<VueloTarifa, Long> {
    List<VueloTarifa> findByVuelo_Id(Long idVuelo);
}