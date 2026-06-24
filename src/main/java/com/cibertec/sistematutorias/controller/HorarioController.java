package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Docente;
import com.cibertec.sistematutorias.model.Horario;
import com.cibertec.sistematutorias.service.DocenteService;
import com.cibertec.sistematutorias.service.HorarioService;

@Controller
@RequestMapping("/horarios")
@SuppressWarnings("null")
public class HorarioController {

    private final HorarioService horarioService;
    private final DocenteService docenteService;

    public HorarioController(HorarioService horarioService, DocenteService docenteService) {
        this.horarioService = horarioService;
        this.docenteService = docenteService;
    }

    @GetMapping
    public String listarHorarios(Model model) {
        model.addAttribute("listaHorarios", horarioService.listarTodos());
        return "horario/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        Horario horario = new Horario();
        horario.setDocente(new Docente());

        model.addAttribute("horario", horario);
        model.addAttribute("listaDocentes", docenteService.listarTodos());

        return "horario/formulario";
    }

    @PostMapping("/guardar")
    public String guardarHorario(@ModelAttribute("horario") Horario horario) {
        horarioService.guardar(horario);
        return "redirect:/horarios";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Horario horario = horarioService.buscarPorId(id);

        if (horario == null) {
            return "redirect:/horarios";
        }

        if (horario.getDocente() == null) {
            horario.setDocente(new Docente());
        }

        model.addAttribute("horario", horario);
        model.addAttribute("listaDocentes", docenteService.listarTodos());

        return "horario/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarHorario(@PathVariable Integer id) {
        horarioService.eliminar(id);
        return "redirect:/horarios";
    }
}