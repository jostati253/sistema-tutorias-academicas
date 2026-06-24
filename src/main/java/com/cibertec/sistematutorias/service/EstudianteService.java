package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Estudiante;
import com.cibertec.sistematutorias.repository.EstudianteRepository;

@Service
@SuppressWarnings("null")
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Nullable
    public Estudiante buscarPorId(Integer id) {
        return estudianteRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        estudianteRepository.deleteById(id);
    }

    public long contar() {
        return estudianteRepository.count();
    }
}