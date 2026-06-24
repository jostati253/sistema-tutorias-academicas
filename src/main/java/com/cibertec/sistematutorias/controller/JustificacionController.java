package com.cibertec.sistematutorias.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.model.Justificacion;
import com.cibertec.sistematutorias.model.Usuario;
import com.cibertec.sistematutorias.service.EstudianteService;
import com.cibertec.sistematutorias.service.JustificacionService;
import com.cibertec.sistematutorias.service.UsuarioService;

@Controller
@RequestMapping("/justificaciones")
@SuppressWarnings("null")
public class JustificacionController {

    private final JustificacionService justificacionService;
    private final EstudianteService estudianteService;
    private final UsuarioService usuarioService;

    public JustificacionController(JustificacionService justificacionService,
                                   EstudianteService estudianteService,
                                   UsuarioService usuarioService) {
        this.justificacionService = justificacionService;
        this.estudianteService = estudianteService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listarJustificaciones(Model model) {
        model.addAttribute("listaJustificaciones", justificacionService.listarTodos());
        return "justificacion/listar";
    }

    @GetMapping("/nuevo")
    public String nuevaJustificacion(Model model) {
        Justificacion justificacion = new Justificacion();
        justificacion.setEstudiante(new Estudiante());
        justificacion.setSolicitante(new Usuario());
        justificacion.setRevisor(new Usuario());
        justificacion.setFecha_solicitud(LocalDate.now());
        justificacion.setEstado_justificacion("Pendiente");
        justificacion.setEstado("Activo");

        model.addAttribute("justificacion", justificacion);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaUsuarios", usuarioService.listarTodos());

        return "justificacion/formulario";
    }

    @PostMapping("/guardar")
    public String guardarJustificacion(@ModelAttribute("justificacion") Justificacion justificacion) {
        justificacionService.guardar(justificacion);
        return "redirect:/justificaciones";
    }

    @GetMapping("/editar/{id}")
    public String editarJustificacion(@PathVariable Integer id, Model model) {
        Justificacion justificacion = justificacionService.buscarPorId(id);

        if (justificacion == null) {
            return "redirect:/justificaciones";
        }

        if (justificacion.getEstudiante() == null) {
            justificacion.setEstudiante(new Estudiante());
        }

        if (justificacion.getSolicitante() == null) {
            justificacion.setSolicitante(new Usuario());
        }

        if (justificacion.getRevisor() == null) {
            justificacion.setRevisor(new Usuario());
        }

        model.addAttribute("justificacion", justificacion);
        model.addAttribute("listaEstudiantes", estudianteService.listarTodos());
        model.addAttribute("listaUsuarios", usuarioService.listarTodos());

        return "justificacion/formulario";
    }

    @GetMapping("/ver/{id}")
    public String verJustificacion(@PathVariable Integer id, Model model) {
        Justificacion justificacion = justificacionService.buscarPorId(id);

        if (justificacion == null) {
            return "redirect:/justificaciones";
        }

        model.addAttribute("justificacion", justificacion);
        return "justificacion/detalle";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarJustificacion(@PathVariable Integer id) {
        justificacionService.eliminar(id);
        return "redirect:/justificaciones";
    }
}