package com.example.parkinglot.dto;

import java.time.LocalDateTime;
import java.util.List;




public class ParkingDTO {
    
    private Long idParking;
    private List<Integer> space;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private boolean isAvailable = true;

    public Long getIdParking(){
        return idParking;
    }

    public void setIdParking(Long idParking){
        this.idParking = idParking;
    }

    public List<Integer> getSpace(){
        return space;
    }

    public void setSpace(List<Integer> space){
        this.space = space;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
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
}
