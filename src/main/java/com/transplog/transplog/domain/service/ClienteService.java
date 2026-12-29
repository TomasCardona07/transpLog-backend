package com.transplog.transplog.domain.service;

import java.util.List;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.domain.port.in.cliente.ClienteUseCase;
import com.transplog.transplog.domain.port.out.ClienteRepositoryPort;

public class ClienteService implements ClienteUseCase {

    private final ClienteRepositoryPort clienteRepositoryPort;

    public ClienteService(ClienteRepositoryPort clienteRepositoryPort){
        this.clienteRepositoryPort = clienteRepositoryPort;
    }

    @Override
    public Cliente registrarCliente(Cliente cliente) {
        cliente.validar();
        cliente.setActivo(true);
        return clienteRepositoryPort.save(cliente);
    }

    @Override
    public Cliente actualizarCliente(Cliente cliente) {
        Cliente clienteEncontrado = clienteRepositoryPort.findById(cliente.getId())
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        clienteEncontrado.setNombre(cliente.getNombre());
        clienteEncontrado.setTelefono(cliente.getTelefono());
        clienteEncontrado.setDireccion(cliente.getDireccion());

        return clienteRepositoryPort.save(clienteEncontrado);
    }

    @Override
    public List<Cliente> listarClientes() {
        return clienteRepositoryPort.findByEstadoTrue();
    }

    @Override
    public Cliente desactivarCliente(Integer id) {
        Cliente clienteEncontrado = clienteRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        clienteEncontrado.setActivo(false);
        return clienteRepositoryPort.save(clienteEncontrado);
    }
    
}
