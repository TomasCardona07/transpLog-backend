package com.transplog.transplog.domain.port.in.vehiculo;

import com.transplog.transplog.domain.model.Vehiculo;

public interface VehiculoUseCase {

    Vehiculo registarVehiculo(Vehiculo vehiculo);

    Vehiculo actualizarVehiculo(Vehiculo vehiculo);

    Vehiculo listarVehiculosDisponbles();

    Vehiculo desactivarVehiculo(Integer id);
}
