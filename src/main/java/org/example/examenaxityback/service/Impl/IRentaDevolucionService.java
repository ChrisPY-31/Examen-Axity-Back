package org.example.examenaxityback.service.Impl;

import org.example.examenaxityback.model.RentaDevolucion;

public interface IRentaDevolucionService {

    RentaDevolucion getAllRenta();

    RentaDevolucion getRentaById(Long idRenta);

    RentaDevolucion createRenta(RentaDevolucion rentaDevolucion);

    RentaDevolucion updateRenta(RentaDevolucion rentaDevolucion);


}
