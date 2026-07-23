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

     
   @OneToOne
    private Reserve reserve;


    public Payment(){}

    public Payment(Long idPayment, double cost ,boolean isPaid ){
        this.idPayment = idPayment;
        this.cost = cost;
        this.isPaid = isPaid;
    }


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
