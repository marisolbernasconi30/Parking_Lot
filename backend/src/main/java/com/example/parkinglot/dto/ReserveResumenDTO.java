package com.example.parkinglot.dto;
 
import java.time.LocalDateTime;
 
public class ReserveResumenDTO {
 
    private Long idReserve;
    private Long idParking;
    private String cliente;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private String estado;   // PENDIENTE, ACTIVA, VENCIDA
    private boolean pagada;
    private double monto;
 
    public Long getIdReserve() { return idReserve; }
    public void setIdReserve(Long idReserve) { this.idReserve = idReserve; }
 
    public Long getIdParking() { return idParking; }
    public void setIdParking(Long idParking) { this.idParking = idParking; }
 
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
 
    public LocalDateTime getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDateTime checkIn) { this.checkIn = checkIn; }
 
    public LocalDateTime getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDateTime checkOut) { this.checkOut = checkOut; }
 
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
 
    public boolean isPagada() { return pagada; }
    public void setPagada(boolean pagada) { this.pagada = pagada; }
 
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
}