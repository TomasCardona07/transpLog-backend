package com.transplog.transplog.domain.port.out;

import com.transplog.transplog.domain.model.Cliente;

public interface ClienteRepositoryPort {
    
    Cliente save(Cliente cliente);
}
