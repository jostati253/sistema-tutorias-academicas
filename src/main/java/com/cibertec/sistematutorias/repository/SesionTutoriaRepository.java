package com.cibertec.sistematutorias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.SesionTutoria;

@Repository
public interface SesionTutoriaRepository extends JpaRepository<SesionTutoria, Integer> {

    @Query("""
           SELECT s
           FROM SesionTutoria s
           WHERE s.estudiante.id_estudiante = :idEstudiante
           ORDER BY s.fecha DESC, s.hora DESC
           """)
    List<SesionTutoria> listarPorEstudiante(Integer idEstudiante);

    @Query("""
           SELECT s
           FROM SesionTutoria s
           WHERE s.tutor.id_tutor = :idTutor
           ORDER BY s.fecha DESC, s.hora DESC
           """)
    List<SesionTutoria> listarPorTutor(Integer idTutor);

    @Query("""
           SELECT s
           FROM SesionTutoria s
           ORDER BY s.fecha DESC, s.hora DESC
           """)
    List<SesionTutoria> listarHistorialGeneral();

    @Query("""
           SELECT s
           FROM SesionTutoria s
           WHERE s.asistencia = :asistencia
           ORDER BY s.fecha DESC, s.hora DESC
           """)
    List<SesionTutoria> listarPorAsistencia(String asistencia);
}