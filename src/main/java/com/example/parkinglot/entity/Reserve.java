package com.example.parkinglot.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "reserve")

public class Reserve {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Column(name = "id_reserve")
    private Long idReserve;

    @ManyToOne
    // @Column(name = "user_id_user")
    @JoinColumn(name = "user_id_user")
    private User user;

    @ManyToOne
    // @Column(name = "parking_id_parking")
    /*
    ERROR 13228 --- [parkinglot] [           main] o.s.boot.SpringApplication               : Application run failed
    org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'entityManagerFactory' 
    defined in class path resource [org/springframework/boot/hibernate/autoconfigure/HibernateJpaConfiguration.class]: 
    Property 'com.example.parkinglot.entity.Reserve.parking' is a '@ManyToOne' association and may not use '@Column' 
    to specify column mappings (use '@JoinColumn' instead) */
    @JoinColumn(name = "parking_id_parking")
    private Parking parking;

    @Column(name = "check_in")
    private LocalDateTime checkIn;
    @Column(name = "check_out")
    private LocalDateTime checkOut;
    @Column(name = "is_active")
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

    public void setActive(boolean isActive) {
       this.isActive = isActive;
    }
}
