package com.aeropuerto.service;

import com.aeropuerto.dto.AbordajeItemResponse;
import com.aeropuerto.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class AbordajeClientService {

    @Value("${services.abordaje.url}")
    private String abordajeUrl;

    private final RestTemplate restTemplate;

    public AbordajeClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<AbordajeItemResponse> obtenerAbordajesPorVuelo(Long idVuelo, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<AbordajeItemResponse[]> response = restTemplate.exchange(
                    abordajeUrl + "/api/abordajes/vuelo/" + idVuelo,
                    HttpMethod.GET,
                    entity,
                    AbordajeItemResponse[].class
            );

            return response.getBody() != null ? Arrays.asList(response.getBody()) : List.of();
        } catch (Exception ex) {
            throw new BusinessException("No se pudieron consultar los abordajes");
        }
    }
}