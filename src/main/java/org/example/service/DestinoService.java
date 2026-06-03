package org.example.service;

import org.example.entity.Destino;
import org.example.repository.DestinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinoService {

    @Autowired
    private DestinoRepository destinoRepository;

    // Crear o guardar un destino
    public Destino guardar(Destino destino) {
        return destinoRepository.save(destino);
    }

    // Listar todos los destinos
    public List<Destino> listarTodos() {
        return destinoRepository.findAll();
    }

    // Buscar un destino por su ID
    public Optional<Destino> buscarPorId(Long id) {
        return destinoRepository.findById(id);
    }

    // Actualizar un destino existente
    public Destino actualizar(Long id, Destino detalles) {
        return destinoRepository.findById(id).map(destino -> {
            destino.setNombre(detalles.getNombre());
            destino.setDescripcion(detalles.getDescripcion());
            destino.setUbicacion(detalles.getUbicacion());
            destino.setPrecioPorPersona(detalles.getPrecioPorPersona());
            return destinoRepository.save(destino);
        }).orElseThrow(() -> new RuntimeException("Destino no encontrado con ID: " + id));
    }

    // Eliminar un destino
    public void eliminar(Long id) {
        destinoRepository.deleteById(id);
    }
}