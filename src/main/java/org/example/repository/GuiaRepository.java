package org.example.repository;

import org.example.entity.Guia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GuiaRepository extends JpaRepository<Guia, Long> {

    // Método personalizado: Spring Boot creará el SQL automáticamente buscando por el atributo 'disponible'
    List<Guia> findByDisponibleTrue();
}