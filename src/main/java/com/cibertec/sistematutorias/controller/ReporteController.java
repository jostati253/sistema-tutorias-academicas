package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.service.AsistenciaService;
import com.cibertec.sistematutorias.service.AulaService;
import com.cibertec.sistematutorias.service.CursoService;
import com.cibertec.sistematutorias.service.DocenteService;
import com.cibertec.sistematutorias.service.EstudianteService;
import com.cibertec.sistematutorias.service.HorarioService;
import com.cibertec.sistematutorias.service.JustificacionService;
import com.cibertec.sistematutorias.service.MatriculaService;
import com.cibertec.sistematutorias.service.MensajeService;
import com.cibertec.sistematutorias.service.NotaService;
import com.cibertec.sistematutorias.service.SesionTutoriaService;
import com.cibertec.sistematutorias.service.TareaService;
import com.cibertec.sistematutorias.service.TutorService;

@Controller
@RequestMapping("/reportes")
@SuppressWarnings("null")
public class ReporteController {

    private final EstudianteService estudianteService;
    private final TutorService tutorService;
    private final DocenteService docenteService;
    private final HorarioService horarioService;
    private final SesionTutoriaService sesionTutoriaService;
    private final AulaService aulaService;
    private final CursoService cursoService;
    private final MatriculaService matriculaService;
    private final NotaService notaService;
    private final AsistenciaService asistenciaService;
    private final TareaService tareaService;
    private final MensajeService mensajeService;
    private final JustificacionService justificacionService;

    public ReporteController(EstudianteService estudianteService,
                             TutorService tutorService,
                             DocenteService docenteService,
                             HorarioService horarioService,
                             SesionTutoriaService sesionTutoriaService,
                             AulaService aulaService,
                             CursoService cursoService,
                             MatriculaService matriculaService,
                             NotaService notaService,
                             AsistenciaService asistenciaService,
                             TareaService tareaService,
                             MensajeService mensajeService,
                             JustificacionService justificacionService) {
        this.estudianteService = estudianteService;
        this.tutorService = tutorService;
        this.docenteService = docenteService;
        this.horarioService = horarioService;
        this.sesionTutoriaService = sesionTutoriaService;
        this.aulaService = aulaService;
        this.cursoService = cursoService;
        this.matriculaService = matriculaService;
        this.notaService = notaService;
        this.asistenciaService = asistenciaService;
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
        this.justificacionService = justificacionService;
    }

    @GetMapping
    public String indexReportes(Model model) {
        model.addAttribute("totalEstudiantes", estudianteService.listarTodos().size());
        model.addAttribute("totalTutores", tutorService.contar());
        model.addAttribute("totalDocentes", docenteService.contar());
        model.addAttribute("totalHorarios", horarioService.contar());
        model.addAttribute("totalSesiones", sesionTutoriaService.contar());

        model.addAttribute("totalAulas", aulaService.contar());
        model.addAttribute("totalCursos", cursoService.contar());
        model.addAttribute("totalMatriculas", matriculaService.contar());
        model.addAttribute("totalNotas", notaService.contar());
        model.addAttribute("totalAsistencias", asistenciaService.contar());
        model.addAttribute("totalTareas", tareaService.contar());
        model.addAttribute("totalMensajes", mensajeService.contar());
        model.addAttribute("totalJustificaciones", justificacionService.contar());

        return "reporte/index";
    }

    @GetMapping("/estudiantes")
    public String reporteEstudiantes(Model model) {
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        return "reporte/estudiantes";
    }

    @GetMapping("/tutores")
    public String reporteTutores(Model model) {
        model.addAttribute("listaTutores", tutorService.listarTodos());
        return "reporte/tutores";
    }

    @GetMapping("/docentes")
    public String reporteDocentes(Model model) {
        model.addAttribute("listaDocentes", docenteService.listarTodos());
        return "reporte/docentes";
    }

    @GetMapping("/horarios")
    public String reporteHorarios(Model model) {
        model.addAttribute("listaHorarios", horarioService.listarTodos());
        return "reporte/horarios";
    }

    @GetMapping("/sesiones")
    public String reporteSesiones(Model model) {
        model.addAttribute("listaSesiones", sesionTutoriaService.listarHistorialGeneral());
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("tituloReporte", "Reporte de Tutorías Realizadas");
        model.addAttribute("subtituloReporte", "Listado general de sesiones de tutoría registradas.");
        return "reporte/tutorias";
    }

