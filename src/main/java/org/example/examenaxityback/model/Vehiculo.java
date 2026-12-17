package org.example.examenaxityback.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vehiculos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vehiculo")
    private Long idVehiculo;

    @Column(name = "id_categoria")
    private Long idCategoria;

    private String caracteristicas;

    private String tarifa;

    @Enumerated(EnumType.ORDINAL)
    private EnumType estadoActual;

    @ManyToOne
    @JoinColumn(name = "id_categoria" , referencedColumnName = "id_vehiculo_categoria" , insertable = false , updatable = false)
    private VehiculoCategoria vehiculoCategoria;

    @ManyToOne
    @JoinColumn(name = "id_vehiculo" , referencedColumnName = "id_vehiculo" , insertable = false, updatable = false)
    private RentaDevolucion rentaDevolucion;
}
