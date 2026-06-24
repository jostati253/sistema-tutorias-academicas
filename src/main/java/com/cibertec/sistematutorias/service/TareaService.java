package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Tarea;
import com.cibertec.sistematutorias.repository.TareaRepository;

@Service
@SuppressWarnings("null")
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> listarTodos() {
        return tareaRepository.findAll();
    }

    public Tarea guardar(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @Nullable
    public Tarea buscarPorId(Integer id) {
        return tareaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        tareaRepository.deleteById(id);
    }

    public long contar() {
        return tareaRepository.count();
    }
}