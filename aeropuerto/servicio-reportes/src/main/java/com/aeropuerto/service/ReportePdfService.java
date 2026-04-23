package com.aeropuerto.service;


import com.aeropuerto.dto.*;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Font;

import java.awt.*;

import java.io.ByteArrayOutputStream;

@Service
public class ReportePdfService {

    private final ReporteService reporteService;

    public ReportePdfService(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    public byte[] generarPdfGeneralVuelo(Long idVuelo, String token) {
        ReporteGeneralVueloResponse reporte = reporteService.general(idVuelo, token);

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);

            document.open();

            Font titulo = new Font(Font.HELVETICA, 16, Font.BOLD);
            Font subtitulo = new Font(Font.HELVETICA, 12, Font.BOLD);

            document.add(new Paragraph("Reporte General de Vuelo", titulo));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Vuelo ID: " + idVuelo, subtitulo));
            document.add(new Paragraph(" "));

            PdfPTable tabla = new PdfPTable(2);
            tabla.setWidthPercentage(100);

            tabla.addCell("Total ingresos");
            tabla.addCell(String.valueOf(reporte.getIngresos().getTotalIngresos()));

            tabla.addCell("Total boletos");
            tabla.addCell(String.valueOf(reporte.getIngresos().getTotalBoletos()));

            tabla.addCell("Abordados");
            tabla.addCell(String.valueOf(reporte.getAbordaje().getAbordados()));

            tabla.addCell("No abordados");
            tabla.addCell(String.valueOf(reporte.getAbordaje().getNoAbordados()));

            tabla.addCell("Total maletas");
            tabla.addCell(String.valueOf(reporte.getEquipaje().getTotalMaletas()));

            tabla.addCell("Peso total");
            tabla.addCell(String.valueOf(reporte.getEquipaje().getPesoTotal()));

            tabla.addCell("Costo extra total");
            tabla.addCell(String.valueOf(reporte.getEquipaje().getCostoExtraTotal()));

            document.add(tabla);
            document.close();

            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error generando PDF");
        }
    }

    public byte[] generarPdfIngresos(Long idVuelo, String token) {
        IngresoVueloResponse reporte = reporteService.ingresos(idVuelo, token);

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph("Reporte de Ingresos por Vuelo"));
            document.add(new Paragraph("Vuelo ID: " + reporte.getIdVuelo()));
            document.add(new Paragraph("Total boletos: " + reporte.getTotalBoletos()));
            document.add(new Paragraph("Total ingresos: " + reporte.getTotalIngresos()));

            document.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error generando PDF");
        }
    }

    public byte[] generarPdfAbordaje(Long idVuelo, String token) {
        AbordajeReporteResponse reporte = reporteService.abordaje(idVuelo, token);

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph("Reporte de Abordaje por Vuelo"));
            document.add(new Paragraph("Vuelo ID: " + reporte.getIdVuelo()));
            document.add(new Paragraph("Abordados: " + reporte.getAbordados()));
            document.add(new Paragraph("No abordados: " + reporte.getNoAbordados()));

            document.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error generando PDF");
        }
    }

    public byte[] generarPdfEquipaje(Long idVuelo, String token) {
        EquipajeReporteResponse reporte = reporteService.equipaje(idVuelo, token);

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph("Reporte de Equipaje por Vuelo"));
            document.add(new Paragraph("Vuelo ID: " + reporte.getIdVuelo()));
            document.add(new Paragraph("Total maletas: " + reporte.getTotalMaletas()));
            document.add(new Paragraph("Peso total: " + reporte.getPesoTotal()));
            document.add(new Paragraph("Costo extra total: " + reporte.getCostoExtraTotal()));

            document.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error generando PDF");
        }
    }
}