package com.example.parkinglot.dto;




public class ParkingDTO {
    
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
