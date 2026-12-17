package org.example.examenaxityback.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.examenaxityback.model.RentaDevolucion;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDto {

    private Long idCliente;

    private String nombre;

    private String direccion;

    private LocalDate fechaNacimieto;

    private String telefono;

    private RentaDevolucion rentaDevolucion;
}

