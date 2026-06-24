package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Asistencia;
import com.cibertec.sistematutorias.model.Aula;
import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.service.AsistenciaService;
import com.cibertec.sistematutorias.service.AulaService;
import com.cibertec.sistematutorias.service.EstudianteService;

@Controller
@RequestMapping("/asistencias")
@SuppressWarnings("null")
public class AsistenciaController {

    private final AsistenciaService asistenciaService;
    private final EstudianteService estudianteService;
    private final AulaService aulaService;

    public AsistenciaController(AsistenciaService asistenciaService,
                                EstudianteService estudianteService,
                                AulaService aulaService) {
        this.asistenciaService = asistenciaService;
        this.estudianteService = estudianteService;
        this.aulaService = aulaService;
    }

    @GetMapping
    public String listarAsistencias(Model model) {
        model.addAttribute("listaAsistencias", asistenciaService.listarTodos());
        return "asistencia/listar";
    }

    @GetMapping("/nuevo")
    public String nuevaAsistencia(Model model) {
        Asistencia asistencia = new Asistencia();
        asistencia.setEstudiante(new Estudiante());
        asistencia.setAula(new Aula());

        model.addAttribute("asistencia", asistencia);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaAulas", aulaService.listarTodos());

        return "asistencia/formulario";
    }

    @PostMapping("/guardar")
    public String guardarAsistencia(@ModelAttribute("asistencia") Asistencia asistencia) {
        asistenciaService.guardar(asistencia);
        return "redirect:/asistencias";
    }

    @GetMapping("/editar/{id}")
    public String editarAsistencia(@PathVariable Integer id, Model model) {
        Asistencia asistencia = asistenciaService.buscarPorId(id);

        if (asistencia == null) {
            return "redirect:/asistencias";
        }

        if (asistencia.getEstudiante() == null) {
            asistencia.setEstudiante(new Estudiante());
        }

        if (asistencia.getAula() == null) {
            asistencia.setAula(new Aula());
        }

        model.addAttribute("asistencia", asistencia);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaAulas", aulaService.listarTodos());

        return "asistencia/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAsistencia(@PathVariable Integer id) {
        asistenciaService.eliminar(id);
        return "redirect:/asistencias";
    }
}