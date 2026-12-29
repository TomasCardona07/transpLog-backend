package com.transplog.transplog.infrastructure.adapter.out.persistence.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import com.transplog.transplog.domain.model.Vehiculo;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.VehiculoEntity;

@Mapper(componentModel = "spring")
public interface VehiculoPersistenceMapper {
    
    Vehiculo toDomain(VehiculoEntity entity);

    VehiculoEntity toEntity(Vehiculo vehiculo);

    List<Vehiculo> toDomainList(List<VehiculoEntity> entities);
}

