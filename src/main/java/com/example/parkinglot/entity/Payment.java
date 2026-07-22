package com.example.parkinglot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "payment")

public class Payment {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idPayment;
    private double cost;
    private boolean isPaid = false;
    private Reserve reserve;

    public Long getIdPayment() {
        return idPayment;
    }

    public void setIdPayment(Long idPayment) {
        this.idPayment = idPayment;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public Reserve getReserve() {
        return reserve;
    }

    public void setReserve(Reserve reserve) {
        this.reserve = reserve;
    }

    /*
    
    @Entity
@Table(name = "inscripcion")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @JsonBackReference
   @ManyToOne
   @JoinColumn(name = "cliente_id")
   private Cliente cliente;


    @Enumerated(EnumType.STRING)
    private TipoEntrenamiento tipoEntrenamiento;

    private LocalDate fechaInicio;

    private boolean activa = true;   

    public Inscripcion() {}

    public Inscripcion(Cliente cliente, TipoEntrenamiento tipoEntrenamiento, LocalDate fechaInicio) {
        this.cliente = cliente;
        this.tipoEntrenamiento = tipoEntrenamiento;
        this.fechaInicio = fechaInicio;
        this.activa = true;
    }
    
    */
}
