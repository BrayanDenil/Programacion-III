package com.aeropuerto.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PagoResponse {
    private Long id;
    private Long idBoleto;
    private BigDecimal monto;
    private String metodo;
    private String estado;
    private LocalDateTime fecha;
}
