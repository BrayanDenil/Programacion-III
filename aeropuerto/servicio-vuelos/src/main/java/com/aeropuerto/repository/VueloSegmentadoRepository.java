package com.aeropuerto.repository;


import com.aeropuerto.entity.VueloSegmentado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VueloSegmentadoRepository extends JpaRepository<VueloSegmentado, Long> {
    List<VueloSegmentado> findByVuelo_IdOrderByNumeroSegmentoAsc(Long idVuelo);
}
