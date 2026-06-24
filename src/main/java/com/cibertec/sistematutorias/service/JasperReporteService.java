package com.cibertec.sistematutorias.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.SesionTutoria;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.engine.design.JRDesignBand;
import net.sf.jasperreports.engine.design.JRDesignExpression;
import net.sf.jasperreports.engine.design.JRDesignField;
import net.sf.jasperreports.engine.design.JRDesignSection;
import net.sf.jasperreports.engine.design.JRDesignStaticText;
import net.sf.jasperreports.engine.design.JRDesignTextField;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.type.HorizontalTextAlignEnum;
import net.sf.jasperreports.engine.type.OrientationEnum;
import net.sf.jasperreports.engine.type.VerticalTextAlignEnum;

@Service
@SuppressWarnings("null")
public class JasperReporteService {

    private final SesionTutoriaService sesionTutoriaService;

    public JasperReporteService(SesionTutoriaService sesionTutoriaService) {
        this.sesionTutoriaService = sesionTutoriaService;
    }

    public byte[] generarReporteTutoriasPdf() throws JRException {
        List<SesionTutoria> sesiones = sesionTutoriaService.listarHistorialGeneral();
        List<Map<String, ?>> datos = prepararDatos(sesiones);

        JasperDesign diseno = crearDisenoReporte();
        JasperReport reporte = JasperCompileManager.compileReport(diseno);

        Map<String, Object> parametros = new HashMap<>();

        JasperPrint impresion = JasperFillManager.fillReport(
                reporte,
                parametros,
                new JRMapCollectionDataSource(datos)
        );

        return JasperExportManager.exportReportToPdf(impresion);
    }

    private List<Map<String, ?>> prepararDatos(List<SesionTutoria> sesiones) {
        List<Map<String, ?>> datos = new ArrayList<>();

        for (SesionTutoria sesion : sesiones) {
            Map<String, Object> fila = new HashMap<>();

            fila.put("id", texto(sesion.getId_sesion()));
            fila.put("estudiante", obtenerEstudiante(sesion));
            fila.put("tutor", obtenerTutor(sesion));
            fila.put("fecha", texto(sesion.getFecha()));
            fila.put("hora", texto(sesion.getHora()));
            fila.put("asistencia", texto(sesion.getAsistencia()));
            fila.put("estado", texto(sesion.getEstado()));
            fila.put("observaciones", texto(sesion.getObservaciones()));

            datos.add(fila);
        }

        return datos;
    }

    private JasperDesign crearDisenoReporte() throws JRException {
        JasperDesign diseno = new JasperDesign();

        diseno.setName("reporte_tutorias");
        diseno.setPageWidth(842);
        diseno.setPageHeight(595);
        diseno.setOrientation(OrientationEnum.LANDSCAPE);
        diseno.setLeftMargin(20);
        diseno.setRightMargin(20);
        diseno.setTopMargin(20);
        diseno.setBottomMargin(20);
        diseno.setColumnWidth(802);

        agregarCampo(diseno, "id");
        agregarCampo(diseno, "estudiante");
        agregarCampo(diseno, "tutor");
        agregarCampo(diseno, "fecha");
        agregarCampo(diseno, "hora");
        agregarCampo(diseno, "asistencia");
        agregarCampo(diseno, "estado");
        agregarCampo(diseno, "observaciones");

        diseno.setTitle(crearTitulo());
        diseno.setColumnHeader(crearCabecera());

        JRDesignSection detalle = (JRDesignSection) diseno.getDetailSection();
        detalle.addBand(crearDetalle());

        diseno.setPageFooter(crearPiePagina());

        return diseno;
    }

    private void agregarCampo(JasperDesign diseno, String nombre) throws JRException {
        JRDesignField campo = new JRDesignField();
        campo.setName(nombre);
        campo.setValueClass(String.class);
        diseno.addField(campo);
    }

    private JRDesignBand crearTitulo() {
        JRDesignBand banda = new JRDesignBand();
        banda.setHeight(80);

        JRDesignStaticText titulo = textoEstatico(
                "Sistema Web de Gestión de Tutorías Académicas",
                0, 0, 802, 30, 18, true
        );
        titulo.setHorizontalTextAlign(HorizontalTextAlignEnum.CENTER);
        banda.addElement(titulo);

        JRDesignStaticText subtitulo = textoEstatico(
                "Reporte de Tutorías Realizadas",
                0, 35, 802, 25, 14, true
        );
        subtitulo.setHorizontalTextAlign(HorizontalTextAlignEnum.CENTER);
        banda.addElement(subtitulo);

        return banda;
    }

