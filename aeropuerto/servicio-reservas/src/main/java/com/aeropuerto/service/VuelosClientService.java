package com.aeropuerto.service;

import com.aeropuerto.dto.AsientoVueloDetalleResponse;
import com.aeropuerto.dto.CambiarEstadoAsientoVueloRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class VuelosClientService {

    @Value("${services.vuelos.url}")
    private String vuelosServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<AsientoVueloDetalleResponse> obtenerMapaAsientos(Long idVuelo, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<AsientoVueloDetalleResponse[]> response = restTemplate.exchange(
                vuelosServiceUrl + "/api/vuelos/" + idVuelo + "/mapa-asientos",
                HttpMethod.GET,
                entity,
                AsientoVueloDetalleResponse[].class
        );

        if (response.getBody() == null) {
            throw new RuntimeException("No se encontró mapa de asientos");
        }

        return Arrays.asList(response.getBody());
    }

    public void cambiarEstadoAsiento(Long idVuelo, Long idAsiento, String estado, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CambiarEstadoAsientoVueloRequest> entity =
                new HttpEntity<>(new CambiarEstadoAsientoVueloRequest(estado), headers);

        restTemplate.exchange(
                vuelosServiceUrl + "/api/vuelos/" + idVuelo + "/asientos/" + idAsiento + "/estado",
                HttpMethod.PUT,
                entity,
                Void.class
        );
    }
}
