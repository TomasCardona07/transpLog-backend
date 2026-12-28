package com.transplog.transplog.infrastructure.adapter.in.rest.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteResponse;

@Mapper(componentModel = "spring")
public interface ClienteRestMapper {


    @Mapping(target = "id", ignore = true)
    Cliente toDomainForCreate(ClienteRequest clienteRequest);

    @Mapping(target = "id", source = "id")
    Cliente toDomainForUpdate(Integer id,ClienteRequest clienteRequest);//permite recibir id para actualizar

    ClienteResponse toResponse(Cliente cliente);
    
    List<ClienteResponse> toResponseList(List<Cliente> clientes);

}
