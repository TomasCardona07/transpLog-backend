package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Gasto;

public interface GastoRepository extends JpaRepository<Gasto,Long> {
    
}
