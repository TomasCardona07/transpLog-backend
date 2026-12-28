package com.transplog.transplog.infrastructure.adapter.in.rest.controller;


import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.transplog.transplog.domain.model.Cliente;
import com.transplog.transplog.domain.port.in.cliente.ClienteUseCase;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.cliente.ClienteResponse;
import com.transplog.transplog.infrastructure.adapter.in.rest.mapper.ClienteRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteUseCase clienteUseCase;
    private final ClienteRestMapper mapper;

    @PostMapping
    public ResponseEntity<ClienteResponse> registrar(@Valid @RequestBody ClienteRequest request){
        Cliente cliente = mapper.toDomainForCreate(request);
        Cliente clienteRegistrado = clienteUseCase.registrarCliente(cliente);
        ClienteResponse response = mapper.toResponse(clienteRegistrado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> actualizar(@Valid @PathVariable Integer id, @RequestBody ClienteRequest request) {
        Cliente cliente = mapper.toDomainForUpdate(id,request);
        Cliente clienteActualizado = clienteUseCase.actualizarCliente(cliente);
        ClienteResponse response = mapper.toResponse(clienteActualizado);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping()
    public ResponseEntity<List<ClienteResponse>> listarClientes() {
        List<Cliente> clientes = clienteUseCase.listarClientes();
        List<ClienteResponse> response = mapper.toResponseList(clientes);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarCliente(@PathVariable Integer id){
        clienteUseCase.desactivarCliente(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    
}
