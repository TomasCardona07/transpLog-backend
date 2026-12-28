package com.transplog.transplog.domain.port.in.cliente;

import java.util.List;

import com.transplog.transplog.domain.model.Cliente;

public interface ClienteUseCase {

    Cliente registrarCliente(Cliente cliente);

    Cliente actualizarCliente(Cliente cliente);

    List<Cliente> listarClientes();

    Cliente desactivarCliente(Integer id);
}
