package com.transplog.transplog.infrastructure.adapter.out.persistence.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.RolEntity;

public interface SpringDataRolRepository extends JpaRepository<RolEntity,Integer> {

    Optional<RolEntity> findByNombre(String nombre);
    
}
