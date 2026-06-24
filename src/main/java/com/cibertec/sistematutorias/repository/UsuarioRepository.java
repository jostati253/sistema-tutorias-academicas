package com.cibertec.sistematutorias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cibertec.sistematutorias.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Usuario findByNombreUsuarioAndClaveAndEstado(String nombreUsuario, String clave, String estado);

    @Query("""
           SELECT u
           FROM Usuario u
           WHERE u.estado = 'Activo'
           AND u.rol.nombre_rol IN ('Tutor de Aula', 'Docente de Curso', 'Coordinador Académico', 'Administrador')
           ORDER BY u.id_usuario
           """)
    List<Usuario> listarReceptoresPortal();
}