package com.transplog.transplog.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.ParadaEntity;

public interface SpringDataParadaRepository extends JpaRepository<ParadaEntity,Integer> {
    
}
