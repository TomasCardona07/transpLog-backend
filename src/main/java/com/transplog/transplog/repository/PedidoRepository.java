package com.transplog.transplog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido,Long> {
    
}
