package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Justificacion;
import com.cibertec.sistematutorias.repository.JustificacionRepository;

@Service
@SuppressWarnings("null")
public class JustificacionService {

    private final JustificacionRepository justificacionRepository;

    public JustificacionService(JustificacionRepository justificacionRepository) {
        this.justificacionRepository = justificacionRepository;
    }

    public List<Justificacion> listarTodos() {
        return justificacionRepository.findAll();
    }

    public List<Justificacion> listarPorEstudiante(Integer idEstudiante) {
        return justificacionRepository.listarPorEstudiante(idEstudiante);
    }

    public Justificacion guardar(Justificacion justificacion) {
        return justificacionRepository.save(justificacion);
    }

    @Nullable
    public Justificacion buscarPorId(Integer id) {
        return justificacionRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        justificacionRepository.deleteById(id);
    }

    public long contar() {
        return justificacionRepository.count();
    }
}