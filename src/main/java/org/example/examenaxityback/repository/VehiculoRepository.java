package org.example.examenaxityback.repository;

import org.example.examenaxityback.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo , Long> {
}
