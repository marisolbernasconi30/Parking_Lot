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

      


      //update a user

     

      //delete a user

   
}
