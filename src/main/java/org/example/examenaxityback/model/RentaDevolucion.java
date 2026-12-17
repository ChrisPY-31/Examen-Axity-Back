package org.example.examenaxityback.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Changelog;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "renta_devolucion")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RentaDevolucion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_renta_devolucion")
    private Long idRentaDevolucion;

    @Column(name = "id_cliente")
    private long idCliente;

    @Column(name = "id_vehiculo")
    private long idVehiculo;

    private String periodo;

    @Column(name = "create_at")
    private LocalDate createdAt;

    @OneToMany(mappedBy = "rentaDevolucion")
    private List<Vehiculo> vehiculos;

    @OneToMany(mappedBy = "rentaDevolucion")
    private List<Cliente> clientes;
}
