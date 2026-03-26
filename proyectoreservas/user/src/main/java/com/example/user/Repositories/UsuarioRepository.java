package com.example.user.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.user.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

}
