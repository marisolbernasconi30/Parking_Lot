package com.example.parkinglot.controller;

import org.springframework.web.bind.annotation.*;
import com.example.parkinglot.entity.Reserve;
import com.example.parkinglot.dto.ReserveDTO;
import com.example.parkinglot.service.ReserveService;
import java.util.List;

@RestController
@RequestMapping("/reserve")

public class ReserveController {
    

     private final ReserveService reserveService;

     //armamos el contructor

    public ReserveController (ReserveService reserveService){
    this.reserveService = reserveService;
   }

      //armamos los endpoints

      //create a reserve 

      @PostMapping("/createReserve")
      public ReserveDTO createReserve (@RequestBody ReserveDTO reserveDTO){
            return reserveService.create(reserveDTO);
      }

     //read all reserves

      @GetMapping("/allReserve")
      public List<Reserve> listReserve () {
      return reserveService.listAllReserve();

      }

      //read a reserve by id reserve

      @GetMapping("/readId/{idReserve}")//chequear si me da error
      public Reserve getReserveId(@PathVariable Long idReserve) {
          return reserveService.getReserveById(idReserve);
      }

      //read a reserve by parking id
      @GetMapping("/readParkingId/{idParking}") //este me da error
      public Reserve getParkingId(@PathVariable Long idParking) {
          return reserveService.getParkingById(idParking);
      }



      //update a reserve

      @PutMapping ("/updateReserve/{idReserve}")
      public Reserve updateTheReserve (@PathVariable Long idReserve, @RequestBody Reserve reserve){
            return reserveService.update(idReserve, reserve);
      }

      //delete a reserve 
      /*
      THINGS THAT I CAN DO BETTER: 
      - LOGICAL DELETE METHOD, check if it work
      */
     
       @DeleteMapping("/delete/{idReserve}")
      public boolean deleteTheReserve(@PathVariable Long idReserve) {
          return reserveService.deleteReserve(idReserve);
      }
     
      /*
      
      @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        boolean deleted = userService.logicalDelete(id);
        return deleted ? "User marked as deleted" : "User not found";
    }
      */
}
