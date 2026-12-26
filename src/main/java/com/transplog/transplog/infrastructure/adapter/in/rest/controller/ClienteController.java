package com.transplog.transplog.infrastructure.adapter.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.domain.port.in.cliente.CreateClienteUseCase;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteResponse;
import com.transplog.transplog.infrastructure.adapter.in.rest.mapper.ClienteRestMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ClienteController {

    private final CreateClienteUseCase createClienteUseCase;
    private final ClienteRestMapper mapper;

    @PostMapping("/v1/clientes")
    public ResponseEntity<ClienteResponse> registrar(@Valid @RequestBody ClienteRequest request){
        Cliente cliente = mapper.toDomain(request);
        Cliente clienteRegistrado =  createClienteUseCase.registrarCliente(cliente);
        ClienteResponse response = mapper.toResponse(clienteRegistrado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
