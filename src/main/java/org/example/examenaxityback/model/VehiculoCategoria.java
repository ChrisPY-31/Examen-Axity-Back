package org.example.examenaxityback.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Vehiculo_Categorias")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehiculoCategoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vehiculo_categoria")
    private Long idVehiculoCategoria;

    @Column(name = "tipo_categoria")
    private String tipoCategoria;

    @OneToMany(mappedBy = "vehiculoCategoria")
    private List<Vehiculo> vehiculos;
}
