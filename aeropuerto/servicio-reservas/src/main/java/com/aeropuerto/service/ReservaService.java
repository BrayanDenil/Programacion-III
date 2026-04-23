package com.aeropuerto.service;

import com.aeropuerto.dto.ConfirmarReservaRequest;
import com.aeropuerto.dto.CrearReservaRequest;
import com.aeropuerto.entity.Boleto;
import com.aeropuerto.entity.Reserva;
import com.aeropuerto.repository.BoletoRepository;
import com.aeropuerto.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {
    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea','AdministradorAerolinea')")
    @GetMapping("/vuelo/{idVuelo}")
    public List<Boleto> listarPorVuelo(@PathVariable Long idVuelo) {
        return boletoRepository.findByIdVuelo(idVuelo);
    }
    private final ReservaRepository reservaRepository;
    private final BoletoRepository boletoRepository;
    private final VuelosClientService vuelosClientService;

    public List<Reserva> listarPorUsuario(Long idUsuario) {
        return reservaRepository.findByIdUsuario(idUsuario);
    }

    public Reserva obtener(Long idReserva) {
        return reservaRepository.findById(idReserva)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    public Reserva crear(Long idUsuario, CrearReservaRequest req, String token) {
        vuelosClientService.cambiarEstadoAsiento(req.getIdVuelo(), req.getIdAsiento(), "reservado", token);

        Reserva reserva = new Reserva();
        reserva.setIdUsuario(idUsuario);
        reserva.setIdVuelo(req.getIdVuelo());
        reserva.setIdAsiento(req.getIdAsiento());
        reserva.setEstado("reservado");
        reserva.setFechaSalida(req.getFechaSalida());
        reserva.setFechaExpiracion(LocalDateTime.now().plusMinutes(15));

        return reservaRepository.save(reserva);
    }

    public Boleto confirmar(Long idReserva, Long idUsuario, ConfirmarReservaRequest req, String token) {
        Reserva reserva = obtener(idReserva);

        if (!reserva.getIdUsuario().equals(idUsuario)) {
            throw new RuntimeException("La reserva no pertenece al usuario");
        }

        Boleto boleto = new Boleto();
        boleto.setIdUsuario(idUsuario);
        boleto.setIdVuelo(reserva.getIdVuelo());
        boleto.setEstado("pagado");
        boleto.setTipoPasajero(req.getTipoPasajero());
        boleto.setTieneAsiento(true);
        boleto.setPrecioTotal(req.getPrecioTotal());
        boleto.setIdClaseTipo(req.getIdClaseTipo());
        boleto.setFechaCreacion(LocalDateTime.now());
        boleto.setRequiereSillaRuedas(req.getRequiereSillaRuedas() != null ? req.getRequiereSillaRuedas() : false);
        boleto.setRequiereAsistenciaEspecial(req.getRequiereAsistenciaEspecial() != null ? req.getRequiereAsistenciaEspecial() : false);
        boleto.setObservacionesAsistencia(req.getObservacionesAsistencia());

        Boleto guardado = boletoRepository.save(boleto);

        vuelosClientService.cambiarEstadoAsiento(reserva.getIdVuelo(), reserva.getIdAsiento(), "vendido", token);

        reserva.setEstado("confirmado");
        reservaRepository.save(reserva);

        return guardado;
    }
}