package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.SesionTutoria;
import com.cibertec.sistematutorias.repository.SesionTutoriaRepository;

@Service
@SuppressWarnings("null")
public class SesionTutoriaService {

    private final SesionTutoriaRepository sesionTutoriaRepository;

    public SesionTutoriaService(SesionTutoriaRepository sesionTutoriaRepository) {
        this.sesionTutoriaRepository = sesionTutoriaRepository;
    }

    public List<SesionTutoria> listarTodos() {
        return sesionTutoriaRepository.findAll();
    }

    public List<SesionTutoria> listarHistorialGeneral() {
        return sesionTutoriaRepository.listarHistorialGeneral();
    }

    public List<SesionTutoria> listarPorEstudiante(Integer idEstudiante) {
        return sesionTutoriaRepository.listarPorEstudiante(idEstudiante);
    }

    public List<SesionTutoria> listarPorTutor(Integer idTutor) {
        return sesionTutoriaRepository.listarPorTutor(idTutor);
    }

    public List<SesionTutoria> listarPorAsistencia(String asistencia) {
        return sesionTutoriaRepository.listarPorAsistencia(asistencia);
    }

    public SesionTutoria guardar(SesionTutoria sesionTutoria) {
        return sesionTutoriaRepository.save(sesionTutoria);
    }

    @Nullable
    public SesionTutoria buscarPorId(Integer id) {
        return sesionTutoriaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        sesionTutoriaRepository.deleteById(id);
    }

    public long contar() {
        return sesionTutoriaRepository.count();
    }
}