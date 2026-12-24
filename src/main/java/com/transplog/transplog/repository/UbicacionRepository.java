package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Ubicacion;

public interface UbicacionRepository extends JpaRepository<Ubicacion,Long> {
    
}
