package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Curso;
import com.cibertec.sistematutorias.model.Docente;
import com.cibertec.sistematutorias.model.Tarea;
import com.cibertec.sistematutorias.service.CursoService;
import com.cibertec.sistematutorias.service.DocenteService;
import com.cibertec.sistematutorias.service.TareaService;

@Controller
@RequestMapping("/tareas")
@SuppressWarnings("null")
public class TareaController {

    private final TareaService tareaService;
    private final CursoService cursoService;
    private final DocenteService docenteService;

    public TareaController(TareaService tareaService,
                           CursoService cursoService,
                           DocenteService docenteService) {
        this.tareaService = tareaService;
        this.cursoService = cursoService;
        this.docenteService = docenteService;
    }

    @GetMapping
    public String listarTareas(Model model) {
        model.addAttribute("listaTareas", tareaService.listarTodos());
        return "tarea/listar";
    }

    @GetMapping("/nuevo")
    public String nuevaTarea(Model model) {
        Tarea tarea = new Tarea();
        tarea.setCurso(new Curso());
        tarea.setDocente(new Docente());

        model.addAttribute("tarea", tarea);
        model.addAttribute("listaCursos", cursoService.listarTodos());
        model.addAttribute("listaDocentes", docenteService.listarTodos());

        return "tarea/formulario";
    }

    @PostMapping("/guardar")
    public String guardarTarea(@ModelAttribute("tarea") Tarea tarea) {
        tareaService.guardar(tarea);
        return "redirect:/tareas";
    }

    @GetMapping("/editar/{id}")
    public String editarTarea(@PathVariable Integer id, Model model) {
        Tarea tarea = tareaService.buscarPorId(id);

        if (tarea == null) {
            return "redirect:/tareas";
        }

        if (tarea.getCurso() == null) {
            tarea.setCurso(new Curso());
        }

        if (tarea.getDocente() == null) {
            tarea.setDocente(new Docente());
        }

        model.addAttribute("tarea", tarea);
        model.addAttribute("listaCursos", cursoService.listarTodos());
        model.addAttribute("listaDocentes", docenteService.listarTodos());

        return "tarea/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarTarea(@PathVariable Integer id) {
        tareaService.eliminar(id);
        return "redirect:/tareas";
    }
}