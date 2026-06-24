package com.cibertec.sistematutorias.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.sistematutorias.service.JasperReporteService;

import net.sf.jasperreports.engine.JRException;

@Controller
@RequestMapping("/reportes/pdf")
@SuppressWarnings("null")
public class JasperReporteController {

    private final JasperReporteService jasperReporteService;

    public JasperReporteController(JasperReporteService jasperReporteService) {
        this.jasperReporteService = jasperReporteService;
    }

    @GetMapping("/tutorias")
    public ResponseEntity<byte[]> descargarReporteTutorias() throws JRException {
        byte[] pdf = jasperReporteService.generarReporteTutoriasPdf();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=reporte-tutorias.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }
}