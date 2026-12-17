package org.example.examenaxityback.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.examenaxityback.model.RentaDevolucion;
import org.example.examenaxityback.model.VehiculoCategoria;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehiculoDto {

    private Long idVehiculo;

    private Long idCategoria;

    private String caracteristicas;

    private String tarifa;

    private EnumType estadoActual;

    private VehiculoCategoria vehiculoCategoria;

    private RentaDevolucion rentaDevolucion;
}