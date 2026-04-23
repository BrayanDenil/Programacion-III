package com.aeropuerto.service;

import com.aeropuerto.dto.PagoResponse;
import com.aeropuerto.exception.BusinessException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class PagosClientService {

    @Value("${services.pagos.url}")
    private String pagosUrl;

    private final RestTemplate restTemplate;

    public PagosClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<PagoResponse> obtenerPagosPorBoleto(Long idBoleto, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<PagoResponse[]> response = restTemplate.exchange(
                    pagosUrl + "/api/pagos/boleto/" + idBoleto,
                    HttpMethod.GET,
                    entity,
                    PagoResponse[].class
            );

            return response.getBody() != null ? Arrays.asList(response.getBody()) : List.of();
        } catch (Exception ex) {
            throw new BusinessException("No se pudieron consultar los pagos");
        }
    }
}