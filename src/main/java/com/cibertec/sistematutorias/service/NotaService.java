package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Nota;
import com.cibertec.sistematutorias.repository.NotaRepository;

@Service
@SuppressWarnings("null")
public class NotaService {

    private final NotaRepository notaRepository;

    public NotaService(NotaRepository notaRepository) {
        this.notaRepository = notaRepository;
    }

    public List<Nota> listarTodos() {
        return notaRepository.findAll();
    }

    public List<Nota> listarPorEstudiante(Integer idEstudiante) {
        return notaRepository.listarPorEstudiante(idEstudiante);
    }

    public Nota guardar(Nota nota) {
        return notaRepository.save(nota);
    }

    @Nullable
    public Nota buscarPorId(Integer id) {
        return notaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        notaRepository.deleteById(id);
    }

    public long contar() {
        return notaRepository.count();
    }
}