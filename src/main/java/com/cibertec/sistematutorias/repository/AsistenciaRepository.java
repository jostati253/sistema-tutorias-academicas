package com.cibertec.sistematutorias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Asistencia;

@Repository
public interface AsistenciaRepository extends JpaRepository<Asistencia, Integer> {

    @Query("""
           SELECT a
           FROM Asistencia a
           WHERE a.estudiante.id_estudiante = :idEstudiante
           ORDER BY a.fecha DESC
           """)
    List<Asistencia> listarPorEstudiante(Integer idEstudiante);
}