package com.transplog.transplog.infrastructure.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.transplog.transplog.domain.port.out.PasswordHasherPort;
import com.transplog.transplog.domain.port.out.UsuarioRepositoryPort;
import com.transplog.transplog.domain.service.UsuarioService;

@Configuration
public class UsuarioConfig {
    

    @Bean
    UsuarioService usuarioService(UsuarioRepositoryPort usuarioPort, PasswordHasherPort hasherPort){
        return new UsuarioService(usuarioPort, hasherPort);
    }
}
