package com.cibertec.sistematutorias.controller;

import java.time.LocalDate;

import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.model.Justificacion;
import com.cibertec.sistematutorias.model.Mensaje;
import com.cibertec.sistematutorias.model.Usuario;
import com.cibertec.sistematutorias.service.AsistenciaService;
import com.cibertec.sistematutorias.service.CursoService;
import com.cibertec.sistematutorias.service.EstudianteService;
import com.cibertec.sistematutorias.service.JustificacionService;
import com.cibertec.sistematutorias.service.MensajeService;
import com.cibertec.sistematutorias.service.NotaService;
import com.cibertec.sistematutorias.service.UsuarioService;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@SuppressWarnings("null")
@Controller
public class MiPortalController {

    private final EstudianteService estudianteService;
    private final CursoService cursoService;
    private final NotaService notaService;
    private final AsistenciaService asistenciaService;
    private final MensajeService mensajeService;
    private final JustificacionService justificacionService;
    private final UsuarioService usuarioService;

    public MiPortalController(EstudianteService estudianteService,
                              CursoService cursoService,
                              NotaService notaService,
                              AsistenciaService asistenciaService,
                              MensajeService mensajeService,
                              JustificacionService justificacionService,
                              UsuarioService usuarioService) {
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
        this.notaService = notaService;
        this.asistenciaService = asistenciaService;
        this.mensajeService = mensajeService;
        this.justificacionService = justificacionService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/mi-portal")
    public String miPortal(Model model, HttpSession session) {
        return cargarPortal(model, session, "inicio");
    }

    @GetMapping("/mi-portal/actualizar")
    public String actualizarPortal() {
        return "redirect:/mi-portal";
    }

    @GetMapping("/mi-portal/cursos")
    public String misCursos(Model model, HttpSession session) {
        return cargarPortal(model, session, "cursos");
    }

    @GetMapping("/mi-portal/notas")
    public String misNotas(Model model, HttpSession session) {
        return cargarPortal(model, session, "notas");
    }

    @GetMapping("/mi-portal/asistencias")
    public String misAsistencias(Model model, HttpSession session) {
        return cargarPortal(model, session, "asistencias");
    }

    @GetMapping("/mi-portal/mensajes")
    public String misMensajes(Model model, HttpSession session) {
        return cargarPortal(model, session, "mensajes");
    }

    @GetMapping("/mi-portal/justificaciones")
    public String misJustificaciones(Model model, HttpSession session) {
        return cargarPortal(model, session, "justificaciones");
    }

    @PostMapping("/mi-portal/mensajes/enviar")
    public String enviarMensaje(@RequestParam("idReceptor") Integer idReceptor,
                                @RequestParam("asunto") String asunto,
                                @RequestParam("contenido") String contenido,
                                HttpSession session) {

        Integer idUsuario = convertirAInteger(session.getAttribute("idUsuario"));

        if (idUsuario == null) {
            return "redirect:/login";
        }

        Usuario emisor = usuarioService.buscarPorId(idUsuario);
        Usuario receptor = usuarioService.buscarPorId(idReceptor);

        if (emisor == null || receptor == null) {
            return "redirect:/mi-portal/mensajes?error";
        }

        Mensaje mensaje = new Mensaje();
        mensaje.setEmisor(emisor);
        mensaje.setReceptor(receptor);
        mensaje.setAsunto(asunto);
        mensaje.setContenido(contenido);
        mensaje.setFecha_envio(LocalDate.now());
        mensaje.setTipo_mensaje("Académico");
        mensaje.setEstado_mensaje("Enviado");
        mensaje.setEstado("Activo");

        mensajeService.guardar(mensaje);

        return "redirect:/mi-portal/mensajes?enviado";
    }

    @PostMapping("/mi-portal/justificaciones/registrar")
    public String registrarJustificacion(@RequestParam("fecha_falta") String fechaFalta,
                                         @RequestParam("motivo") String motivo,
                                         @RequestParam("descripcion") String descripcion,
                                         HttpSession session) {

        Integer idEstudiante = convertirAInteger(session.getAttribute("idEstudiante"));
        Integer idUsuario = convertirAInteger(session.getAttribute("idUsuario"));

        if (idEstudiante == null || idUsuario == null) {
            return "redirect:/login";
        }

        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);
        Usuario solicitante = usuarioService.buscarPorId(idUsuario);

        if (estudiante == null || solicitante == null) {
            return "redirect:/mi-portal/justificaciones?error";
        }

        Justificacion justificacion = new Justificacion();
        justificacion.setEstudiante(estudiante);
        justificacion.setSolicitante(solicitante);
        justificacion.setFecha_falta(LocalDate.parse(fechaFalta));
        justificacion.setFecha_solicitud(LocalDate.now());
        justificacion.setMotivo(motivo);
        justificacion.setDescripcion(descripcion);
        justificacion.setEstado_justificacion("Pendiente");
        justificacion.setRespuesta("Sin respuesta");
        justificacion.setEstado("Activo");

        justificacionService.guardar(justificacion);

        return "redirect:/mi-portal/justificaciones?registrado";
    }

