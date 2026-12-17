package org.example.examenaxityback.service;

import org.example.examenaxityback.model.Vehiculo;
import org.example.examenaxityback.service.Impl.IVehiculoService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class VehiculoService implements IVehiculoService {
    @Override
    public Page<Vehiculo> getAllVehiculos() {
        return null;
    }

    @Override
    public Vehiculo getVehiculoById(Long idVehiculo) {
        return null;
    }

    @Override
    public Vehiculo createVehiculo(Vehiculo Vehiculo) {
        return null;
    }
}
