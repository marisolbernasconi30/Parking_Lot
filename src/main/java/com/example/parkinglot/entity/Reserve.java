package com.example.parkinglot.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "reserve")

public class Reserve {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long idReserve;

    @ManyToOne
    private User user;

    @ManyToOne
    private Parking parking;

    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private boolean isActive = true;

    public Reserve(){}

    public Reserve(Long idReserve, User user, Parking parking,LocalDateTime checkIn, LocalDateTime checkOut, boolean isActive  ){
        this.idReserve = idReserve;
        this.user = user;
        this.parking = parking;
        this.checkIn =  checkIn;
        this.checkOut =  checkOut;
        this.isActive = isActive;
    }
    
    public Long getIdReserve() {
        return idReserve;
    }

    public void setIdReserve(Long idReserve) {
        this.idReserve = idReserve;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Parking getParking() {
        return parking;
    }

    public void setParking(Parking parking) {
        this.parking = parking;
    }
    
     public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDateTime checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDateTime checkOut) {
        this.checkOut = checkOut;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
