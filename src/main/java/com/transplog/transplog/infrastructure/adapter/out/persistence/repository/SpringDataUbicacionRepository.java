package com.transplog.transplog.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.UbicacionEntity;

public interface SpringDataUbicacionRepository extends JpaRepository<UbicacionEntity,Integer> {
    
}
