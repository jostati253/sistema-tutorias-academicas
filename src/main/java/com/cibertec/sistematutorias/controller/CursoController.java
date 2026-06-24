package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Curso;
import com.cibertec.sistematutorias.service.CursoService;

@Controller
@RequestMapping("/cursos")
@SuppressWarnings("null")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("listaCursos", cursoService.listarTodos());
        return "curso/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("curso", new Curso());
        return "curso/formulario";
    }

    @PostMapping("/guardar")
    public String guardarCurso(@ModelAttribute("curso") Curso curso) {
        cursoService.guardar(curso);
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Curso curso = cursoService.buscarPorId(id);

        if (curso == null) {
            return "redirect:/cursos";
        }

        model.addAttribute("curso", curso);
        return "curso/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Integer id) {
        cursoService.eliminar(id);
        return "redirect:/cursos";
    }
}