package com.aeropuerto.service;

import com.aeropuerto.dto.BitacoraResponse;
import com.aeropuerto.dto.CrearBitacoraRequest;
import com.aeropuerto.entity.Bitacora;
import com.aeropuerto.exception.BusinessException;
import com.aeropuerto.repository.BitacoraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BitacoraService {

    private final BitacoraRepository repository;

    public BitacoraResponse crear(CrearBitacoraRequest req) {
        Bitacora bitacora = new Bitacora();
        bitacora.setIdUsuario(req.getIdUsuario());
        bitacora.setTablaAfectada(req.getTablaAfectada());
        bitacora.setAccion(req.getAccion());
        bitacora.setDescripcion(req.getDescripcion());
        bitacora.setFecha(LocalDateTime.now());
        bitacora.setIpOrigen(req.getIpOrigen());
        bitacora.setUserAgent(req.getUserAgent());

        return toResponse(repository.save(bitacora));
    }

    public BitacoraResponse obtener(Long id) {
        return toResponse(buscar(id));
    }

    public List<BitacoraResponse> listarTodo() {
        return repository.findAll()
                .stream()
                .sorted((a, b) -> b.getFecha().compareTo(a.getFecha()))
                .map(this::toResponse)
                .toList();
    }

    public List<BitacoraResponse> listarPorUsuario(Long idUsuario) {
        return repository.findByIdUsuarioOrderByFechaDesc(idUsuario)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<BitacoraResponse> listarPorTabla(String tabla) {
        return repository.findByTablaAfectadaIgnoreCaseOrderByFechaDesc(tabla)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<BitacoraResponse> listarPorAccion(String accion) {
        return repository.findByAccionIgnoreCaseOrderByFechaDesc(accion)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<BitacoraResponse> listarPorRango(LocalDateTime desde, LocalDateTime hasta) {
        if (desde == null || hasta == null) {
            throw new BusinessException("Debe enviar fecha desde y fecha hasta");
        }

        return repository.findByFechaBetweenOrderByFechaDesc(desde, hasta)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private Bitacora buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException("Registro de bitácora no encontrado"));
    }

    private BitacoraResponse toResponse(Bitacora b) {
        return BitacoraResponse.builder()
                .id(b.getId())
                .idUsuario(b.getIdUsuario())
                .tablaAfectada(b.getTablaAfectada())
                .accion(b.getAccion())
                .descripcion(b.getDescripcion())
                .fecha(b.getFecha())
                .ipOrigen(b.getIpOrigen())
                .userAgent(b.getUserAgent())
                .build();
    }
}