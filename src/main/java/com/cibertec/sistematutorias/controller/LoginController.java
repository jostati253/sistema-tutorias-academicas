package com.cibertec.sistematutorias.controller;

import com.cibertec.sistematutorias.model.Usuario;
import com.cibertec.sistematutorias.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/login")
    public String login(HttpSession session) {
        if (session.getAttribute("rolUsuario") != null) {
            return "redirect:/";
        }

        return "login";
    }

    @PostMapping("/login")
    public String validarLogin(@RequestParam("usuario") String usuario,
                               @RequestParam("clave") String clave,
                               HttpSession session,
                               Model model) {

        Usuario usuarioValidado = usuarioService.validarLogin(usuario.trim(), clave.trim());

        if (usuarioValidado == null) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "login";
        }

        if (!"Activo".equalsIgnoreCase(usuarioValidado.getEstado())) {
            model.addAttribute("error", "El usuario se encuentra inactivo");
            return "login";
        }

        session.setAttribute("idUsuario", usuarioValidado.getId_usuario());
        session.setAttribute("nombreUsuario", usuarioValidado.getNombreUsuario());
        session.setAttribute("rolUsuario", usuarioValidado.getRol().getNombre_rol());

        if (usuarioValidado.getEstudiante() != null) {
            session.setAttribute("idEstudiante", usuarioValidado.getEstudiante().getId_estudiante());
        } else {
            session.removeAttribute("idEstudiante");
        }

        String rol = usuarioValidado.getRol().getNombre_rol();

        if ("Estudiante".equals(rol) || "Padre de Familia".equals(rol)) {
            return "redirect:/mi-portal";
        }

        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}