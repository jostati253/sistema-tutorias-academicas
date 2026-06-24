package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Mensaje;
import com.cibertec.sistematutorias.repository.MensajeRepository;

@Service
@SuppressWarnings("null")
public class MensajeService {

    private final MensajeRepository mensajeRepository;

    public MensajeService(MensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }

    public List<Mensaje> listarTodos() {
        return mensajeRepository.findAll();
    }

    public List<Mensaje> listarPorUsuario(Integer idUsuario) {
        return mensajeRepository.listarPorUsuario(idUsuario);
    }

    public Mensaje guardar(Mensaje mensaje) {
        return mensajeRepository.save(mensaje);
    }

    @Nullable
    public Mensaje buscarPorId(Integer id) {
        return mensajeRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        mensajeRepository.deleteById(id);
    }

    public long contar() {
        return mensajeRepository.count();
    }
}