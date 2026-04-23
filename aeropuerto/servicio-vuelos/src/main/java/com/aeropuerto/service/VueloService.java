package com.aeropuerto.service;


import com.aeropuerto.dto.CancelarVueloRequest;
import com.aeropuerto.dto.CrearVueloRequest;
import com.aeropuerto.dto.CrearVueloSegmentadoRequest;
import com.aeropuerto.dto.CrearVueloTarifaRequest;
import com.aeropuerto.entity.*;
import com.aeropuerto.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VueloService {

    private final VueloRepository vueloRepository;
    private final AvionRepository avionRepository;
    private final AerolineaRepository aerolineaRepository;
    private final AeropuertoRepository aeropuertoRepository;
    private final EquipoTripulacionRepository equipoTripulacionRepository;
    private final AerolineaAeropuertoAutorizadoRepository autorizadoRepository;
    private final VueloSegmentadoRepository vueloSegmentadoRepository;
    private final VueloTarifaRepository vueloTarifaRepository;
    private final ClaseTipoRepository claseTipoRepository;
    private final ConfiguracionAsientoService configuracionAsientoService;

    public List<Vuelo> listar() {
        return vueloRepository.findAll();
    }

    public Vuelo obtener(Long id) {
        return vueloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));
    }

    public Vuelo crear(CrearVueloRequest req) {
        Avion avion = avionRepository.findById(req.getIdAvion())
                .orElseThrow(() -> new RuntimeException("Avión no encontrado"));

        Aerolinea aerolinea = aerolineaRepository.findById(req.getIdAerolinea())
                .orElseThrow(() -> new RuntimeException("Aerolínea no encontrada"));

        Aeropuerto origen = aeropuertoRepository.findById(req.getIdAeropuertoOrigen())
                .orElseThrow(() -> new RuntimeException("Aeropuerto origen no encontrado"));

        Aeropuerto destino = aeropuertoRepository.findById(req.getIdAeropuertoDestino())
                .orElseThrow(() -> new RuntimeException("Aeropuerto destino no encontrado"));

        if (!avion.getAerolinea().getId().equals(aerolinea.getId())) {
            throw new RuntimeException("El avión no pertenece a la aerolínea indicada");
        }

        boolean origenAutorizado = autorizadoRepository.existsByAerolinea_IdAndAeropuerto_Id(aerolinea.getId(), origen.getId());
        boolean destinoAutorizado = autorizadoRepository.existsByAerolinea_IdAndAeropuerto_Id(aerolinea.getId(), destino.getId());

        if (!origenAutorizado || !destinoAutorizado) {
            throw new RuntimeException("La aerolínea no está autorizada para operar en origen o destino");
        }

        EquipoTripulacion equipo = null;
        if (req.getIdEquipoTripulacion() != null) {
            equipo = equipoTripulacionRepository.findById(req.getIdEquipoTripulacion())
                    .orElseThrow(() -> new RuntimeException("Equipo de tripulación no encontrado"));
        }

        Vuelo vuelo = new Vuelo();
        vuelo.setNumeroVuelo(req.getNumeroVuelo());
        vuelo.setFechaSalida(req.getFechaSalida());
        vuelo.setFechaLlegada(req.getFechaLlegada());
        vuelo.setEstado("programado");
        vuelo.setAvion(avion);
        vuelo.setAerolinea(aerolinea);
        vuelo.setAeropuertoOrigen(origen);
        vuelo.setAeropuertoDestino(destino);
        vuelo.setEquipoTripulacion(equipo);
        vuelo.setEquipaje(req.getEquipaje() != null ? req.getEquipaje() : true);

        Vuelo guardado = vueloRepository.save(vuelo);

        configuracionAsientoService.generarMapaAsientos(guardado.getId());

        return guardado;
    }

    public Vuelo cancelar(Long id, CancelarVueloRequest req) {
        Vuelo vuelo = obtener(id);
        vuelo.setEstado("cancelado");
        vuelo.setMotivoCancelacion(req.getMotivo());
        vuelo.setFechaCancelacion(LocalDateTime.now());
        return vueloRepository.save(vuelo);
    }

    public List<VueloSegmentado> listarSegmentos(Long idVuelo) {
        return vueloSegmentadoRepository.findByVuelo_IdOrderByNumeroSegmentoAsc(idVuelo);
    }

    public VueloSegmentado crearSegmento(Long idVuelo, CrearVueloSegmentadoRequest req) {
        Vuelo vuelo = obtener(idVuelo);

        Aeropuerto origen = aeropuertoRepository.findById(req.getIdAeropuertoOrigen())
                .orElseThrow(() -> new RuntimeException("Aeropuerto origen no encontrado"));

        Aeropuerto destino = aeropuertoRepository.findById(req.getIdAeropuertoDestino())
                .orElseThrow(() -> new RuntimeException("Aeropuerto destino no encontrado"));

        VueloSegmentado segmento = new VueloSegmentado();
        segmento.setVuelo(vuelo);
        segmento.setNumeroSegmento(req.getNumeroSegmento());
        segmento.setAeropuertoOrigen(origen);
        segmento.setAeropuertoDestino(destino);
        segmento.setFechaSalida(req.getFechaSalida());
        segmento.setFechaLlegada(req.getFechaLlegada());
        segmento.setDuracion(req.getDuracion());

        return vueloSegmentadoRepository.save(segmento);
    }

    public List<VueloTarifa> listarTarifas(Long idVuelo) {
        return vueloTarifaRepository.findByVuelo_Id(idVuelo);
    }

    public VueloTarifa crearTarifa(Long idVuelo, CrearVueloTarifaRequest req) {
        Vuelo vuelo = obtener(idVuelo);

        ClaseTipo clase = claseTipoRepository.findById(req.getIdClaseTipo())
                .orElseThrow(() -> new RuntimeException("Clase no encontrada"));

        VueloTarifa tarifa = new VueloTarifa();
        tarifa.setVuelo(vuelo);
        tarifa.setClaseTipo(clase);
        tarifa.setPrecio(req.getPrecio());

        return vueloTarifaRepository.save(tarifa);
    }
}