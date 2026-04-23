package com.aeropuerto.repository;




import com.aeropuerto.entity.AsientoVuelo;
import com.aeropuerto.entity.AsientoVueloId;
import com.aeropuerto.entity.EstadoAsientoVuelo;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface AsientoVueloRepository extends JpaRepository<AsientoVuelo, AsientoVueloId> {


    List<AsientoVuelo> findByVuelo_Id(Long idVuelo);
    boolean existsByVuelo_Id(Long idVuelo);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT av FROM AsientoVuelo av
        WHERE av.id.idVuelo = :idVuelo
        AND av.estado = :estado
        AND av.asiento.claseTipo.id = :idClase
        AND av.asiento.tipoUbicacion.id = :idUbicacion
    """)
    List<AsientoVuelo> buscarDisponibles(
            @Param("idVuelo") Long idVuelo,
            @Param("estado") EstadoAsientoVuelo estado,
            @Param("idClase") Long idClase,
            @Param("idUbicacion") Long idUbicacion
    );
}