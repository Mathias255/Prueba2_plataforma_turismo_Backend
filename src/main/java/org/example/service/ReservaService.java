package org.example.service;

import org.example.entity.Destino;
import org.example.entity.Guia;
import org.example.entity.Reserva;
import org.example.repository.DestinoRepository;
import org.example.repository.GuiaRepository;
import org.example.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private DestinoRepository destinoRepository;

    @Autowired
    private GuiaRepository guiaRepository;

    // Reservar un tour con lógica de negocio integrada
    public Reserva crearReserva(Reserva reserva) {

        // 1. Validar y buscar el Destino real en la base de datos
        Destino destino = destinoRepository.findById(reserva.getDestino().getId())
                .orElseThrow(() -> new RuntimeException("Error: El destino seleccionado no existe."));

        // 2. Validar y buscar el Guía real en la base de datos
        Guia guia = guiaRepository.findById(reserva.getGuia().getId())
                .orElseThrow(() -> new RuntimeException("Error: El guía seleccionado no existe."));

        // 3. Regla de negocio: Calcular el total de forma automática y segura en el servidor
        Double total = destino.getPrecioPorPersona() * reserva.getCantidadPersonas();
        reserva.setTotalPagar(total);

        // 4. Asignar las instancias completas encontradas a la reserva
        reserva.setDestino(destino);
        reserva.setGuia(guia);

        // 5. Guardar la reserva en la base de datos
        return reservaRepository.save(reserva);
    }

    // Obtener el historial de todas las reservas
    public List<Reserva> obtenerTodas() {
        return reservaRepository.findAll();
    }
}