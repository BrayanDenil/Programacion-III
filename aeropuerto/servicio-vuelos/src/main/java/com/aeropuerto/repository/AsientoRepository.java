package com.aeropuerto.repository;



import com.aeropuerto.entity.Asiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AsientoRepository extends JpaRepository<Asiento, Long> {
    List<Asiento> findByAvion_Id(Long idAvion);
}