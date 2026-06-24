package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Docente;
import com.cibertec.sistematutorias.repository.DocenteRepository;

@Service
@SuppressWarnings("null")
public class DocenteService {

    private final DocenteRepository docenteRepository;

    public DocenteService(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }

    public List<Docente> listarTodos() {
        return docenteRepository.findAll();
    }

    public Docente guardar(Docente docente) {
        return docenteRepository.save(docente);
    }

    @Nullable
    public Docente buscarPorId(Integer id) {
        return docenteRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        docenteRepository.deleteById(id);
    }

    public long contar() {
        return docenteRepository.count();
    }
}