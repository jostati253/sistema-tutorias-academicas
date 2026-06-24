package com.cibertec.sistematutorias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Curso;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer> {

    @Query("""
           SELECT DISTINCT n.curso
           FROM Nota n
           WHERE n.estudiante.id_estudiante = :idEstudiante
           AND n.curso IS NOT NULL
           """)
    List<Curso> listarCursosPorEstudiante(Integer idEstudiante);
}