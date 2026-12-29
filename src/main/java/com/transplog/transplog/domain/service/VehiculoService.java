package com.transplog.transplog.domain.service;

import java.util.List;
import com.transplog.transplog.domain.enums.EstadoVehiculo;
import com.transplog.transplog.domain.model.Vehiculo;
import com.transplog.transplog.domain.port.in.vehiculo.VehiculoUseCase;
import com.transplog.transplog.domain.port.out.VehiculoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class VehiculoService implements VehiculoUseCase {

    private final VehiculoRepositoryPort vehiculoRepositoryPort;

    private Vehiculo buscarVehiculoPorId(Integer id){
        if (id == null) {
            throw new IllegalArgumentException("El ID del vehiculo es obligatorio");
        }
        return vehiculoRepositoryPort.findByIdAndActivoTrue(id)
                    .orElseThrow(() -> new RuntimeException("Vehiculo no encontrado"));
    }


    @Override
    public Vehiculo registarVehiculo(Vehiculo vehiculo) {
        vehiculo.validar();
        vehiculo.setEstado(EstadoVehiculo.DISPONIBLE);
        vehiculo.setActivo(true);
        return vehiculoRepositoryPort.save(vehiculo);
    }

    @Override
    public Vehiculo actualizarVehiculo(Vehiculo vehiculo) {
        vehiculo.validar();
        Vehiculo vehiculoEncontrado = buscarVehiculoPorId(vehiculo.getId());
                    
        vehiculoEncontrado.setCapacidad(vehiculo.getCapacidad());
        vehiculoEncontrado.setPlaca(vehiculo.getPlaca());
        vehiculoEncontrado.setVencimientoSoat(vehiculo.getVencimientoSoat());
        vehiculoEncontrado.setVencimientoTecno(vehiculo.getVencimientoTecno());

        return vehiculoRepositoryPort.save(vehiculoEncontrado);
    }

    @Override
    public List<Vehiculo> listarVehiculosDisponbles() {
        return vehiculoRepositoryPort.findByEstadoAndActivoTrue(EstadoVehiculo.DISPONIBLE);
    }

    @Override
    public Vehiculo desactivarVehiculo(Integer id) {
        Vehiculo vehiculoEncontrado = buscarVehiculoPorId(id);
        vehiculoEncontrado.setActivo(false);
        return vehiculoRepositoryPort.save(vehiculoEncontrado);
    }

    @Override
    public Vehiculo enviarAMantenimiento(Integer id) {
        Vehiculo vehiculo = buscarVehiculoPorId(id);
        vehiculo.setEstado(EstadoVehiculo.MANTENIMIENTO);
        return vehiculoRepositoryPort.save(vehiculo);
    }

    @Override
    public Vehiculo marcarComoDisponible(Integer id) {
        Vehiculo vehiculo = buscarVehiculoPorId(id);
        vehiculo.setEstado(EstadoVehiculo.DISPONIBLE);
        return vehiculoRepositoryPort.save(vehiculo);
    }
 
}
