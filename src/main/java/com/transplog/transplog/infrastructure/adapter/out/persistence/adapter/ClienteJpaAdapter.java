package com.transplog.transplog.infrastructure.adapter.out.persistence.adapter;

import org.springframework.stereotype.Component;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.domain.port.out.ClienteRepositoryPort;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import com.transplog.transplog.infrastructure.adapter.out.persistence.mapper.ClientePersistenceMapper;
import com.transplog.transplog.infrastructure.adapter.out.persistence.repository.SpringDataClienteRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ClienteJpaAdapter implements ClienteRepositoryPort {

    private final SpringDataClienteRepository jpaRepository;
    private final ClientePersistenceMapper mapper;


    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity clienteEntity = mapper.toEntity(cliente);
        ClienteEntity clienteRegistrado = jpaRepository.save(clienteEntity);
        return mapper.toDomain(clienteRegistrado);
    }
}
