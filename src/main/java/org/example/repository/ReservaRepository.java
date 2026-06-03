package org.example.repository;

import org.example.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    // Al igual que los anteriores, ya incluye todo el comportamiento CRUD para reservas
}