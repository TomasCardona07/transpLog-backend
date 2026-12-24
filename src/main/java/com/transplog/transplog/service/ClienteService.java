package com.transplog.transplog.service;

import org.springframework.stereotype.Service;
import com.transplog.transplog.dto.cliente.ClienteDtoRequest;
import com.transplog.transplog.dto.cliente.ClienteDtoResponse;
import com.transplog.transplog.model.Cliente;
import com.transplog.transplog.repository.ClienteRepository;
import jakarta.transaction.Transactional;

@Service
public class ClienteService {
    
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    private ClienteDtoResponse convertirADto(Cliente cliente){
        return new ClienteDtoResponse(
            cliente.getId(),
            cliente.getNombre(),
            cliente.getTelefono(),
            cliente.getDireccion()
        );
    }

    @Transactional
    public ClienteDtoResponse registrarCliente(ClienteDtoRequest request){
        Cliente cliente = Cliente.builder()
                .nombre(request.nombre())
                .direccion(request.direccion())
                .telefono(request.telefono())
                .build();
        Cliente clienteRegistrado = clienteRepository.save(cliente);
        return convertirADto(clienteRegistrado);
    }
}