    private String cargarPortal(Model model, HttpSession session, String seccionActiva) {
        String rol = (String) session.getAttribute("rolUsuario");

        Integer idEstudiante = convertirAInteger(session.getAttribute("idEstudiante"));
        Integer idUsuario = convertirAInteger(session.getAttribute("idUsuario"));

        if (rol == null) {
            return "redirect:/login";
        }

        if (!"Estudiante".equals(rol) && !"Padre de Familia".equals(rol)) {
            return "redirect:/";
        }

        if (idEstudiante == null) {
            return "redirect:/acceso-denegado";
        }

        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);

        if (estudiante == null) {
            return "redirect:/acceso-denegado";
        }

        model.addAttribute("estudiante", estudiante);
        model.addAttribute("rolActual", rol);
        model.addAttribute("seccionActiva", seccionActiva);
        model.addAttribute("tituloSeccion", obtenerTituloSeccion(seccionActiva));
        model.addAttribute("mensajeSeccion", obtenerMensajeSeccion(seccionActiva));

        model.addAttribute("cursos", cursoService.listarPorEstudiante(idEstudiante));
        model.addAttribute("notas", notaService.listarPorEstudiante(idEstudiante));
        model.addAttribute("asistencias", asistenciaService.listarPorEstudiante(idEstudiante));
        model.addAttribute("justificaciones", justificacionService.listarPorEstudiante(idEstudiante));
        model.addAttribute("receptoresMensaje", usuarioService.listarReceptoresPortal());

        if (idUsuario != null) {
            model.addAttribute("mensajes", mensajeService.listarPorUsuario(idUsuario));
        }

        return "mi-portal";
    }

    private Integer convertirAInteger(Object valor) {
        if (valor == null) {
            return null;
        }

        if (valor instanceof Integer) {
            return (Integer) valor;
        }

        if (valor instanceof Long) {
            return ((Long) valor).intValue();
        }

        if (valor instanceof Number) {
            return ((Number) valor).intValue();
        }

        try {
            return Integer.parseInt(valor.toString());
        } catch (Exception e) {
            return null;
        }
    }

    private String obtenerTituloSeccion(String seccion) {
        if ("cursos".equals(seccion)) return "Mis Cursos";
        if ("notas".equals(seccion)) return "Mis Notas";
        if ("asistencias".equals(seccion)) return "Mis Asistencias";
        if ("mensajes".equals(seccion)) return "Mensajes";
        if ("justificaciones".equals(seccion)) return "Justificaciones";

        return "Datos del Estudiante";
    }

    private String obtenerMensajeSeccion(String seccion) {
        if ("cursos".equals(seccion)) return "Cursos vinculados al estudiante según sus notas registradas.";
        if ("notas".equals(seccion)) return "Notas académicas registradas para el estudiante.";
        if ("asistencias".equals(seccion)) return "Historial de asistencias registradas para el estudiante.";
        if ("mensajes".equals(seccion)) return "Mensajes enviados o recibidos por la cuenta actual.";
        if ("justificaciones".equals(seccion)) return "Justificaciones de inasistencia registradas para el estudiante.";

        return "Información principal vinculada a la cuenta actual.";
    }
}