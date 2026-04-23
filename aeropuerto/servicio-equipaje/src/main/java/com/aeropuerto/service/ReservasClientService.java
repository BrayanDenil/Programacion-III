package com.aeropuerto.service;


import com.aeropuerto.dto.BoletoResponse;
import com.aeropuerto.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ReservasClientService {

    @Value("${services.reservas.url}")
    private String reservasServiceUrl;

    private final RestTemplate restTemplate;

    public ReservasClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public BoletoResponse obtenerBoleto(Long idBoleto, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<BoletoResponse> response = restTemplate.exchange(
                    reservasServiceUrl + "/api/boletos/" + idBoleto,
                    HttpMethod.GET,
                    entity,
                    BoletoResponse.class
            );

            if (response.getBody() == null) {
                throw new BusinessException("No se encontró el boleto");
            }

            return response.getBody();
        } catch (Exception ex) {
            throw new BusinessException("No se pudo validar el boleto en servicio-reservas");
        }
    }
}