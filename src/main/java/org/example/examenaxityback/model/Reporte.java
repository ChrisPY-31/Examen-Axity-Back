package org.example.examenaxityback.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "reportes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Reporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReporte;

    private String disponilidad;

    @Column(name = "rentas_realizadas")
    private Integer rentasRealizadas;

    @Column(name = "rentas_activas")
    private Integer rentasActivas;

}
