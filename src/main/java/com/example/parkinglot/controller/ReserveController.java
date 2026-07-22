package com.example.parkinglot.controller;

import org.springframework.web.bind.annotation.*;
import com.example.parkinglot.entity.Reserve;
import com.example.parkinglot.dto.ReserveDTO;
import com.example.parkinglot.service.ReserveService;
import java.util.List;

@RestController
@RequestMapping("/reserve")

public class ReserveController {
    
      /*
       private Long idReserve;
    private User user;
    private Parking parking;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private boolean isActive = true;
      */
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
      public List<Reserve> listReserve (@RequestParam Reserve reserve) {
      return reserveService.listAllReserve();

      }

      //read a reserve by id reserve

      @GetMapping("/readId/{idUser}")
      public Reserve getReserveId(@PathVariable Long idReserve) {
          return reserveService.getReserveById(idReserve);
      }


      //read a reserve by parking id
      @GetMapping("/readParkingId/{idParking}")
      public Reserve getParkingId(@PathVariable Long idParking) {
          return reserveService.getParkingById(idParking);
      }


      //check if one space of the parking is occupating or not 

      
      
      //read a parking by space
    //wouldn’t it be better just to check if the area is occupied or not? it would be into the Reserve (the idea)

      @GetMapping("/coveredTrue/{isAvailable}") 
      public Reserve getParkingSpaceTrue(@PathVariable boolean isAvailable) {
          return reserveService.listAllAvailableTrue(isAvailable);
      }


      //readd a payment for isPaid = false;  this is an example, if is the area is not occupied


        @GetMapping("/coveredFalse/{isAvailable}") 
      public Reserve getParkingSpaceFalse(@PathVariable boolean isAvailable) {
          return reserveService.listAllAvailableFalse(isAvailable);
      }


      
      

      //update a reserve

      @PutMapping ("/updateReserve/ {idReserve}")
      public Reserve updateTheReserve (@PathVariable Long idReserve, @RequestBody Reserve reserve){
            return reserveService.update(idReserve, reserve);
      }

      //delete a reserve
       @DeleteMapping("/delete/{idReserve}")
      public void deleteTheReserve(@PathVariable Long idReserve) {
          reserveService.deleteReserve(idReserve);
      }
}
