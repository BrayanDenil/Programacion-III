package com.aeropuerto.service;

import com.aeropuerto.dto.BoletoResponse;
import com.aeropuerto.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ReservasClientService {

    @Value("${services.reservas.url}")
    private String reservasUrl;

    private final RestTemplate restTemplate;

    public ReservasClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<BoletoResponse> obtenerBoletosPorVuelo(Long idVuelo, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<BoletoResponse[]> response = restTemplate.exchange(
                    reservasUrl + "/api/boletos/vuelo/" + idVuelo,
                    HttpMethod.GET,
                    entity,
                    BoletoResponse[].class
            );

            return response.getBody() != null ? Arrays.asList(response.getBody()) : List.of();
        } catch (Exception ex) {
            throw new BusinessException("No se pudieron consultar los boletos del vuelo");
        }
    }

    public BoletoResponse obtenerBoleto(Long idBoleto, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<BoletoResponse> response = restTemplate.exchange(
                    reservasUrl + "/api/boletos/" + idBoleto,
                    HttpMethod.GET,
                    entity,
                    BoletoResponse.class
            );

            return response.getBody();
        } catch (Exception ex) {
            throw new BusinessException("No se pudo consultar el boleto");
        }
    }
}
