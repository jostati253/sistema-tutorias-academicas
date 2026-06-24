package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Docente;
import com.cibertec.sistematutorias.service.DocenteService;

@Controller
@RequestMapping("/docentes")
@SuppressWarnings("null")
public class DocenteController {

    private final DocenteService docenteService;

    public DocenteController(DocenteService docenteService) {
        this.docenteService = docenteService;
    }

    @GetMapping
    public String listarDocentes(Model model) {
        model.addAttribute("listaDocentes", docenteService.listarTodos());
        return "docente/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("docente", new Docente());
        return "docente/formulario";
    }

    @PostMapping("/guardar")
    public String guardarDocente(@ModelAttribute("docente") Docente docente) {
        docenteService.guardar(docente);
        return "redirect:/docentes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Docente docente = docenteService.buscarPorId(id);

        if (docente == null) {
            return "redirect:/docentes";
        }

        model.addAttribute("docente", docente);
        return "docente/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarDocente(@PathVariable Integer id) {
        docenteService.eliminar(id);
        return "redirect:/docentes";
    }
}