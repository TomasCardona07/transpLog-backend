package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Rol;

public interface RolRepository extends JpaRepository<Rol,Long> {
    
}
