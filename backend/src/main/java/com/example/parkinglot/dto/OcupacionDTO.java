package com.example.parkinglot.dto;

public class OcupacionDTO {
    private long totalParkings;
    private long ocupados;
    private double porcentaje;

    public OcupacionDTO(long totalParkings, long ocupados, double porcentaje) {
        this.totalParkings = totalParkings;
        this.ocupados = ocupados;
        this.porcentaje = porcentaje;
    }

    public long getTotalParkings() {
        return totalParkings;
    }

    public long getOcupados() {
        return ocupados;
    }

    public double getPorcentaje() {
        return porcentaje;
    }
}
