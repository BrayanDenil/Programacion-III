package com.aeropuerto.service;


import com.aeropuerto.dto.CrearAerolineaRequest;
import com.aeropuerto.dto.CrearAutorizacionAeropuertoRequest;
import com.aeropuerto.entity.Aerolinea;
import com.aeropuerto.entity.AerolineaAeropuertoAutorizado;
import com.aeropuerto.entity.AerolineaAeropuertoAutorizadoId;
import com.aeropuerto.entity.Aeropuerto;
import com.aeropuerto.repository.AerolineaAeropuertoAutorizadoRepository;
import com.aeropuerto.repository.AerolineaRepository;
import com.aeropuerto.repository.AeropuertoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AerolineaService {

    private final AerolineaRepository repository;
    private final AeropuertoRepository aeropuertoRepository;
    private final AerolineaAeropuertoAutorizadoRepository autorizadoRepository;

    public List<Aerolinea> listar() {
        return repository.findAll();
    }

    public Aerolinea crear(CrearAerolineaRequest req) {
        Aerolinea a = new Aerolinea();
        a.setNombre(req.getNombre());
        a.setEstado(true);
        return repository.save(a);
    }

    public AerolineaAeropuertoAutorizado autorizarAeropuerto(CrearAutorizacionAeropuertoRequest req) {
        Aerolinea aerolinea = repository.findById(req.getIdAerolinea())
                .orElseThrow(() -> new RuntimeException("Aerolínea no encontrada"));

        Aeropuerto aeropuerto = aeropuertoRepository.findById(req.getIdAeropuerto())
                .orElseThrow(() -> new RuntimeException("Aeropuerto no encontrado"));

        if (autorizadoRepository.existsByAerolinea_IdAndAeropuerto_Id(req.getIdAerolinea(), req.getIdAeropuerto())) {
            throw new RuntimeException("La relación ya existe");
        }

        AerolineaAeropuertoAutorizado entidad = new AerolineaAeropuertoAutorizado();
        AerolineaAeropuertoAutorizadoId id = new AerolineaAeropuertoAutorizadoId();
        id.setIdAerolinea(aerolinea.getId());
        id.setIdAeropuerto(aeropuerto.getId());

        entidad.setId(id);
        entidad.setAerolinea(aerolinea);
        entidad.setAeropuerto(aeropuerto);

        return autorizadoRepository.save(entidad);
    }
}