package com.transplog.transplog.infrastructure.adapter.in.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteResponse;

@Mapper(componentModel = "spring")
public interface ClienteRestMapper {

    @Mapping(target = "id", ignore = true)
    Cliente toDomain(ClienteRequest clienteRequest);

    ClienteResponse toResponse(Cliente cliente);
}