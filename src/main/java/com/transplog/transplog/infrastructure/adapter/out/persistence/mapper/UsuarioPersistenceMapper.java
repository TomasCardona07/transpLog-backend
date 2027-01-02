package com.transplog.transplog.infrastructure.adapter.out.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.transplog.transplog.domain.model.Usuario;
import com.transplog.transplog.infrastructure.adapter.out.persistence.entity.UsuarioEntity;

@Mapper(componentModel = "spring")
public interface  UsuarioPersistenceMapper {
     
    @Mapping(target = "rol", ignore = true)
    UsuarioEntity toEntity(Usuario usuario);

    @Mapping(source = "rol.nombre", target = "rol")
    Usuario toDomain(UsuarioEntity usuarioEntity);
}
