package com.aeropuerto.service;


import com.aeropuerto.dto.AbordajeResponse;
import com.aeropuerto.dto.CerrarAbordajeVueloRequest;
import com.aeropuerto.dto.RegistrarAbordajeRequest;
import com.aeropuerto.entity.Abordaje;
import com.aeropuerto.entity.Boleto;
import com.aeropuerto.exception.BusinessException;
import com.aeropuerto.repository.AbordajeRepository;
import com.aeropuerto.repository.BoletoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbordajeService {

    private final AbordajeRepository abordajeRepository;
    private final BoletoRepository boletoRepository;

    public AbordajeResponse registrar(Long idUsuarioRegistro, RegistrarAbordajeRequest req) {
        Boleto boleto = boletoRepository.findById(req.getIdBoleto())
                .orElseThrow(() -> new BusinessException("Boleto no encontrado"));

        if ("cancelado".equalsIgnoreCase(boleto.getEstado())) {
            throw new BusinessException("No se puede abordar un boleto cancelado");
        }

        if ("abordado".equalsIgnoreCase(boleto.getEstado())) {
            throw new BusinessException("El boleto ya fue abordado");
        }

        abordajeRepository.findByIdBoleto(req.getIdBoleto()).ifPresent(a -> {
            if ("abordado".equalsIgnoreCase(a.getEstado())) {
                throw new BusinessException("El abordaje ya fue registrado");
            }
        });

        Abordaje abordaje = abordajeRepository.findByIdBoleto(req.getIdBoleto())
                .orElseGet(Abordaje::new);

        abordaje.setIdBoleto(req.getIdBoleto());
        abordaje.setEstado("abordado");
        abordaje.setFechaAbordaje(LocalDateTime.now());
        abordaje.setObservacion(req.getObservacion());
        abordaje.setIdUsuarioRegistro(idUsuarioRegistro);

        boleto.setEstado("completado");
        boletoRepository.save(boleto);

        return toResponse(abordajeRepository.save(abordaje));
    }

    public AbordajeResponse obtenerPorBoleto(Long idBoleto) {
        Abordaje abordaje = abordajeRepository.findByIdBoleto(idBoleto)
                .orElseThrow(() -> new BusinessException("No existe registro de abordaje para ese boleto"));
        return toResponse(abordaje);
    }

    public List<AbordajeResponse> listarPorVuelo(Long idVuelo) {
        List<Boleto> boletos = boletoRepository.findByIdVuelo(idVuelo);

        return boletos.stream()
                .map(boleto -> abordajeRepository.findByIdBoleto(boleto.getId()).orElse(null))
                .filter(a -> a != null)
                .map(this::toResponse)
                .toList();
    }

    public int cerrarAbordajeVuelo(CerrarAbordajeVueloRequest req) {
        List<Boleto> boletos = boletoRepository.findByIdVuelo(req.getIdVuelo());

        int cancelados = 0;

        for (Boleto boleto : boletos) {
            boolean yaAbordado = abordajeRepository.findByIdBoleto(boleto.getId())
                    .map(a -> "abordado".equalsIgnoreCase(a.getEstado()))
                    .orElse(false);

            if (!yaAbordado && !"cancelado".equalsIgnoreCase(boleto.getEstado())) {
                boleto.setEstado("cancelado");
                boletoRepository.save(boleto);

                Abordaje abordaje = abordajeRepository.findByIdBoleto(boleto.getId())
                        .orElseGet(Abordaje::new);

                abordaje.setIdBoleto(boleto.getId());
                abordaje.setEstado("no_abordado");
                abordaje.setFechaAbordaje(null);
                abordaje.setObservacion("Boleto cancelado por cierre de abordaje");
                abordajeRepository.save(abordaje);

                cancelados++;
            }
        }

        return cancelados;
    }

    private AbordajeResponse toResponse(Abordaje abordaje) {
        return AbordajeResponse.builder()
                .id(abordaje.getId())
                .idBoleto(abordaje.getIdBoleto())
                .estado(abordaje.getEstado())
                .fechaAbordaje(abordaje.getFechaAbordaje())
                .observacion(abordaje.getObservacion())
                .idUsuarioRegistro(abordaje.getIdUsuarioRegistro())
                .build();
    }
}
