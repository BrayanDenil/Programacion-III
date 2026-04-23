package com.aeropuerto.repository;



import com.aeropuerto.entity.AerolineaAeropuertoAutorizado;
import com.aeropuerto.entity.AerolineaAeropuertoAutorizadoId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AerolineaAeropuertoAutorizadoRepository extends JpaRepository<AerolineaAeropuertoAutorizado, AerolineaAeropuertoAutorizadoId> {
    boolean existsByAerolinea_IdAndAeropuerto_Id(Long idAerolinea, Long idAeropuerto);
}