package com.transplog.transplog.infrastructure.adapter.in.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.transplog.transplog.domain.enums.Rol;
import com.transplog.transplog.domain.model.Usuario;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.usuario.UsuarioRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.usuario.UsuarioResponse;


@Mapper(componentModel = "spring")
public interface UsuarioRestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    Usuario toDomain(UsuarioRequest request, Rol rol);

    UsuarioResponse toResponse(Usuario usuario);
}
