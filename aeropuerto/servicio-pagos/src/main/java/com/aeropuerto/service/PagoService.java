package com.aeropuerto.service;

import com.aeropuerto.dto.CrearPagoRequest;
import com.aeropuerto.dto.PagoResponse;
import com.aeropuerto.entity.Pago;
import com.aeropuerto.repository.PagoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository repository;
    private final ReservasClientService reservasClient;

    public PagoResponse crear(CrearPagoRequest req, String token) {
        reservasClient.validarBoleto(req.getIdBoleto(), token);

        repository.findFirstByIdBoletoOrderByFechaDesc(req.getIdBoleto())
                .ifPresent(p -> {
                    if ("pagado".equalsIgnoreCase(p.getEstado())) {
                        throw new RuntimeException("El boleto ya está pagado");
                    }
                });

        Pago pago = new Pago();
        pago.setIdBoleto(req.getIdBoleto());
        pago.setMonto(req.getMonto());
        pago.setMetodo(req.getMetodo());
        pago.setEstado("pendiente");
        pago.setFecha(LocalDateTime.now());

        return map(repository.save(pago));
    }

    public PagoResponse confirmar(Long id) {
        Pago pago = find(id);

        if ("pagado".equalsIgnoreCase(pago.getEstado())) {
            throw new RuntimeException("Ya confirmado");
        }

        pago.setEstado("pagado");
        return map(repository.save(pago));
    }

    public PagoResponse rechazar(Long id) {
        Pago pago = find(id);
        pago.setEstado("rechazado");
        return map(repository.save(pago));
    }

    public List<PagoResponse> listarPorBoleto(Long idBoleto) {
        return repository.findByIdBoleto(idBoleto)
                .stream().map(this::map).toList();
    }

    private Pago find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));
    }

    private PagoResponse map(Pago p) {
        return PagoResponse.builder()
                .id(p.getId())
                .idBoleto(p.getIdBoleto())
                .monto(p.getMonto())
                .metodo(p.getMetodo())
                .estado(p.getEstado())
                .fecha(p.getFecha())
                .build();
    }
}
