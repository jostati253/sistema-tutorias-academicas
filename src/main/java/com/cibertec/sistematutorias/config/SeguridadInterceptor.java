package com.cibertec.sistematutorias.config;

import java.text.Normalizer;

import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class SeguridadInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) throws Exception {

        String uri = request.getRequestURI();

        if (uri.equals("/login") || uri.equals("/logout")
                || uri.startsWith("/css/")
                || uri.startsWith("/js/")
                || uri.startsWith("/img/")) {
            return true;
        }

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("rolUsuario") == null) {
            response.sendRedirect("/login");
            return false;
        }

        String rol = normalizarRol(session.getAttribute("rolUsuario").toString());

        if (rol.contains("ADMINISTRADOR") || rol.contains("DIRECTOR") || rol.contains("COORDINADOR")) {
            return true;
        }

        if (rol.contains("TUTOR")) {
            return uri.equals("/")
                    || uri.startsWith("/estudiantes")
                    || uri.startsWith("/sesiones")
                    || uri.startsWith("/asistencias")
                    || uri.startsWith("/justificaciones")
                    || uri.startsWith("/reportes");
        }

        if (rol.contains("DOCENTE")) {
            return uri.equals("/")
                    || uri.startsWith("/cursos")
                    || uri.startsWith("/notas")
                    || uri.startsWith("/tareas")
                    || uri.startsWith("/mensajes")
                    || uri.startsWith("/reportes");
        }

        if (rol.contains("ESTUDIANTE") || rol.contains("PADRE") || rol.contains("CONSULTA")) {
            return uri.equals("/") || uri.startsWith("/reportes");
        }

        response.sendRedirect("/acceso-denegado");
        return false;
    }

    private String normalizarRol(String rol) {
        String texto = Normalizer.normalize(rol, Normalizer.Form.NFD);
        texto = texto.replaceAll("\\p{M}", "");
        return texto.toUpperCase();
    }
}