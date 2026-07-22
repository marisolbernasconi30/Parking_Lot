
package com.example.parkinglot.controller;


import com.example.parkinglot.service.ParkingService;
import org.springframework.web.bind.annotation.*;
import com.example.parkinglot.dto.ParkingDTO;
import com.example.parkinglot.entity.Parking;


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
    public List <Parking> getAllParkings (@RequestParam Parking parking){
        return parkingService.getAllParkings();
    }

    //read a parking by id

      @GetMapping("/readId/{idParking}")
      public Parking getParkingId(@PathVariable Long idParking) {
          return parkingService.getParkingById(idParking);
      }

    //read a parking by space
    
    @GetMapping("/readSpace/{spaceNumber}")
      public Parking getParkingSpace(@PathVariable Integer spaceNumber) {
          return parkingService.getParkingSpaceNumber(spaceNumber);
      }

    //update a parking

    @PutMapping("/updateParking/{idParking}")
    public Parking updateTheParking(@PathVariable Long idParking, @RequestBody Parking parking) {
          return parkingService.updateUser(idParking, parking);
      }

    //delete a parking

    @DeleteMapping("/delete/{idParking}")
      public void deleteTheParking (@PathVariable Long idParking) {
          parkingService.deleteParking(idParking);
      }
    
}