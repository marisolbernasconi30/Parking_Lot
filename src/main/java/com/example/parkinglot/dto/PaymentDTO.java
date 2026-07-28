package com.example.parkinglot.dto;

//import com.example.parkinglot.entity.Reserve;

public class PaymentDTO {

    private Long idPayment;
    private double cost; //check how to calculate this
    private boolean isPaid = false; 
    private Long idReserve;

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

    public Long getIdReserve() {
        return idReserve;
    }

    public void setIdReserve(Long idReserve) {
        this.idReserve = idReserve;
    }
    
}
