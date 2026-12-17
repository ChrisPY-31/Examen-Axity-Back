package org.example.examenaxityback.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.examenaxityback.model.Cliente;
import org.example.examenaxityback.model.Vehiculo;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RentaDevolucionDto {

    private Long idRentaDevolucion;

    private long idCliente;

    private long idVehiculo;

    private String periodo;

    private LocalDate createdAt;

    private List<Vehiculo> vehiculos;

    private List<Cliente> clientes;
}
