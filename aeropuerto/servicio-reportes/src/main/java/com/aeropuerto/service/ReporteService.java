package com.aeropuerto.service;

import com.aeropuerto.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteService {

    private final VuelosClientService vuelosClientService;
    private final ReservasClientService reservasClientService;
    private final PagosClientService pagosClientService;
    private final AbordajeClientService abordajeClientService;
    private final EquipajeClientService equipajeClientService;

    public IngresoVueloResponse ingresos(Long idVuelo, String token) {
        vuelosClientService.obtenerVuelo(idVuelo, token);

        List<BoletoResponse> boletos = reservasClientService.obtenerBoletosPorVuelo(idVuelo, token);

        BigDecimal total = BigDecimal.ZERO;

        for (BoletoResponse boleto : boletos) {
            List<PagoResponse> pagos = pagosClientService.obtenerPagosPorBoleto(boleto.getId(), token);

            for (PagoResponse pago : pagos) {
                if ("pagado".equalsIgnoreCase(pago.getEstado())) {
                    total = total.add(pago.getMonto());
                }
            }
        }

        return IngresoVueloResponse.builder()
                .idVuelo(idVuelo)
                .totalIngresos(total)
                .totalBoletos(boletos.size())
                .build();
    }

    public AbordajeReporteResponse abordaje(Long idVuelo, String token) {
        vuelosClientService.obtenerVuelo(idVuelo, token);

        List<AbordajeItemResponse> items = abordajeClientService.obtenerAbordajesPorVuelo(idVuelo, token);

        int abordados = 0;
        int noAbordados = 0;

        for (AbordajeItemResponse item : items) {
            if ("abordado".equalsIgnoreCase(item.getEstado())) {
                abordados++;
            } else {
                noAbordados++;
            }
        }

        return AbordajeReporteResponse.builder()
                .idVuelo(idVuelo)
                .abordados(abordados)
                .noAbordados(noAbordados)
                .build();
    }

    public EquipajeReporteResponse equipaje(Long idVuelo, String token) {
        vuelosClientService.obtenerVuelo(idVuelo, token);

        List<BoletoResponse> boletos = reservasClientService.obtenerBoletosPorVuelo(idVuelo, token);

        int totalMaletas = 0;
        BigDecimal pesoTotal = BigDecimal.ZERO;
        BigDecimal costoExtraTotal = BigDecimal.ZERO;

        for (BoletoResponse boleto : boletos) {
            List<MaletaResponse> maletas = equipajeClientService.obtenerMaletasPorBoleto(boleto.getId(), token);

            totalMaletas += maletas.size();

            for (MaletaResponse maleta : maletas) {
                if (maleta.getPeso() != null) {
                    pesoTotal = pesoTotal.add(maleta.getPeso());
                }
                if (maleta.getCostoExtra() != null) {
                    costoExtraTotal = costoExtraTotal.add(maleta.getCostoExtra());
                }
            }
        }

        return EquipajeReporteResponse.builder()
                .idVuelo(idVuelo)
                .totalMaletas(totalMaletas)
                .pesoTotal(pesoTotal)
                .costoExtraTotal(costoExtraTotal)
                .build();
    }

    public OcupacionVueloResponse ocupacion(Long idVuelo, String token) {
        vuelosClientService.obtenerVuelo(idVuelo, token);

        List<BoletoResponse> boletos = reservasClientService.obtenerBoletosPorVuelo(idVuelo, token);
        List<AbordajeItemResponse> abordajes = abordajeClientService.obtenerAbordajesPorVuelo(idVuelo, token);

        int abordados = 0;
        int noAbordados = 0;

        for (AbordajeItemResponse item : abordajes) {
            if ("abordado".equalsIgnoreCase(item.getEstado())) {
                abordados++;
            } else {
                noAbordados++;
            }
        }

        return OcupacionVueloResponse.builder()
                .idVuelo(idVuelo)
                .totalBoletos(boletos.size())
                .abordados(abordados)
                .noAbordados(noAbordados)
                .build();
    }

    public ReporteGeneralVueloResponse general(Long idVuelo, String token) {
        return ReporteGeneralVueloResponse.builder()
                .ingresos(ingresos(idVuelo, token))
                .abordaje(abordaje(idVuelo, token))
                .equipaje(equipaje(idVuelo, token))
                .ocupacion(ocupacion(idVuelo, token))
                .build();
    }
}
