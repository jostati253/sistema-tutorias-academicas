package com.cibertec.sistematutorias.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.cibertec.sistematutorias.model.Usuario;
import com.cibertec.sistematutorias.repository.UsuarioRepository;

@Service
@SuppressWarnings("null")
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public List<Usuario> listarReceptoresPortal() {
        return usuarioRepository.listarReceptoresPortal();
    }

    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Nullable
    public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        usuarioRepository.deleteById(id);
    }

    public long contar() {
        return usuarioRepository.count();
    }

    @Nullable
    public Usuario validarLogin(String usuario, String clave) {
        return usuarioRepository.findByNombreUsuarioAndClaveAndEstado(usuario, clave, "Activo");
    }
}