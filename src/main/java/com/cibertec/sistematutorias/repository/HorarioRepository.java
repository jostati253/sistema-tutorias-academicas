package com.cibertec.sistematutorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Horario;

@Repository
public interface HorarioRepository extends JpaRepository<Horario, Integer> {

}