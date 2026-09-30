package com.example.parkinglot.dto;

public class IngresoProyectadoDTO {
    private double cobrado;
    private double porCobrar;
    private double proyectado;

    public IngresoProyectadoDTO(double cobrado, double porCobrar, double proyectado) {
        this.cobrado = cobrado;
        this.porCobrar = porCobrar;
        this.proyectado = proyectado;
    }

    public double getCobrado() {
        return cobrado;
    }

    public double getPorCobrar() {
        return porCobrar;
    }

    public double getProyectado() {
        return proyectado;
    }
}
