package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Matricula;
import com.cibertec.sistematutorias.repository.MatriculaRepository;

@Service
@SuppressWarnings("null")
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;

    public MatriculaService(MatriculaRepository matriculaRepository) {
        this.matriculaRepository = matriculaRepository;
    }

    public List<Matricula> listarTodos() {
        return matriculaRepository.findAll();
    }

    public Matricula guardar(Matricula matricula) {
        return matriculaRepository.save(matricula);
    }

    @Nullable
    public Matricula buscarPorId(Integer id) {
        return matriculaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        matriculaRepository.deleteById(id);
    }

    public long contar() {
        return matriculaRepository.count();
    }
}