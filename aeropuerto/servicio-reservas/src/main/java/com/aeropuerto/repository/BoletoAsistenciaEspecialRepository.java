package com.aeropuerto.repository;



import com.aeropuerto.entity.BoletoAsistenciaEspecial;
import com.aeropuerto.entity.BoletoAsistenciaEspecialId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoletoAsistenciaEspecialRepository extends JpaRepository<BoletoAsistenciaEspecial, BoletoAsistenciaEspecialId> {
    List<BoletoAsistenciaEspecial> findByIdIdBoleto(Long idBoleto);
}