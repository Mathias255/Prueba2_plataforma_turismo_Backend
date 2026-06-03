package org.example.controller;

import org.example.entity.Reserva;
import org.example.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @Autowired
    private ReservaService  reservaService;

    // Reservar un tour
    @PostMapping
    public ResponseEntity<?> agendarReserva(@RequestBody Reserva reserva) {
        try {
            // El servicio se encargará de buscar el destino, el guía y calcular el precio total
            Reserva nuevaReserva =  reservaService.crearReserva(reserva);
            return new ResponseEntity<>(nuevaReserva, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Manejo de error sencillo si el destino o guía no existen, o si el guía no está disponible
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Listar todas las reservas realizadas
    @GetMapping
    public ResponseEntity<List<Reserva>> listarReservas() {
        return ResponseEntity.ok( reservaService.obtenerTodas());
    }
}