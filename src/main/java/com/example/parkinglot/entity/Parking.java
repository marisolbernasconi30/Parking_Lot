package com.example.parkinglot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name = "parking")
public class Parking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Long idParking; 
    private Integer spaceNumber;
    private boolean isAvailable = true;

    public Long getIdParking(){
        return idParking;
    }

    public void setIdParking(Long idParking){
        this.idParking = idParking;
    }

    public Integer getSpaceNumber(){
        return spaceNumber;
    }

    public void setSpaceNumber(Integer spaceNumber){
        this.spaceNumber = spaceNumber;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
