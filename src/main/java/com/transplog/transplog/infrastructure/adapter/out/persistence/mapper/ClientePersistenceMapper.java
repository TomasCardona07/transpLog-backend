package com.transplog.transplog.infrastructure.adapter.out.persistence.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.ClienteEntity;

@Mapper(componentModel = "spring")
public interface ClientePersistenceMapper {
    
    Cliente toDomain(ClienteEntity entity);

    ClienteEntity toEntity(Cliente cliente);

    List<Cliente> toDomainList(List<ClienteEntity> entities);
}
