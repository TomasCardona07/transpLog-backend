package com.transplog.transplog.infrastructure.adapter.in.rest.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.transplog.transplog.domain.model.Vehiculo;
import com.transplog.transplog.domain.port.in.vehiculo.VehiculoUseCase;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.vehiculo.VehiculoRequest;
import com.transplog.transplog.infrastructure.adapter.in.rest.dto.vehiculo.VehiculoResponse;
import com.transplog.transplog.infrastructure.adapter.in.rest.mapper.VehiculoRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;




@RestController
@RequestMapping("/api/v1/vehiculos")
@RequiredArgsConstructor
public class VehiculoController {

    private final VehiculoUseCase vehiculoUseCase;
    private final VehiculoRestMapper mapper;


    @PostMapping
    public ResponseEntity<VehiculoResponse> registrar(@Valid @RequestBody VehiculoRequest request) {
        Vehiculo vehiculo = mapper.toDomainForCreate(request);
        Vehiculo vehiculoRegistrado = vehiculoUseCase.registarVehiculo(vehiculo);
        VehiculoResponse response = mapper.toResponse(vehiculoRegistrado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<VehiculoResponse>> listarVehiculos() {
        List<Vehiculo> vehiculos = vehiculoUseCase.listarVehiculosDisponbles();
        List<VehiculoResponse> response = mapper.toResponseList(vehiculos);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehiculoResponse> actualizar(@PathVariable Integer id, @RequestBody VehiculoRequest request) {
        Vehiculo vehiculo = mapper.toDomainForUpdate(id,request);
        Vehiculo vehiculoActualizado = vehiculoUseCase.registarVehiculo(vehiculo);
        VehiculoResponse response = mapper.toResponse(vehiculoActualizado);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarVehiculo(@PathVariable Integer id){
        vehiculoUseCase.desactivarVehiculo(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/mantenimiento")
    public ResponseEntity<VehiculoResponse> enviarAMantenimiento(@PathVariable Integer id) {
        Vehiculo vehiculo = vehiculoUseCase.enviarAMantenimiento(id);
        VehiculoResponse response = mapper.toResponse(vehiculo);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/disponible")
    public ResponseEntity<VehiculoResponse> marcarComoDisponible(@PathVariable Integer id) {
        Vehiculo vehiculo = vehiculoUseCase.marcarComoDisponible(id);
        VehiculoResponse response = mapper.toResponse(vehiculo);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    
}
