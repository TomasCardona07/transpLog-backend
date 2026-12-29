package com.transplog.transplog.infrastructure.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.transplog.transplog.domain.enums.EstadoVehiculo;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.VehiculoEntity;

public interface SpringDataVehiculoRepository extends JpaRepository<VehiculoEntity,Integer> {
    List<VehiculoEntity> findByEstadoAndActivoTrue(EstadoVehiculo estado);

    Optional<VehiculoEntity> findByIdAndActivoTrue(Integer id);
}
