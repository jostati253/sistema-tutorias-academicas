package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Tutor;
import com.cibertec.sistematutorias.repository.TutorRepository;

@Service
@SuppressWarnings("null")
public class TutorService {

    private final TutorRepository tutorRepository;

    public TutorService(TutorRepository tutorRepository) {
        this.tutorRepository = tutorRepository;
    }

    public List<Tutor> listarTodos() {
        return tutorRepository.findAll();
    }

    public Tutor guardar(Tutor tutor) {
        return tutorRepository.save(tutor);
    }

    @Nullable
    public Tutor buscarPorId(Integer id) {
        return tutorRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        tutorRepository.deleteById(id);
    }

    public long contar() {
        return tutorRepository.count();
    }
}