package com.transplog.transplog.domain.service;

import com.transplog.transplog.domain.enums.EstadoVehiculo;
import com.transplog.transplog.domain.model.Vehiculo;
import com.transplog.transplog.domain.port.in.vehiculo.VehiculoUseCase;
import com.transplog.transplog.domain.port.out.VehiculoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class VehiculoService implements VehiculoUseCase {

    private final VehiculoRepositoryPort vehiculoRepositoryPort;

    @Override
    public Vehiculo registarVehiculo(Vehiculo vehiculo) {
        vehiculo.validar();
        vehiculo.setEstado(EstadoVehiculo.DISPONIBLE);
        return vehiculoRepositoryPort.save(vehiculo);
    }

    @Override
    public Vehiculo actualizarVehiculo(Vehiculo vehiculo) {
        Vehiculo encontrado = vehiculoRepositoryPort.findById(vehiculo.getId())
                    .orElseThrow(() -> new RuntimeException("Vehiculo no encontrado"));
                    
        encontrado.setCapacidad(encontrado.getCapacidad());
        encontrado.setPlaca(encontrado.getPlaca());
        encontrado.setVencimientoSoat(encontrado.getVencimientoSoat());
        encontrado.setVencimientoTecno(encontrado.getVencimientoTecno());

        return vehiculoRepositoryPort.save(encontrado);
    }

    @Override
    public Vehiculo listarVehiculosDisponbles() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarVehiculosDisponbles'");
    }

    @Override
    public Vehiculo desactivarVehiculo(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'desactivarVehiculo'");
    }
    
}
