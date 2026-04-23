package com.aeropuerto.service;


import com.aeropuerto.dto.CrearAeropuertoRequest;
import com.aeropuerto.entity.Aeropuerto;
import com.aeropuerto.repository.AeropuertoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AeropuertoService {

    private final AeropuertoRepository repository;

    public List<Aeropuerto> listar() {
        return repository.findAll();
    }

    public Aeropuerto crear(CrearAeropuertoRequest req) {
        Aeropuerto a = new Aeropuerto();
        a.setNombre(req.getNombre());
        a.setCiudad(req.getCiudad());
        a.setPais(req.getPais());
        return repository.save(a);
    }
}