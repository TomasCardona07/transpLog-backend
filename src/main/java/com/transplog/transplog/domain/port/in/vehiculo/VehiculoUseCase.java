package com.transplog.transplog.domain.port.in.vehiculo;

import java.util.List;
import com.transplog.transplog.domain.model.Vehiculo;

public interface VehiculoUseCase {

    Vehiculo registarVehiculo(Vehiculo vehiculo);

    Vehiculo actualizarVehiculo(Vehiculo vehiculo);

    List<Vehiculo> listarVehiculosDisponbles();

    Vehiculo desactivarVehiculo(Integer id);

    Vehiculo enviarAMantenimiento(Integer id);

    Vehiculo marcarComoDisponible(Integer id);

    void enviarAMantenimiento();
}
