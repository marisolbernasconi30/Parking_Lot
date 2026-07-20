package com.example.parkinglot.controller;


import org.springframework.web.bind.annotation.*;

import com.example.parkinglot.dto.UserDTO;
import com.example.parkinglot.service.UserService;

import java.util.List;
import com.example.parkinglot.entity.User;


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
      @PostMapping("/createUser")
      public UserDTO createUser(@RequestBody UserDTO userDTO) {
         
          return userService.createUser(userDTO);
      }

     
      
      //read all users

      @GetMapping("/all")
      public List<User> getUsers(@RequestParam User user) {
          return userService.getAllUsers();
      }
      

      //read a user by id

      @GetMapping("/readId/{idUser}")
      public User getUserById(@PathVariable Long idUser) {
          return userService.getUserById(idUser);
      }
      
      
      //read a user by vehiclePlate

      @GetMapping("/readVehiclePlate/{vehiclePlate}")
      public User getUserByVehiclePlate(@PathVariable String vehiclePlate) {
          return userService.getUserByVehiclePlate(vehiclePlate);
      }
      

      //update a user

      @PutMapping("/update/{idUser}")
      public String putMethodName(@PathVariable Long idUser, @RequestBody User user) {
          
          return userService.updateUser(idUser, user);
      }
     
      //delete a user

      @DeleteMapping("/delete/{idUser}")
      public String deleteUser(@PathVariable Long idUser) {
          userService.deleteUser(idUser);
          return "User deleted successfully";
      }

}
