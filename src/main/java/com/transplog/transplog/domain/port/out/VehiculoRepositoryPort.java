package com.transplog.transplog.domain.port.out;

import java.util.List;
import java.util.Optional;
import com.transplog.transplog.domain.enums.EstadoVehiculo;
import com.transplog.transplog.domain.model.Vehiculo;

public interface VehiculoRepositoryPort {
    
    Vehiculo save(Vehiculo vehiculo);

    Optional<Vehiculo> findById(Integer id);

    List<Vehiculo> findByEstado(EstadoVehiculo estado);
}
