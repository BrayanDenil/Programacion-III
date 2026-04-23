package com.aeropuerto.repository;


import com.aeropuerto.entity.Bitacora;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BitacoraRepository extends JpaRepository<Bitacora, Long> {

    List<Bitacora> findByIdUsuarioOrderByFechaDesc(Long idUsuario);

    List<Bitacora> findByTablaAfectadaIgnoreCaseOrderByFechaDesc(String tablaAfectada);

    List<Bitacora> findByAccionIgnoreCaseOrderByFechaDesc(String accion);

    List<Bitacora> findByFechaBetweenOrderByFechaDesc(LocalDateTime desde, LocalDateTime hasta);
}