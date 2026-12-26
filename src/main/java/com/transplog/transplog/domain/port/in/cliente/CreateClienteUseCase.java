package com.transplog.transplog.domain.port.in.cliente;

import com.transplog.transplog.domain.model.Cliente;

public interface CreateClienteUseCase {

    Cliente registrarCliente(Cliente cliente);
}
