package com.example.parkinglot.controller;

import org.springframework.web.bind.annotation.*;


import com.example.parkinglot.service.ReserveService;
import com.example.parkinglot.service.UserService;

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


      //read a reserve by id user


      //read a reserve by id reserve


      //read all reserves


      //read a reserve by parking id


      //update a reserve


      //delete a reserve
}
