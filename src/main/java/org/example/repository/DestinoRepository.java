package org.example.repository;

import org.example.entity.Destino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DestinoRepository extends JpaRepository<Destino, Long> {
    // Aquí ya tienes heredados: save(), findById(), findAll(), deleteById(), etc.
}