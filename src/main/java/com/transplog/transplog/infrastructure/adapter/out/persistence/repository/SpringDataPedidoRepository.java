package com.transplog.transplog.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.PedidoEntity;

public interface SpringDataPedidoRepository extends JpaRepository<PedidoEntity,Integer> {
    
}