    @GetMapping("/tutorias")
    public String reporteTutorias(Model model) {
        model.addAttribute("listaSesiones", sesionTutoriaService.listarHistorialGeneral());
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("tituloReporte", "Reporte de Tutorías Realizadas");
        model.addAttribute("subtituloReporte", "Listado general de sesiones de tutoría registradas.");
        return "reporte/tutorias";
    }

    @GetMapping("/tutorias/estudiante")
    public String reporteTutoriasPorEstudiante(@RequestParam("idEstudiante") Integer idEstudiante,
                                               Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);

        model.addAttribute("listaSesiones", sesionTutoriaService.listarPorEstudiante(idEstudiante));
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("estudianteSeleccionado", estudiante);
        model.addAttribute("idEstudianteSeleccionado", idEstudiante);
        model.addAttribute("tituloReporte", "Reporte de Tutorías por Estudiante");
        model.addAttribute("subtituloReporte", "Sesiones de tutoría filtradas por estudiante.");

        return "reporte/tutorias";
    }

    @GetMapping("/aulas")
    public String reporteAulas(Model model) {
        model.addAttribute("listaAulas", aulaService.listarTodos());
        return "reporte/aulas";
    }

    @GetMapping("/cursos")
    public String reporteCursos(Model model) {
        model.addAttribute("listaCursos", cursoService.listarTodos());
        return "reporte/cursos";
    }

    @GetMapping("/matriculas")
    public String reporteMatriculas(Model model) {
        model.addAttribute("listaMatriculas", matriculaService.listarTodos());
        return "reporte/matriculas";
    }

    @GetMapping("/notas")
    public String reporteNotas(Model model) {
        model.addAttribute("listaNotas", notaService.listarTodos());
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("tituloReporte", "Reporte de Notas");
        model.addAttribute("subtituloReporte", "Listado general de notas académicas registradas.");
        return "reporte/notas";
    }

    @GetMapping("/notas/estudiante")
    public String reporteNotasPorEstudiante(@RequestParam("idEstudiante") Integer idEstudiante,
                                            Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);

        model.addAttribute("listaNotas", notaService.listarPorEstudiante(idEstudiante));
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("estudianteSeleccionado", estudiante);
        model.addAttribute("idEstudianteSeleccionado", idEstudiante);
        model.addAttribute("tituloReporte", "Reporte de Notas por Estudiante");
        model.addAttribute("subtituloReporte", "Notas académicas filtradas por estudiante.");

        return "reporte/notas";
    }

    @GetMapping("/asistencias")
    public String reporteAsistencias(Model model) {
        model.addAttribute("listaAsistencias", asistenciaService.listarTodos());
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("tituloReporte", "Reporte de Asistencias");
        model.addAttribute("subtituloReporte", "Listado general de asistencias registradas.");
        return "reporte/asistencias";
    }

    @GetMapping("/asistencias/estudiante")
    public String reporteAsistenciasPorEstudiante(@RequestParam("idEstudiante") Integer idEstudiante,
                                                  Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);

        model.addAttribute("listaAsistencias", asistenciaService.listarPorEstudiante(idEstudiante));
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("estudianteSeleccionado", estudiante);
        model.addAttribute("idEstudianteSeleccionado", idEstudiante);
        model.addAttribute("tituloReporte", "Reporte de Asistencia por Estudiante");
        model.addAttribute("subtituloReporte", "Asistencias filtradas por estudiante.");

        return "reporte/asistencias";
    }

    @GetMapping("/tareas")
    public String reporteTareas(Model model) {
        model.addAttribute("listaTareas", tareaService.listarTodos());
        return "reporte/tareas";
    }

    @GetMapping("/mensajes")
    public String reporteMensajes(Model model) {
        model.addAttribute("listaMensajes", mensajeService.listarTodos());
        return "reporte/mensajes";
    }

    @GetMapping("/justificaciones")
    public String reporteJustificaciones(Model model) {
        model.addAttribute("listaJustificaciones", justificacionService.listarTodos());
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("tituloReporte", "Reporte de Justificaciones");
        model.addAttribute("subtituloReporte", "Listado general de justificaciones registradas.");
        return "reporte/justificaciones";
    }

    @GetMapping("/justificaciones/estudiante")
    public String reporteJustificacionesPorEstudiante(@RequestParam("idEstudiante") Integer idEstudiante,
                                                      Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);

        model.addAttribute("listaJustificaciones", justificacionService.listarPorEstudiante(idEstudiante));
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("estudianteSeleccionado", estudiante);
        model.addAttribute("idEstudianteSeleccionado", idEstudiante);
        model.addAttribute("tituloReporte", "Reporte de Justificaciones por Estudiante");
        model.addAttribute("subtituloReporte", "Justificaciones filtradas por estudiante.");

        return "reporte/justificaciones";
    }
}