package com.aeropuerto.service;

import com.aeropuerto.dto.AsientoMapaResponse;
import com.aeropuerto.dto.CambiarEstadoAsientoVueloRequest;
import com.aeropuerto.dto.CrearAsientoRequest;
import com.aeropuerto.entity.*;
import com.aeropuerto.entity.EstadoAsientoVuelo;
import com.aeropuerto.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConfiguracionAsientoService {

    private final AvionRepository avionRepository;
    private final ClaseTipoRepository claseTipoRepository;
    private final TipoUbicacionRepository tipoUbicacionRepository;
    private final AsientoRepository asientoRepository;
    private final AsientoVueloRepository asientoVueloRepository;
    private final VueloRepository vueloRepository;


    public List<Asiento> listarAsientosPorAvion(Long idAvion) {
        return asientoRepository.findByAvion_Id(idAvion);
    }


    public Asiento crearAsiento(Long idAvion, CrearAsientoRequest req) {
        Avion avion = avionRepository.findById(idAvion)
                .orElseThrow(() -> new RuntimeException("Avión no encontrado"));

        ClaseTipo claseTipo = claseTipoRepository.findById(req.getIdClaseTipo())
                .orElseThrow(() -> new RuntimeException("Clase no encontrada"));

        TipoUbicacion tipoUbicacion = tipoUbicacionRepository.findById(req.getIdTipoUbicacion())
                .orElseThrow(() -> new RuntimeException("Tipo de ubicación no encontrado"));

        Asiento asiento = new Asiento();
        asiento.setAvion(avion);
        asiento.setFila(req.getFila());
        asiento.setColumna(req.getColumna());
        asiento.setCodigo(req.getFila() + req.getColumna());
        asiento.setClaseTipo(claseTipo);
        asiento.setTipoUbicacion(tipoUbicacion);

        return asientoRepository.save(asiento);
    }


    public List<AsientoMapaResponse> listarMapaAsientos(Long idVuelo) {
        return asientoVueloRepository.findByVuelo_Id(idVuelo)
                .stream()
                .map(av -> {
                    Asiento a = av.getAsiento();

                    return AsientoMapaResponse.builder()
                            .idAsiento(a.getId())
                            .fila(a.getFila())
                            .columna(a.getColumna())
                            .codigo(a.getCodigo())
                            .estado(av.getEstado()) // enum correcto
                            .idClaseTipo(a.getClaseTipo() != null ? a.getClaseTipo().getId() : null)
                            .clase(a.getClaseTipo() != null ? a.getClaseTipo().getNombre() : null)
                            .idTipoUbicacion(a.getTipoUbicacion() != null ? a.getTipoUbicacion().getId() : null)
                            .tipoUbicacion(a.getTipoUbicacion() != null ? a.getTipoUbicacion().getNombre() : null)
                            .build();
                })
                .toList();
    }


    public void generarMapaAsientos(Long idVuelo) {
        Vuelo vuelo = vueloRepository.findById(idVuelo)
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));

        if (asientoVueloRepository.existsByVuelo_Id(idVuelo)) {
            throw new RuntimeException("El mapa de asientos ya fue generado para este vuelo");
        }

        List<Asiento> asientos = asientoRepository.findByAvion_Id(vuelo.getAvion().getId());

        for (Asiento asiento : asientos) {
            AsientoVuelo entidad = new AsientoVuelo();

            AsientoVueloId id = new AsientoVueloId();
            id.setIdAsiento(asiento.getId());
            id.setIdVuelo(vuelo.getId());

            entidad.setId(id);
            entidad.setAsiento(asiento);
            entidad.setVuelo(vuelo);


            entidad.setEstado(EstadoAsientoVuelo.libre);

            entidad.setFechaSalida(vuelo.getFechaSalida());

            asientoVueloRepository.save(entidad);
        }
    }


    public AsientoVuelo cambiarEstadoAsientoVuelo(Long idVuelo, Long idAsiento, CambiarEstadoAsientoVueloRequest req) {

        AsientoVueloId id = new AsientoVueloId();
        id.setIdAsiento(idAsiento);
        id.setIdVuelo(idVuelo);

        AsientoVuelo entidad = asientoVueloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asiento del vuelo no encontrado"));

        entidad.setEstado(req.getEstado());

        return asientoVueloRepository.save(entidad);
    }


    @Transactional
    public AsientoVuelo asignarAsientoAutomatico(Long idVuelo, Long idClase, Long idUbicacion) {

        List<AsientoVuelo> disponibles = asientoVueloRepository.buscarDisponibles(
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

        return asientoVueloRepository.save(asiento);
    }
}