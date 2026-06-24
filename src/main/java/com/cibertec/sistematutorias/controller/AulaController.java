package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Aula;
import com.cibertec.sistematutorias.service.AulaService;

@Controller
@RequestMapping("/aulas")
@SuppressWarnings("null")
public class AulaController {

    private final AulaService aulaService;

    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

    @GetMapping
    public String listarAulas(Model model) {
        model.addAttribute("listaAulas", aulaService.listarTodos());
        return "aula/listar";
    }

    @GetMapping("/nuevo")
    public String nuevoAula(Model model) {
        model.addAttribute("aula", new Aula());
        return "aula/formulario";
    }

    @PostMapping("/guardar")
    public String guardarAula(@ModelAttribute("aula") Aula aula) {
        aulaService.guardar(aula);
        return "redirect:/aulas";
    }

    @GetMapping("/editar/{id}")
    public String editarAula(@PathVariable Integer id, Model model) {
        Aula aula = aulaService.buscarPorId(id);

        if (aula == null) {
            return "redirect:/aulas";
        }

        model.addAttribute("aula", aula);
        return "aula/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAula(@PathVariable Integer id) {
        aulaService.eliminar(id);
        return "redirect:/aulas";
    }
}