package com.cibertec.sistematutorias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cibertec.sistematutorias.model.Rol;
import com.cibertec.sistematutorias.model.Usuario;
import com.cibertec.sistematutorias.service.RolService;
import com.cibertec.sistematutorias.service.UsuarioService;

@Controller
@RequestMapping("/usuarios")
@SuppressWarnings("null")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final RolService rolService;

    public UsuarioController(UsuarioService usuarioService, RolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("listaUsuarios", usuarioService.listarTodos());
        return "usuario/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        Usuario usuario = new Usuario();
        usuario.setRol(new Rol());

        model.addAttribute("usuario", usuario);
        model.addAttribute("listaRoles", rolService.listarTodos());

        return "usuario/formulario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute("usuario") Usuario usuario) {
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Usuario usuario = usuarioService.buscarPorId(id);

        if (usuario == null) {
            return "redirect:/usuarios";
        }

        if (usuario.getRol() == null) {
            usuario.setRol(new Rol());
        }

        model.addAttribute("usuario", usuario);
        model.addAttribute("listaRoles", rolService.listarTodos());

        return "usuario/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Integer id) {
        usuarioService.eliminar(id);
        return "redirect:/usuarios";
    }
}