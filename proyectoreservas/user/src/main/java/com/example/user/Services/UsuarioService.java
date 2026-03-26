package com.example.user.Services;

import java.util.List;

import com.example.user.model.Usuario;

public interface UsuarioService {
    List<Usuario> listarUsuarios();

    Usuario obtenerPorId(Long id);

    Usuario guardarUsuario(Usuario usuario);

    void eliminarUsuario(Long id);
}
