package com.transplog.transplog.domain.service;

import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.domain.port.in.cliente.CreateClienteUseCase;
import com.transplog.transplog.domain.port.out.ClienteRepositoryPort;

public class ClienteService implements CreateClienteUseCase {

    private final ClienteRepositoryPort clienteRepositoryPort;

    public ClienteService(ClienteRepositoryPort clienteRepositoryPort){
        this.clienteRepositoryPort = clienteRepositoryPort;
    }

    @Override
    public Cliente registrarCliente(Cliente cliente) {
        return clienteRepositoryPort.save(cliente);
    }
    
}
