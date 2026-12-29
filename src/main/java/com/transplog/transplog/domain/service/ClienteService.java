package com.transplog.transplog.domain.service;

import java.util.List;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.domain.port.in.cliente.ClienteUseCase;
import com.transplog.transplog.domain.port.out.ClienteRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ClienteService implements ClienteUseCase {

    private final ClienteRepositoryPort clienteRepositoryPort;

    private Cliente buscarClientePorId(Integer id){
        if (id == null) {
            throw new IllegalArgumentException("El ID del cliente es obligatorio");
        }
        return clienteRepositoryPort.findByIdAndActivoTrue(id)
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @Override
    public Cliente registrarCliente(Cliente cliente) {
        cliente.validar();
        cliente.setActivo(true);
        return clienteRepositoryPort.save(cliente);
    }

    @Override
    public Cliente actualizarCliente(Cliente cliente) {
        cliente.validar();
        Cliente clienteEncontrado = buscarClientePorId(cliente.getId());
        clienteEncontrado.setNombre(cliente.getNombre());
        clienteEncontrado.setTelefono(cliente.getTelefono());
        clienteEncontrado.setDireccion(cliente.getDireccion());

        return clienteRepositoryPort.save(clienteEncontrado);
    }

    @Override
    public List<Cliente> listarClientes() {
        return clienteRepositoryPort.findByActivoTrue();
    }

    @Override
    public Cliente desactivarCliente(Integer id) {
        Cliente clienteEncontrado = buscarClientePorId(id);

        clienteEncontrado.setActivo(false);
        return clienteRepositoryPort.save(clienteEncontrado);
    }
    
}
