package com.aeropuerto.service;


import com.aeropuerto.dto.CrearAvionRequest;
import com.aeropuerto.entity.Aerolinea;
import com.aeropuerto.entity.Avion;
import com.aeropuerto.repository.AerolineaRepository;
import com.aeropuerto.repository.AvionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvionService {

    private final AvionRepository avionRepository;
    private final AerolineaRepository aerolineaRepository;

    public List<Avion> listar() {
        return avionRepository.findAll();
    }

    public Avion crear(CrearAvionRequest req) {
        Aerolinea aerolinea = aerolineaRepository.findById(req.getIdAerolinea())
                .orElseThrow(() -> new RuntimeException("Aerolínea no encontrada"));

        Avion avion = new Avion();
        avion.setModelo(req.getModelo());
        avion.setCapacidadTotal(req.getCapacidadTotal());
        avion.setTotalFilas(req.getTotalFilas());
        avion.setTotalColumnas(req.getTotalColumnas());
        avion.setEstado(true);
        avion.setAerolinea(aerolinea);

        return avionRepository.save(avion);
    }
}