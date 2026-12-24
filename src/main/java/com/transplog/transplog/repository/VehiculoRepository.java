package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo,Long> {
    
}
