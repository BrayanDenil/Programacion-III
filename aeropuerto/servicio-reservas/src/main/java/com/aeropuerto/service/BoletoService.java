package com.aeropuerto.service;

import com.aeropuerto.dto.AgregarAsistenciaRequest;
import com.aeropuerto.dto.AsientoVueloDetalleResponse;
import com.aeropuerto.dto.AsignarAsientoRequest;
import com.aeropuerto.dto.CrearBoletoRequest;
import com.aeropuerto.entity.Boleto;
import com.aeropuerto.entity.BoletoAsiento;
import com.aeropuerto.entity.BoletoAsistenciaEspecial;
import com.aeropuerto.entity.BoletoAsistenciaEspecialId;
import com.aeropuerto.repository.BoletoAsientoRepository;
import com.aeropuerto.repository.BoletoAsistenciaEspecialRepository;
import com.aeropuerto.repository.BoletoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BoletoService {

    private final BoletoRepository boletoRepository;
    private final BoletoAsientoRepository boletoAsientoRepository;
    private final BoletoAsistenciaEspecialRepository asistenciaRepository;
    private final VuelosClientService vuelosClientService;

    public List<Boleto> listarPorUsuario(Long idUsuario) {
        return boletoRepository.findByIdUsuario(idUsuario);
    }

    public List<Boleto> listarPorVuelo(Long idVuelo) {
        return boletoRepository.findByIdVuelo(idVuelo);
    }

    public Boleto obtener(Long idBoleto) {
        return boletoRepository.findById(idBoleto)
                .orElseThrow(() -> new RuntimeException("Boleto no encontrado"));
    }

    public Boleto crear(Long idUsuario, CrearBoletoRequest req) {
        Boleto boleto = new Boleto();
        boleto.setIdUsuario(idUsuario);
        boleto.setIdVuelo(req.getIdVuelo());
        boleto.setEstado("pendiente");
        boleto.setTipoPasajero(req.getTipoPasajero());
        boleto.setTieneAsiento(false);
        boleto.setPrecioTotal(req.getPrecioTotal());
        boleto.setIdClaseTipo(req.getIdClaseTipo());
        boleto.setFechaCreacion(LocalDateTime.now());
        boleto.setRequiereSillaRuedas(req.getRequiereSillaRuedas() != null ? req.getRequiereSillaRuedas() : false);
        boleto.setRequiereAsistenciaEspecial(req.getRequiereAsistenciaEspecial() != null ? req.getRequiereAsistenciaEspecial() : false);
        boleto.setObservacionesAsistencia(req.getObservacionesAsistencia());

        return boletoRepository.save(boleto);
    }

    public BoletoAsiento asignarAsiento(Long idBoleto, AsignarAsientoRequest req, String token) {
        Boleto boleto = obtener(idBoleto);

        vuelosClientService.cambiarEstadoAsiento(req.getIdVuelo(), req.getIdAsiento(), "reservado", token);

        BoletoAsiento asiento = new BoletoAsiento();
        asiento.setIdBoleto(idBoleto);
        asiento.setIdSegmento(req.getIdSegmento());
        asiento.setFila(req.getFila());
        asiento.setColumna(req.getColumna());
        asiento.setIdAsiento(req.getIdAsiento());
        asiento.setIdVuelo(req.getIdVuelo());

        boleto.setTieneAsiento(true);
        boletoRepository.save(boleto);

        return boletoAsientoRepository.save(asiento);
    }

    public BoletoAsiento asignarAsientoAutomatico(Long idBoleto, String token) {
        Boleto boleto = obtener(idBoleto);
        Long idClaseTipo = boleto.getIdClaseTipo();

        List<AsientoVueloDetalleResponse> mapa = vuelosClientService.obtenerMapaAsientos(boleto.getIdVuelo(), token);

        AsientoVueloDetalleResponse asientoLibre = mapa.stream()
                .filter(a -> "libre".equalsIgnoreCase(a.getEstado()))
                .filter(a -> idClaseTipo != null && idClaseTipo.equals(a.getIdClaseTipo()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No hay asientos disponibles para la clase seleccionada"));

        vuelosClientService.cambiarEstadoAsiento(boleto.getIdVuelo(), asientoLibre.getIdAsiento(), "reservado", token);

        BoletoAsiento asiento = new BoletoAsiento();
        asiento.setIdBoleto(idBoleto);
        asiento.setIdSegmento(null);
        asiento.setFila(asientoLibre.getFila());
        asiento.setColumna(asientoLibre.getColumna());
        asiento.setIdAsiento(asientoLibre.getIdAsiento());
        asiento.setIdVuelo(boleto.getIdVuelo());

        boleto.setTieneAsiento(true);
        boletoRepository.save(boleto);

        return boletoAsientoRepository.save(asiento);
    }

    public BoletoAsistenciaEspecial agregarAsistencia(Long idBoleto, AgregarAsistenciaRequest req) {
        obtener(idBoleto);

        BoletoAsistenciaEspecial entidad = new BoletoAsistenciaEspecial();
        BoletoAsistenciaEspecialId id = new BoletoAsistenciaEspecialId();
        id.setIdBoleto(idBoleto);
        id.setIdTipoAsistencia(req.getIdTipoAsistencia());

        entidad.setId(id);
        entidad.setObservacion(req.getObservacion());

        return asistenciaRepository.save(entidad);
    }
}
