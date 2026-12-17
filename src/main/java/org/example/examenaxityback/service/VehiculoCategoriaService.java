package org.example.examenaxityback.service;

import org.example.examenaxityback.model.VehiculoCategoria;
import org.example.examenaxityback.service.Impl.IVehiculoCategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoCategoriaService implements IVehiculoCategoriaService {
    @Override
    public List<VehiculoCategoria> getAllCategorias() {
        return List.of();
    }
}
