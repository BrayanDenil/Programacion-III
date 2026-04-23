package com.aeropuerto.repository;




import com.aeropuerto.entity.Avion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvionRepository extends JpaRepository<Avion, Long> {
    List<Avion> findByAerolinea_Id(Long idAerolinea);
}