package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Curso;
import com.cibertec.sistematutorias.repository.CursoRepository;

@Service
@SuppressWarnings("null")
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    public List<Curso> listarPorEstudiante(Integer idEstudiante) {
        return cursoRepository.listarCursosPorEstudiante(idEstudiante);
    }

    public Curso guardar(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Nullable
    public Curso buscarPorId(Integer id) {
        return cursoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        cursoRepository.deleteById(id);
    }

    public long contar() {
        return cursoRepository.count();
    }
}