package com.aeropuerto.service;


import com.aeropuerto.dto.VueloResponse;
import com.aeropuerto.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class VuelosClientService {

    @Value("${services.vuelos.url}")
    private String vuelosUrl;

    private final RestTemplate restTemplate;

    public VuelosClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public VueloResponse obtenerVuelo(Long idVuelo, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<VueloResponse> response = restTemplate.exchange(
                    vuelosUrl + "/api/vuelos/" + idVuelo,
                    HttpMethod.GET,
                    entity,
                    VueloResponse.class
            );
            return response.getBody();
        } catch (Exception ex) {
            throw new BusinessException("No se pudo consultar el vuelo");
        }
    }
}