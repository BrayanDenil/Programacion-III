package com.aeropuerto.service;

import com.aeropuerto.dto.MaletaResponse;
import com.aeropuerto.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class EquipajeClientService {

    @Value("${services.equipaje.url}")
    private String equipajeUrl;

    private final RestTemplate restTemplate;

    public EquipajeClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<MaletaResponse> obtenerMaletasPorBoleto(Long idBoleto, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<MaletaResponse[]> response = restTemplate.exchange(
                    equipajeUrl + "/api/equipaje/boleto/" + idBoleto,
                    HttpMethod.GET,
                    entity,
                    MaletaResponse[].class
            );

            return response.getBody() != null ? Arrays.asList(response.getBody()) : List.of();
        } catch (Exception ex) {
            throw new BusinessException("No se pudo consultar el equipaje");
        }
    }
}