    private JRDesignBand crearCabecera() {
        JRDesignBand banda = new JRDesignBand();
        banda.setHeight(25);

        banda.addElement(textoEstatico("ID", 0, 0, 35, 20, 8, true));
        banda.addElement(textoEstatico("Estudiante", 40, 0, 150, 20, 8, true));
        banda.addElement(textoEstatico("Tutor", 195, 0, 125, 20, 8, true));
        banda.addElement(textoEstatico("Fecha", 325, 0, 70, 20, 8, true));
        banda.addElement(textoEstatico("Hora", 400, 0, 50, 20, 8, true));
        banda.addElement(textoEstatico("Asistencia", 455, 0, 75, 20, 8, true));
        banda.addElement(textoEstatico("Estado", 535, 0, 75, 20, 8, true));
        banda.addElement(textoEstatico("Observaciones", 615, 0, 185, 20, 8, true));

        return banda;
    }

    private JRDesignBand crearDetalle() {
        JRDesignBand banda = new JRDesignBand();
        banda.setHeight(24);

        banda.addElement(campoTexto("id", 0, 0, 35, 18));
        banda.addElement(campoTexto("estudiante", 40, 0, 150, 18));
        banda.addElement(campoTexto("tutor", 195, 0, 125, 18));
        banda.addElement(campoTexto("fecha", 325, 0, 70, 18));
        banda.addElement(campoTexto("hora", 400, 0, 50, 18));
        banda.addElement(campoTexto("asistencia", 455, 0, 75, 18));
        banda.addElement(campoTexto("estado", 535, 0, 75, 18));
        banda.addElement(campoTexto("observaciones", 615, 0, 185, 18));

        return banda;
    }

    private JRDesignBand crearPiePagina() {
        JRDesignBand banda = new JRDesignBand();
        banda.setHeight(30);

        JRDesignStaticText texto = textoEstatico(
                "Reporte generado desde el Sistema Web de Gestión de Tutorías Académicas.",
                0, 8, 520, 15, 8, false
        );
        banda.addElement(texto);

        JRDesignTextField pagina = new JRDesignTextField();
        pagina.setX(700);
        pagina.setY(8);
        pagina.setWidth(100);
        pagina.setHeight(15);
        pagina.setFontSize(8f);
        pagina.setHorizontalTextAlign(HorizontalTextAlignEnum.RIGHT);
        pagina.setExpression(expresion("\"Página \" + $V{PAGE_NUMBER}"));
        banda.addElement(pagina);

        return banda;
    }

    private JRDesignStaticText textoEstatico(String valor, int x, int y, int ancho, int alto, int tamanio, boolean negrita) {
        JRDesignStaticText texto = new JRDesignStaticText();
        texto.setX(x);
        texto.setY(y);
        texto.setWidth(ancho);
        texto.setHeight(alto);
        texto.setText(valor);
        texto.setFontSize((float) tamanio);
        texto.setBold(negrita);
        texto.setVerticalTextAlign(VerticalTextAlignEnum.MIDDLE);
        return texto;
    }

    private JRDesignTextField campoTexto(String campo, int x, int y, int ancho, int alto) {
        JRDesignTextField texto = new JRDesignTextField();
        texto.setX(x);
        texto.setY(y);
        texto.setWidth(ancho);
        texto.setHeight(alto);
        texto.setFontSize(8f);
        texto.setBlankWhenNull(true);
        texto.setVerticalTextAlign(VerticalTextAlignEnum.MIDDLE);
        texto.setExpression(expresion("$F{" + campo + "}"));
        return texto;
    }

    private JRDesignExpression expresion(String valor) {
        JRDesignExpression expresion = new JRDesignExpression();
        expresion.setText(valor);
        return expresion;
    }

    private String texto(Object valor) {
        return valor != null ? valor.toString() : "";
    }

    private String obtenerEstudiante(SesionTutoria sesion) {
        if (sesion.getEstudiante() == null) {
            return "Sin estudiante";
        }

        return texto(sesion.getEstudiante().getNombres()) + " " + texto(sesion.getEstudiante().getApellidos());
    }

    private String obtenerTutor(SesionTutoria sesion) {
        if (sesion.getTutor() == null) {
            return "Sin tutor";
        }

        return texto(sesion.getTutor().getNombres()) + " " + texto(sesion.getTutor().getApellidos());
    }
}