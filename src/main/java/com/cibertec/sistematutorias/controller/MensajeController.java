package com.cibertec.sistematutorias.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Mensaje;
import com.cibertec.sistematutorias.model.Usuario;
import com.cibertec.sistematutorias.service.MensajeService;
import com.cibertec.sistematutorias.service.UsuarioService;

@Controller
@RequestMapping("/mensajes")
@SuppressWarnings("null")
public class MensajeController {

    private final MensajeService mensajeService;
    private final UsuarioService usuarioService;

    public MensajeController(MensajeService mensajeService, UsuarioService usuarioService) {
        this.mensajeService = mensajeService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listarMensajes(Model model) {
        model.addAttribute("listaMensajes", mensajeService.listarTodos());
        return "mensaje/listar";
    }

    @GetMapping("/nuevo")
    public String nuevoMensaje(Model model) {
        Mensaje mensaje = new Mensaje();
        mensaje.setEmisor(new Usuario());
        mensaje.setReceptor(new Usuario());
        mensaje.setFecha_envio(LocalDate.now());
        mensaje.setEstado_mensaje("No leído");
        mensaje.setEstado("Activo");

        model.addAttribute("mensaje", mensaje);
        model.addAttribute("listaUsuarios", usuarioService.listarTodos());

        return "mensaje/formulario";
    }

    @PostMapping("/guardar")
    public String guardarMensaje(@ModelAttribute("mensaje") Mensaje mensaje) {
        mensajeService.guardar(mensaje);
        return "redirect:/mensajes";
    }

    @GetMapping("/editar/{id}")
    public String editarMensaje(@PathVariable Integer id, Model model) {
        Mensaje mensaje = mensajeService.buscarPorId(id);

        if (mensaje == null) {
            return "redirect:/mensajes";
        }

        if (mensaje.getEmisor() == null) {
            mensaje.setEmisor(new Usuario());
        }

        if (mensaje.getReceptor() == null) {
            mensaje.setReceptor(new Usuario());
        }

        model.addAttribute("mensaje", mensaje);
        model.addAttribute("listaUsuarios", usuarioService.listarTodos());

        return "mensaje/formulario";
    }

    @GetMapping("/ver/{id}")
    public String verMensaje(@PathVariable Integer id, Model model) {
        Mensaje mensaje = mensajeService.buscarPorId(id);

        if (mensaje == null) {
            return "redirect:/mensajes";
        }

        mensaje.setEstado_mensaje("Leído");
        mensajeService.guardar(mensaje);

        model.addAttribute("mensaje", mensaje);
        return "mensaje/detalle";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarMensaje(@PathVariable Integer id) {
        mensajeService.eliminar(id);
        return "redirect:/mensajes";
    }
}