package org.example.controller;

import org.example.entity.Guia;
import org.example.service.GuiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guias")
public class GuiaController {

    @Autowired
    private GuiaService guiaService;

    // Registrar un guía comunitario
    @PostMapping
    public ResponseEntity<Guia> registrarGuia(@RequestBody Guia guia) {
        Guia nuevoGuia = guiaService.registrar(guia);
        return new ResponseEntity<>(nuevoGuia, HttpStatus.CREATED);
    }

    // Listar todos los guías
    @GetMapping
    public ResponseEntity<List<Guia>> listarGuias() {
        return ResponseEntity.ok(guiaService.listarTodos());
    }
}