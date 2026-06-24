package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Aula;
import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.model.Matricula;
import com.cibertec.sistematutorias.service.AulaService;
import com.cibertec.sistematutorias.service.EstudianteService;
import com.cibertec.sistematutorias.service.MatriculaService;

@Controller
@RequestMapping("/matriculas")
@SuppressWarnings("null")
public class MatriculaController {

    private final MatriculaService matriculaService;
    private final EstudianteService estudianteService;
    private final AulaService aulaService;

    public MatriculaController(MatriculaService matriculaService,
                               EstudianteService estudianteService,
                               AulaService aulaService) {
        this.matriculaService = matriculaService;
        this.estudianteService = estudianteService;
        this.aulaService = aulaService;
    }

    @GetMapping
    public String listarMatriculas(Model model) {
        model.addAttribute("listaMatriculas", matriculaService.listarTodos());
        return "matricula/listar";
    }

    @GetMapping("/nuevo")
    public String nuevaMatricula(Model model) {
        Matricula matricula = new Matricula();
        matricula.setEstudiante(new Estudiante());
        matricula.setAula(new Aula());

        model.addAttribute("matricula", matricula);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaAulas", aulaService.listarTodos());

        return "matricula/formulario";
    }

    @PostMapping("/guardar")
    public String guardarMatricula(@ModelAttribute("matricula") Matricula matricula) {
        matriculaService.guardar(matricula);
        return "redirect:/matriculas";
    }

    @GetMapping("/editar/{id}")
    public String editarMatricula(@PathVariable Integer id, Model model) {
        Matricula matricula = matriculaService.buscarPorId(id);

        if (matricula == null) {
            return "redirect:/matriculas";
        }

        if (matricula.getEstudiante() == null) {
            matricula.setEstudiante(new Estudiante());
        }

        if (matricula.getAula() == null) {
            matricula.setAula(new Aula());
        }

        model.addAttribute("matricula", matricula);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaAulas", aulaService.listarTodos());

        return "matricula/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarMatricula(@PathVariable Integer id) {
        matriculaService.eliminar(id);
        return "redirect:/matriculas";
    }
}