package com.transplog.transplog.infrastructure.adapter.in.rest.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.transplog.transplog.domain.enums.Rol;
import com.transplog.transplog.domain.model.Usuario;
import com.transplog.transplog.domain.port.in.usuario.UsuarioUseCase;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.usuario.UsuarioRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.usuario.UsuarioResponse;
import com.transplog.transplog.infrastructure.adapter.in.rest.mapper.UsuarioRestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioUseCase usuarioUseCase;
    private final UsuarioRestMapper mapper;


    @PostMapping("/admin")
    public ResponseEntity<UsuarioResponse> registrarAdmin(@RequestBody UsuarioRequest request) {
        Usuario usuario = mapper.toDomain(request, Rol.ADMIN);
        Usuario usuarioRegistrado = usuarioUseCase.registrarUsuario(usuario);
        UsuarioResponse response = mapper.toResponse(usuarioRegistrado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/despachador")
    public ResponseEntity<UsuarioResponse> registrarDespachador(@RequestBody UsuarioRequest request) {
        Usuario usuario = mapper.toDomain(request, Rol.DESPACHADOR);
        Usuario usuarioRegistrado = usuarioUseCase.registrarUsuario(usuario);
        UsuarioResponse response = mapper.toResponse(usuarioRegistrado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
}
