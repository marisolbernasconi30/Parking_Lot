package com.example.parkinglot.dto;

import com.example.parkinglot.entity.Reserve;

public class PaymentDTO {

    private Long idPayment;
    private double cost; //check how to calculate this
    private boolean isPaid = false; //is this ok?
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
    
}
