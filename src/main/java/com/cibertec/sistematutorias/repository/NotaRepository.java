package com.cibertec.sistematutorias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Nota;

@Repository
public interface NotaRepository extends JpaRepository<Nota, Integer> {

    @Query("""
           SELECT n
           FROM Nota n
           WHERE n.estudiante.id_estudiante = :idEstudiante
           ORDER BY n.fecha_registro DESC
           """)
    List<Nota> listarPorEstudiante(Integer idEstudiante);
}