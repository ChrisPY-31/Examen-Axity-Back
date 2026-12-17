package org.example.examenaxityback.repository;

import org.example.examenaxityback.model.RentaDevolucion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RentaDevolucionRepository extends JpaRepository<RentaDevolucion , Long> {
}
