package com.aeropuerto.repository;



import com.aeropuerto.entity.Maleta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaletaRepository extends JpaRepository<Maleta, Long> {
    List<Maleta> findByIdBoleto(Long idBoleto);
}