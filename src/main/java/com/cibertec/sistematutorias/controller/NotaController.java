package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Curso;
import com.cibertec.sistematutorias.model.Docente;
import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.model.Nota;
import com.cibertec.sistematutorias.service.CursoService;
import com.cibertec.sistematutorias.service.DocenteService;
import com.cibertec.sistematutorias.service.EstudianteService;
import com.cibertec.sistematutorias.service.NotaService;

@Controller
@RequestMapping("/notas")
@SuppressWarnings("null")
public class NotaController {

    private final NotaService notaService;
    private final EstudianteService estudianteService;
    private final CursoService cursoService;
    private final DocenteService docenteService;

    public NotaController(NotaService notaService,
                          EstudianteService estudianteService,
                          CursoService cursoService,
                          DocenteService docenteService) {
        this.notaService = notaService;
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
        this.docenteService = docenteService;
    }

    @GetMapping
    public String listarNotas(Model model) {
        model.addAttribute("listaNotas", notaService.listarTodos());
        return "nota/listar";
    }

    @GetMapping("/nuevo")
    public String nuevaNota(Model model) {
        Nota nota = new Nota();
        nota.setEstudiante(new Estudiante());
        nota.setCurso(new Curso());
        nota.setDocente(new Docente());

        model.addAttribute("nota", nota);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaCursos", cursoService.listarTodos());
        model.addAttribute("listaDocentes", docenteService.listarTodos());

        return "nota/formulario";
    }

    @PostMapping("/guardar")
    public String guardarNota(@ModelAttribute("nota") Nota nota) {
        notaService.guardar(nota);
        return "redirect:/notas";
    }

    @GetMapping("/editar/{id}")
    public String editarNota(@PathVariable Integer id, Model model) {
        Nota nota = notaService.buscarPorId(id);

        if (nota == null) {
            return "redirect:/notas";
        }

        if (nota.getEstudiante() == null) {
            nota.setEstudiante(new Estudiante());
        }

        if (nota.getCurso() == null) {
            nota.setCurso(new Curso());
        }

        if (nota.getDocente() == null) {
            nota.setDocente(new Docente());
        }

        model.addAttribute("nota", nota);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaCursos", cursoService.listarTodos());
        model.addAttribute("listaDocentes", docenteService.listarTodos());

        return "nota/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarNota(@PathVariable Integer id) {
        notaService.eliminar(id);
        return "redirect:/notas";
    }
}