package com.cibertec.sistematutorias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Mensaje;

@Repository
public interface MensajeRepository extends JpaRepository<Mensaje, Integer> {

    @Query("""
           SELECT m
           FROM Mensaje m
           WHERE m.emisor.id_usuario = :idUsuario
           OR m.receptor.id_usuario = :idUsuario
           ORDER BY m.fecha_envio DESC
           """)
    List<Mensaje> listarPorUsuario(Integer idUsuario);
}