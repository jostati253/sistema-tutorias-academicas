package com.cibertec.sistematutorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Docente;

@Repository
public interface DocenteRepository extends JpaRepository<Docente, Integer> {

}