package com.cibertec.sistematutorias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Justificacion;

@Repository
public interface JustificacionRepository extends JpaRepository<Justificacion, Integer> {

    @Query("""
           SELECT j
           FROM Justificacion j
           WHERE j.estudiante.id_estudiante = :idEstudiante
           ORDER BY j.fecha_solicitud DESC
           """)
    List<Justificacion> listarPorEstudiante(Integer idEstudiante);
}