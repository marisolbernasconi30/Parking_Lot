package com.example.parkinglot.controller;

import org.springframework.web.bind.annotation.*;
import com.example.parkinglot.service.UserService;

@RestController
@RequestMapping("/usuarios")

public class UserController {

   private final UserService userService;

   //armamos el contructor

   public UserController (UserService userService){
    this.userService = userService;
   }


      //armamos los endpoints

      //create a user 

      //read all users

      //read a user by id


      //read a user by vehiclePlate

      //read a user by parking id


      //update a user


      //delete a user


      /*
      calculate the total amount to pay for a user based on the time spent in the parking lot and the parking rate.
      This method will take the user id as a parameter and return the total amount to pay.
      
      
      */
}
