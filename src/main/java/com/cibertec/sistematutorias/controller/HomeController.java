package com.cibertec.sistematutorias.controller;

import com.cibertec.sistematutorias.service.DocenteService;
import com.cibertec.sistematutorias.service.EstudianteService;
import com.cibertec.sistematutorias.service.HorarioService;
import com.cibertec.sistematutorias.service.SesionTutoriaService;
import com.cibertec.sistematutorias.service.TutorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final EstudianteService estudianteService;
    private final TutorService tutorService;
    private final DocenteService docenteService;
    private final HorarioService horarioService;
    private final SesionTutoriaService sesionTutoriaService;

    public HomeController(EstudianteService estudianteService,
                          TutorService tutorService,
                          DocenteService docenteService,
                          HorarioService horarioService,
                          SesionTutoriaService sesionTutoriaService) {
        this.estudianteService = estudianteService;
        this.tutorService = tutorService;
        this.docenteService = docenteService;
        this.horarioService = horarioService;
        this.sesionTutoriaService = sesionTutoriaService;
    }

    @GetMapping("/")
    public String dashboard(Model model, HttpSession session) {
        String rol = (String) session.getAttribute("rolUsuario");

        if (rol == null) {
            return "redirect:/login";
        }

        if ("Estudiante".equals(rol) || "Padre de Familia".equals(rol)) {
            return "redirect:/mi-portal";
        }

        model.addAttribute("totalEstudiantes", estudianteService.listarTodos().size());
        model.addAttribute("totalTutores", tutorService.contar());
        model.addAttribute("totalDocentes", docenteService.contar());
        model.addAttribute("totalHorarios", horarioService.contar());
        model.addAttribute("totalSesiones", sesionTutoriaService.contar());

        return "dashboard";
    }
}