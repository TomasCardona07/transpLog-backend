package com.transplog.transplog.infrastructure.adapter.out.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.transplog.transplog.domain.enums.EstadoVehiculo;
import com.transplog.transplog.domain.model.Vehiculo;
import com.transplog.transplog.domain.port.out.VehiculoRepositoryPort;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.VehiculoEntity;
import com.transplog.transplog.infrastructure.adapter.out.persistence.mapper.VehiculoPersistenceMapperImpl;
import com.transplog.transplog.infrastructure.adapter.out.persistence.repository.SpringDataClienteRepository;
import com.transplog.transplog.infrastructure.adapter.out.persistence.repository.SpringDataVehiculoRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class VehiculoJpaAdapter implements VehiculoRepositoryPort {
    
    private final SpringDataVehiculoRepository repository;
    private final VehiculoPersistenceMapperImpl mapper;

    @Override
    public Vehiculo save(Vehiculo vehiculo) {
        VehiculoEntity entity = mapper.toEntity(vehiculo);
        VehiculoEntity vehiculoRegistrado = repository.save(entity);
        return mapper.toDomain(vehiculoRegistrado);
    }

    @Override
    public Optional<Vehiculo> findById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<Vehiculo> findByEstado(EstadoVehiculo estado) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByEstado'");
    }
}
