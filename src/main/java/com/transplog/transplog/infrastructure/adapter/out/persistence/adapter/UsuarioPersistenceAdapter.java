package com.transplog.transplog.infrastructure.adapter.out.persistence.adapter;

import org.springframework.stereotype.Component;
import com.transplog.transplog.domain.model.Usuario;
import com.transplog.transplog.domain.port.out.UsuarioRepositoryPort;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.RolEntity;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.UsuarioEntity;
import com.transplog.transplog.infrastructure.adapter.out.persistence.mapper.UsuarioPersistenceMapper;
import com.transplog.transplog.infrastructure.adapter.out.persistence.repository.SpringDataRolRepository;
import com.transplog.transplog.infrastructure.adapter.out.persistence.repository.SpringDataUsuarioRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort {

    private final SpringDataRolRepository rolRepository;
    private final SpringDataUsuarioRepository repository;
    private final UsuarioPersistenceMapper mapper;
    
    
    @Override
    public Usuario registrarUsuario(Usuario usuario) {
        RolEntity rol = rolRepository.findByNombre(usuario.getRol().name())
                    .orElseThrow(() -> new IllegalStateException("Rol no existente"));

        UsuarioEntity usuarioEntity = mapper.toEntity(usuario);
        usuarioEntity.setRol(rol);
        UsuarioEntity usuarioRegistrado = repository.save(usuarioEntity);
        return mapper.toDomain(usuarioRegistrado);
    }

    @Override
    public boolean existePorUsuario(String usuario) {
        return repository.existsByUsuario(usuario);
    }

}
