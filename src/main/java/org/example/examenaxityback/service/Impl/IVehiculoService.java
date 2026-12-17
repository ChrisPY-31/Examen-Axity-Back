package org.example.examenaxityback.service.Impl;

import org.example.examenaxityback.model.Vehiculo;
import org.springframework.data.domain.Page;

public interface IVehiculoService {

    Page<Vehiculo> getAllVehiculos();

    Vehiculo getVehiculoById(Long idVehiculo);

    Vehiculo createVehiculo(Vehiculo Vehiculo);

}
