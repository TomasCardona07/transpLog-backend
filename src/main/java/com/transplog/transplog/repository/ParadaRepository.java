package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Parada;

public interface ParadaRepository extends JpaRepository<Parada,Long> {
    
}
