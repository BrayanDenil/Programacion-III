package com.aeropuerto.controller;


import com.aeropuerto.dto.*;
import com.aeropuerto.service.ReportePdfService;
import com.aeropuerto.service.ReporteService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reportes")
public class ReportesController {

    private final ReporteService reporteService;
    private final ReportePdfService reportePdfService;

    public ReportesController(ReporteService reporteService, ReportePdfService reportePdfService) {
        this.reporteService = reporteService;
        this.reportePdfService = reportePdfService;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping("/ingresos/vuelo/{idVuelo}")
    public IngresoVueloResponse ingresos(@PathVariable Long idVuelo,
                                         @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return reporteService.ingresos(idVuelo, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping("/abordaje/vuelo/{idVuelo}")
    public AbordajeReporteResponse abordaje(@PathVariable Long idVuelo,
                                            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return reporteService.abordaje(idVuelo, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping("/equipaje/vuelo/{idVuelo}")
    public EquipajeReporteResponse equipaje(@PathVariable Long idVuelo,
                                            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return reporteService.equipaje(idVuelo, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping("/ocupacion/vuelo/{idVuelo}")
    public OcupacionVueloResponse ocupacion(@PathVariable Long idVuelo,
                                            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return reporteService.ocupacion(idVuelo, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping("/general/vuelo/{idVuelo}")
    public ReporteGeneralVueloResponse general(@PathVariable Long idVuelo,
                                               @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return reporteService.general(idVuelo, authHeader.substring(7));
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping(value = "/general/vuelo/{idVuelo}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> generalPdf(@PathVariable Long idVuelo,
                                             @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        byte[] pdf = reportePdfService.generarPdfGeneralVuelo(idVuelo, authHeader.substring(7));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=reporte_general_vuelo_" + idVuelo + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping(value = "/ingresos/vuelo/{idVuelo}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> ingresosPdf(@PathVariable Long idVuelo,
                                              @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        byte[] pdf = reportePdfService.generarPdfIngresos(idVuelo, authHeader.substring(7));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=reporte_ingresos_vuelo_" + idVuelo + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping(value = "/abordaje/vuelo/{idVuelo}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> abordajePdf(@PathVariable Long idVuelo,
                                              @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        byte[] pdf = reportePdfService.generarPdfAbordaje(idVuelo, authHeader.substring(7));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=reporte_abordaje_vuelo_" + idVuelo + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @PreAuthorize("hasAnyAuthority('SuperAdmin','ConsultasAerolinea')")
    @GetMapping(value = "/equipaje/vuelo/{idVuelo}/pdf", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> equipajePdf(@PathVariable Long idVuelo,
                                              @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        byte[] pdf = reportePdfService.generarPdfEquipaje(idVuelo, authHeader.substring(7));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=reporte_equipaje_vuelo_" + idVuelo + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
