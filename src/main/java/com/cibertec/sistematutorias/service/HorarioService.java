package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Horario;
import com.cibertec.sistematutorias.repository.HorarioRepository;

@Service
@SuppressWarnings("null")
public class HorarioService {

    private final HorarioRepository horarioRepository;

    public HorarioService(HorarioRepository horarioRepository) {
        this.horarioRepository = horarioRepository;
    }

    public List<Horario> listarTodos() {
        return horarioRepository.findAll();
    }

    public Horario guardar(Horario horario) {
        return horarioRepository.save(horario);
    }

    @Nullable
    public Horario buscarPorId(Integer id) {
        return horarioRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        horarioRepository.deleteById(id);
    }

    public long contar() {
        return horarioRepository.count();
    }
}