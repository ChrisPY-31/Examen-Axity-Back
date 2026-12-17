package org.example.examenaxityback.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    private String nombre;

    private String direccion;

    private LocalDate fechaNacimieto;

    private String telefono;

    @ManyToOne
    @JoinColumn(name = "id_cliente" , referencedColumnName = "id_cliente" , insertable = false, updatable = false)
    private RentaDevolucion rentaDevolucion;
}
