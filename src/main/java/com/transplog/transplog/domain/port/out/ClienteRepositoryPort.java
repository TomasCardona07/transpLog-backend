package com.transplog.transplog.domain.port.out;

import java.util.List;
import java.util.Optional;
import com.transplog.transplog.domain.model.Cliente;

public interface ClienteRepositoryPort {
    
    Cliente save(Cliente cliente);

    Optional<Cliente> findByIdAndActivoTrue(Integer id);

    List<Cliente> findByActivoTrue();

}
