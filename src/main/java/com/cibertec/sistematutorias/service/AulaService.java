package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Aula;
import com.cibertec.sistematutorias.repository.AulaRepository;

@Service
@SuppressWarnings("null")
public class AulaService {

    private final AulaRepository aulaRepository;

    public AulaService(AulaRepository aulaRepository) {
        this.aulaRepository = aulaRepository;
    }

    public List<Aula> listarTodos() {
        return aulaRepository.findAll();
    }

    public Aula guardar(Aula aula) {
        return aulaRepository.save(aula);
    }

    @Nullable
    public Aula buscarPorId(Integer id) {
        return aulaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        aulaRepository.deleteById(id);
    }

    public long contar() {
        return aulaRepository.count();
    }
}