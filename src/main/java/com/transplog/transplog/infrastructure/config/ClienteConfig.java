package com.transplog.transplog.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.transplog.transplog.domain.port.out.ClienteRepositoryPort;
import com.transplog.transplog.domain.service.ClienteService;

@Configuration
public class ClienteConfig {

    @Bean
    ClienteService clienteService(ClienteRepositoryPort clienteRepositoryPort){
        return new ClienteService(clienteRepositoryPort);
    }
}
