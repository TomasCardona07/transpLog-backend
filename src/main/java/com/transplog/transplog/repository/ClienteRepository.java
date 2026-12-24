package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente,Long>  {
    
}
