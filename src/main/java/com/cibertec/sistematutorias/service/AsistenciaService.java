package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Asistencia;
import com.cibertec.sistematutorias.repository.AsistenciaRepository;

@Service
@SuppressWarnings("null")
public class AsistenciaService {

    private final AsistenciaRepository asistenciaRepository;

    public AsistenciaService(AsistenciaRepository asistenciaRepository) {
        this.asistenciaRepository = asistenciaRepository;
    }

    public List<Asistencia> listarTodos() {
        return asistenciaRepository.findAll();
    }

    public List<Asistencia> listarPorEstudiante(Integer idEstudiante) {
        return asistenciaRepository.listarPorEstudiante(idEstudiante);
    }

    public Asistencia guardar(Asistencia asistencia) {
        return asistenciaRepository.save(asistencia);
    }

    @Nullable
    public Asistencia buscarPorId(Integer id) {
        return asistenciaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        asistenciaRepository.deleteById(id);
    }

    public long contar() {
        return asistenciaRepository.count();
    }
}