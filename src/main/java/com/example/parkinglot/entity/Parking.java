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
    
    private boolean isAvailable = true;

    public Parking(){}

    public Parking(Long idParking, boolean isAvailable){
        this.idParking = idParking;
        this.isAvailable = isAvailable; //ESTO HAY QUE ELIMINAR
    }

    
    public Long getIdParking(){
        return idParking;
    }

    public void setIdParking(Long idParking){
        this.idParking = idParking;
    }

   

    public boolean isAvailable() { //ESTO HAY QUE ELIMINAR
        return isAvailable; //ESTO HAY QUE ELIMINAR
    }

  //  public void setAvailable(boolean available) { //ESTO HAY QUE ELIMINAR
   //     isAvailable = available; //ESTO HAY QUE ELIMINAR
   // }
}
