package com.transplog.transplog.infrastructure.adapter.out.persistence.adapter;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import com.transplog.transplog.domain.port.out.PasswordHasherPort;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BCryptPasswordHasherAdapter implements PasswordHasherPort  {

    private final PasswordEncoder passwordEncoder;

    @Override
    public String encriptar(String contrasena) {
        return passwordEncoder.encode(contrasena);
    }
    
}
