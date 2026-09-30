
package com.example.parkinglot.controller;


import com.example.parkinglot.service.ParkingService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import com.example.parkinglot.dto.ParkingDTO;
import com.example.parkinglot.entity.Parking;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/parking")
public class ParkingController {

    private final ParkingService parkingService;

    //armamos el contructor
    public ParkingController(ParkingService parkingService){
       this.parkingService=parkingService;
    }

    //armamos los endpoints

    //create a parking 
    @PostMapping("/createParking")
    public ParkingDTO createNewParking(@RequestBody ParkingDTO parkingDTO){
        return parkingService.createParking(parkingDTO);
    }

    //read all parkings 

    @GetMapping("/allParking")
    public List <Parking> getAllParkings (){
        return parkingService.getAllParkings();
    }

    //read a parking by id

      @GetMapping("/readId/{idParking}")
      public Parking getParkingId(@PathVariable Long idParking) {
          return parkingService.getParkingById(idParking);
      }

    @GetMapping("/available")
public List<Parking> available(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime checkIn,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime checkOut) {
    return parkingService.getAvailableParkings(checkIn, checkOut);
}
    
}