package com.transplog.transplog.infrastructure.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.ClienteEntity;

public interface SpringDataClienteRepository extends JpaRepository<ClienteEntity,Integer>  {
    List<ClienteEntity> findByActivoTrue();

    Optional<ClienteEntity> findByIdAndActivoTrue(Integer id);
}
