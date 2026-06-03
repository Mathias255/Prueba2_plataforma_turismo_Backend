package org.example.controller;

import org.example.entity.Destino;
import org.example.service.DestinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinos")
public class DestinoController {

    @Autowired
    private DestinoService destinoService;

    // C: Crear un destino
    @PostMapping
    public ResponseEntity<Destino> crearDestino(@RequestBody Destino destino) {
        Destino nuevoDestino = destinoService.guardar(destino);
        return new ResponseEntity<>(nuevoDestino, HttpStatus.CREATED);
    }

    // R: Leer todos los destinos

    @GetMapping
    public ResponseEntity<List<Destino>> listarDestinos() {
        return ResponseEntity.ok(destinoService.listarTodos());
    }

    // R: Leer un destino por ID
    @GetMapping("/{id}")
    public ResponseEntity<Destino> obtenerDestinoPorId(@PathVariable Long id) {
        return destinoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // U: Actualizar un destino
    @PutMapping("/{id}")
    public ResponseEntity<Destino> actualizarDestino(@PathVariable Long id, @RequestBody Destino destinoDetalles) {
        try {
            Destino destinoActualizado = destinoService.actualizar(id, destinoDetalles);
            return ResponseEntity.ok(destinoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // D: Eliminar un destino
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDestino(@PathVariable Long id) {
        destinoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}