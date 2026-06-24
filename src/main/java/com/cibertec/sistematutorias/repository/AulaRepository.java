package com.cibertec.sistematutorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Aula;

@Repository
public interface AulaRepository extends JpaRepository<Aula, Integer> {

}