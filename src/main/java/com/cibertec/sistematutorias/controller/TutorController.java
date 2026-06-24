package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Tutor;
import com.cibertec.sistematutorias.service.TutorService;

@Controller
@RequestMapping("/tutores")
@SuppressWarnings("null")
public class TutorController {

    private final TutorService tutorService;

    public TutorController(TutorService tutorService) {
        this.tutorService = tutorService;
    }

    @GetMapping
    public String listarTutores(Model model) {
        model.addAttribute("listaTutores", tutorService.listarTodos());
        return "tutor/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("tutor", new Tutor());
        return "tutor/formulario";
    }

    @PostMapping("/guardar")
    public String guardarTutor(@ModelAttribute("tutor") Tutor tutor) {
        tutorService.guardar(tutor);
        return "redirect:/tutores";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Tutor tutor = tutorService.buscarPorId(id);

        if (tutor == null) {
            return "redirect:/tutores";
        }

        model.addAttribute("tutor", tutor);
        return "tutor/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarTutor(@PathVariable Integer id) {
        tutorService.eliminar(id);
        return "redirect:/tutores";
    }
}