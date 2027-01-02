package com.transplog.transplog.infrastructure.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.UsuarioEntity;

public interface SpringDataUsuarioRepository extends JpaRepository<UsuarioEntity,Integer> {
    Optional<UsuarioEntity> findByIdAndActivoTrue(Integer id);

    List<UsuarioEntity> findByActivoTrue();

    boolean existsByUsuario(String usuario);
}
