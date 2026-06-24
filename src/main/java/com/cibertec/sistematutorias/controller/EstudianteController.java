package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.service.EstudianteService;

@Controller
@RequestMapping("/estudiantes")
@SuppressWarnings("null")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public String listarEstudiantes(Model model) {
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        return "estudiante/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        return "estudiante/formulario";
    }

    @PostMapping("/guardar")
    public String guardarEstudiante(@ModelAttribute("estudiante") Estudiante estudiante) {
        estudianteService.guardar(estudiante);
        return "redirect:/estudiantes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Estudiante estudiante = estudianteService.buscarPorId(id);

        if (estudiante == null) {
            return "redirect:/estudiantes";
        }

        model.addAttribute("estudiante", estudiante);
        return "estudiante/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Integer id) {
        estudianteService.eliminar(id);
        return "redirect:/estudiantes";
    }
}