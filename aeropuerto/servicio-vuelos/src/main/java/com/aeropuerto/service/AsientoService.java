package com.aeropuerto.service;


import com.aeropuerto.entity.AsientoVuelo;
import com.aeropuerto.entity.EstadoAsientoVuelo;
import com.aeropuerto.repository.AsientoVueloRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AsientoService {

    private final AsientoVueloRepository repository;

    public AsientoService(AsientoVueloRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AsientoVuelo asignarAsiento(Long idVuelo, Long idClase, Long idUbicacion) {

        List<AsientoVuelo> disponibles = repository.buscarDisponibles(
                idVuelo,
                EstadoAsientoVuelo.libre,
                idClase,
                idUbicacion
        );

        if (disponibles.isEmpty()) {
            throw new RuntimeException("No hay asientos disponibles");
        }

        AsientoVuelo asiento = disponibles.get(0);

        asiento.setEstado(EstadoAsientoVuelo.vendido);

        return repository.save(asiento);
    }
}