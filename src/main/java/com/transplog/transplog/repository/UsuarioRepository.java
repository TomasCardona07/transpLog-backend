package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
    
}
