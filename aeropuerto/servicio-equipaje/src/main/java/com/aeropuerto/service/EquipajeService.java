package com.aeropuerto.service;


import com.aeropuerto.dto.ActualizarMaletaRequest;
import com.aeropuerto.dto.CrearMaletaRequest;
import com.aeropuerto.dto.MaletaResponse;
import com.aeropuerto.dto.BoletoResponse;
import com.aeropuerto.entity.Maleta;
import com.aeropuerto.exception.BusinessException;
import com.aeropuerto.repository.MaletaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipajeService {

    private final MaletaRepository maletaRepository;
    private final ReservasClientService reservasClientService;

    public MaletaResponse crear(CrearMaletaRequest req, Long idUsuario, boolean esAdmin, String token) {
        validarPeso(req.getPeso());

        BoletoResponse boleto = reservasClientService.obtenerBoleto(req.getIdBoleto(), token);

        if (!esAdmin && !boleto.getIdUsuario().equals(idUsuario)) {
            throw new BusinessException("No puedes registrar equipaje para un boleto de otro usuario");
        }

        Maleta maleta = new Maleta();
        maleta.setIdBoleto(req.getIdBoleto());
        maleta.setPeso(req.getPeso());
        maleta.setEsExtra(req.getEsExtra());
        maleta.setCostoExtra(calcularCosto(req.getPeso(), req.getEsExtra()));

        return toResponse(maletaRepository.save(maleta));
    }

    public MaletaResponse obtener(Long idMaleta) {
        return toResponse(buscar(idMaleta));
    }

    public List<MaletaResponse> listarPorBoleto(Long idBoleto) {
        return maletaRepository.findByIdBoleto(idBoleto)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MaletaResponse> listarPorVuelo(Long idVuelo, String token) {
        // Como tu tabla no tiene id_vuelo, esto requeriría consultar boletos por vuelo desde reservas.
        // Por ahora dejamos esta operación para una siguiente mejora.
        throw new BusinessException("Listado por vuelo aún no implementado con el modelo actual");
    }

    public MaletaResponse actualizar(Long idMaleta, ActualizarMaletaRequest req, Long idUsuario, boolean esAdmin, String token) {
        validarPeso(req.getPeso());

        Maleta maleta = buscar(idMaleta);
        BoletoResponse boleto = reservasClientService.obtenerBoleto(maleta.getIdBoleto(), token);

        if (!esAdmin && !boleto.getIdUsuario().equals(idUsuario)) {
            throw new BusinessException("No puedes modificar equipaje de otro usuario");
        }

        maleta.setPeso(req.getPeso());
        maleta.setEsExtra(req.getEsExtra());
        maleta.setCostoExtra(calcularCosto(req.getPeso(), req.getEsExtra()));

        return toResponse(maletaRepository.save(maleta));
    }

    public void eliminar(Long idMaleta, Long idUsuario, boolean esAdmin, String token) {
        Maleta maleta = buscar(idMaleta);
        BoletoResponse boleto = reservasClientService.obtenerBoleto(maleta.getIdBoleto(), token);

        if (!esAdmin && !boleto.getIdUsuario().equals(idUsuario)) {
            throw new BusinessException("No puedes eliminar equipaje de otro usuario");
        }

        maletaRepository.delete(maleta);
    }

    private Maleta buscar(Long idMaleta) {
        return maletaRepository.findById(idMaleta)
                .orElseThrow(() -> new BusinessException("Maleta no encontrada"));
    }

    private void validarPeso(BigDecimal peso) {
        if (peso == null || peso.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("El peso debe ser mayor a 0");
        }
    }

    private BigDecimal calcularCosto(BigDecimal peso, Boolean esExtra) {
        if (!Boolean.TRUE.equals(esExtra)) {
            return BigDecimal.ZERO;
        }

        if (peso.compareTo(new BigDecimal("10")) <= 0) {
            return new BigDecimal("25.00");
        } else if (peso.compareTo(new BigDecimal("20")) <= 0) {
            return new BigDecimal("50.00");
        } else {
            return new BigDecimal("75.00");
        }
    }

    private MaletaResponse toResponse(Maleta maleta) {
        return MaletaResponse.builder()
                .id(maleta.getId())
                .idBoleto(maleta.getIdBoleto())
                .peso(maleta.getPeso())
                .esExtra(maleta.getEsExtra())
                .costoExtra(maleta.getCostoExtra())
                .build();
    }
}