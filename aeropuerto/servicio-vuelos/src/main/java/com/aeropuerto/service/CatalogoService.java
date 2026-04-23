package com.aeropuerto.service;


import com.aeropuerto.dto.CrearClaseTipoRequest;
import com.aeropuerto.dto.CrearTipoUbicacionRequest;
import com.aeropuerto.entity.ClaseTipo;
import com.aeropuerto.entity.TipoUbicacion;
import com.aeropuerto.repository.ClaseTipoRepository;
import com.aeropuerto.repository.TipoUbicacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CatalogoService {

    private final ClaseTipoRepository claseTipoRepository;
    private final TipoUbicacionRepository tipoUbicacionRepository;

    public List<ClaseTipo> listarClases() {
        return claseTipoRepository.findAll();
    }

    public ClaseTipo crearClase(CrearClaseTipoRequest req) {
        ClaseTipo clase = new ClaseTipo();
        clase.setNombre(req.getNombre());
        return claseTipoRepository.save(clase);
    }

    public List<TipoUbicacion> listarTiposUbicacion() {
        return tipoUbicacionRepository.findAll();
    }

    public TipoUbicacion crearTipoUbicacion(CrearTipoUbicacionRequest req) {
        TipoUbicacion tipo = new TipoUbicacion();
        tipo.setNombre(req.getNombre());
        return tipoUbicacionRepository.save(tipo);
    }
}