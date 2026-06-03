package org.example.service;

import org.example.entity.Guia;
import org.example.repository.GuiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuiaService {

    @Autowired
    private GuiaRepository guiaRepository;

    // Registrar guía
    public Guia registrar(Guia guia) {
        return guiaRepository.save(guia);
    }

    // Listar todos los guías
    public List<Guia> listarTodos() {
        return guiaRepository.findAll();
    }

    // Listar solo los guías que están disponibles en este momento
    public List<Guia> listarDisponibles() {
        return guiaRepository.findByDisponibleTrue();
    }
}