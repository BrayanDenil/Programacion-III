package com.aeropuerto.service;

import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.http.HttpHeaders;

@Service
@RequiredArgsConstructor
public class ReservasClientService {

    private final RestTemplate restTemplate;

    @Value("${services.reservas.url}")
    private String url;

    public void validarBoleto(Long idBoleto, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            restTemplate.exchange(
                    url + "/api/boletos/" + idBoleto,
                    HttpMethod.GET,
                    entity,
                    String.class
            );
        } catch (Exception e) {
            throw new RuntimeException("Boleto no válido");
        }
    }
}