package com.transplog.transplog.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.transplog.transplog.domain.port.out.VehiculoRepositoryPort;
import com.transplog.transplog.domain.service.VehiculoService;

@Configuration
public class VehiculoConfig {

    @Bean
    VehiculoService vehiculoService(VehiculoRepositoryPort vehiculoRepositoryPort){
        return new VehiculoService(vehiculoRepositoryPort);
    }
}
