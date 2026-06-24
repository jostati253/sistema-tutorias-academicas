package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.model.SesionTutoria;
import com.cibertec.sistematutorias.model.Tutor;
import com.cibertec.sistematutorias.service.EstudianteService;
import com.cibertec.sistematutorias.service.SesionTutoriaService;
import com.cibertec.sistematutorias.service.TutorService;

@Controller
@RequestMapping("/sesiones")
@SuppressWarnings("null")
public class SesionTutoriaController {

    private final SesionTutoriaService sesionTutoriaService;
    private final EstudianteService estudianteService;
    private final TutorService tutorService;

    public SesionTutoriaController(SesionTutoriaService sesionTutoriaService,
                                   EstudianteService estudianteService,
                                   TutorService tutorService) {
        this.sesionTutoriaService = sesionTutoriaService;
        this.estudianteService = estudianteService;
        this.tutorService = tutorService;
    }

    @GetMapping
    public String listarSesiones(Model model) {
        model.addAttribute("listaSesiones", sesionTutoriaService.listarTodos());
        return "sesion/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        SesionTutoria sesion = new SesionTutoria();
        sesion.setEstudiante(new Estudiante());
        sesion.setTutor(new Tutor());

        model.addAttribute("sesion", sesion);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaTutores", tutorService.listarTodos());

        return "sesion/formulario";
    }

    @PostMapping("/guardar")
    public String guardarSesion(@ModelAttribute("sesion") SesionTutoria sesion) {
        sesionTutoriaService.guardar(sesion);
        return "redirect:/sesiones";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        SesionTutoria sesion = sesionTutoriaService.buscarPorId(id);

        if (sesion == null) {
            return "redirect:/sesiones";
        }

        if (sesion.getEstudiante() == null) {
            sesion.setEstudiante(new Estudiante());
        }

        if (sesion.getTutor() == null) {
            sesion.setTutor(new Tutor());
        }

        model.addAttribute("sesion", sesion);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaTutores", tutorService.listarTodos());

        return "sesion/formulario";
    }

    @GetMapping("/ver/{id}")
    public String verDetalleSesion(@PathVariable Integer id, Model model) {
        SesionTutoria sesion = sesionTutoriaService.buscarPorId(id);

        if (sesion == null) {
            return "redirect:/sesiones";
        }

        model.addAttribute("sesion", sesion);
        return "sesion/detalle";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarSesion(@PathVariable Integer id) {
        sesionTutoriaService.eliminar(id);
        return "redirect:/sesiones";
    }

    @GetMapping("/historial")
    public String historialGeneral(Model model) {
        model.addAttribute("listaSesiones", sesionTutoriaService.listarHistorialGeneral());
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaTutores", tutorService.listarTodos());
        model.addAttribute("tituloReporte", "Historial General de Tutorías");
        model.addAttribute("filtroActivo", "general");

        return "sesion/historial";
    }

    @GetMapping("/historial/estudiante")
    public String historialPorEstudiante(@RequestParam("idEstudiante") Integer idEstudiante,
                                         Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);

        model.addAttribute("listaSesiones", sesionTutoriaService.listarPorEstudiante(idEstudiante));
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaTutores", tutorService.listarTodos());
        model.addAttribute("estudianteSeleccionado", estudiante);
        model.addAttribute("idEstudianteSeleccionado", idEstudiante);
        model.addAttribute("tituloReporte", "Historial de Tutorías por Estudiante");
        model.addAttribute("filtroActivo", "estudiante");

        return "sesion/historial";
    }

    @GetMapping("/historial/tutor")
    public String historialPorTutor(@RequestParam("idTutor") Integer idTutor,
                                    Model model) {
        Tutor tutor = tutorService.buscarPorId(idTutor);

        model.addAttribute("listaSesiones", sesionTutoriaService.listarPorTutor(idTutor));
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaTutores", tutorService.listarTodos());
        model.addAttribute("tutorSeleccionado", tutor);
        model.addAttribute("idTutorSeleccionado", idTutor);
        model.addAttribute("tituloReporte", "Historial de Tutorías por Tutor");
        model.addAttribute("filtroActivo", "tutor");

        return "sesion/historial";
    }

    @GetMapping("/historial/asistencia")
    public String historialPorAsistencia(@RequestParam("asistencia") String asistencia,
                                         Model model) {
        model.addAttribute("listaSesiones", sesionTutoriaService.listarPorAsistencia(asistencia));
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaTutores", tutorService.listarTodos());
        model.addAttribute("asistenciaSeleccionada", asistencia);
        model.addAttribute("tituloReporte", "Historial de Tutorías por Asistencia");
        model.addAttribute("filtroActivo", "asistencia");

        return "sesion/historial";
    }
}