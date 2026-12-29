package com.transplog.transplog.infrastructure.adapter.in.rest.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.transplog.transplog.domain.model.Vehiculo;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.vehiculo.VehiculoRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.vehiculo.VehiculoResponse;

@Mapper(componentModel = "spring")
public interface VehiculoRestMapper {

    //se ignoran los estados porque no se reciben en el DTO
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "activo", ignore = true)
    Vehiculo toDomainForCreate(VehiculoRequest vehiculoRequest);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "activo", ignore = true)
    Vehiculo toDomainForUpdate(Integer id,VehiculoRequest vehiculoRequest);//permite recibir id para actualizar

    VehiculoResponse toResponse(Vehiculo vehiculo);
    
    List<VehiculoResponse> toResponseList(List<Vehiculo> vehiculos);

}
