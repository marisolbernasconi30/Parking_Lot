
package com.example.parkinglot.controller;


import com.example.parkinglot.service.ParkingService;
import org.springframework.web.bind.annotation.*;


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

    //read all parkings 

    //read a parking by id

    //read a parking by space

    //read a parking by checkIn

    //read a parking by checkOut

    //update a parking

    //delete a parking

}