package org.example.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreCliente;

    @Column(nullable = false)
    private LocalDate fechaTour;

    @Column(nullable = false)
    private Integer cantidadPersonas;

    private Double totalPagar;

    // Relación: Muchas reservas pueden ir al mismo destino
    @ManyToOne
    @JoinColumn(name = "destino_id", nullable = false)
    private Destino destino;

    // Relación: Muchas reservas pueden tener asignado al mismo guía
    @ManyToOne
    @JoinColumn(name = "guia_id", nullable = false)
    private Guia guia;

    // Constructores
    public Reserva() {}

    public Reserva(String nombreCliente, LocalDate fechaTour, Integer cantidadPersonas, Destino destino, Guia guia) {
        this.nombreCliente = nombreCliente;
        this.fechaTour = fechaTour;
        this.cantidadPersonas = cantidadPersonas;
        this.destino = destino;
        this.guia = guia;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public LocalDate getFechaTour() { return fechaTour; }
    public void setFechaTour(LocalDate fechaTour) { this.fechaTour = fechaTour; }

    public Integer getCantidadPersonas() { return cantidadPersonas; }
    public void setCantidadPersonas(Integer cantidadPersonas) { this.cantidadPersonas = cantidadPersonas; }

    public Double getTotalPagar() { return totalPagar; }
    public void setTotalPagar(Double totalPagar) { this.totalPagar = totalPagar; }

    public Destino getDestino() { return destino; }
    public void setDestino(Destino destino) { this.destino = destino; }

    public Guia getGuia() { return guia; }
    public void setGuia(Guia guia) { this.guia = guia; }
}