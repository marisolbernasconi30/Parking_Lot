package com.example.parkinglot.repository;

//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.parkinglot.entity.User;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByVehiclePlate(String vehiclePlate);
//change "otional" to list
   
}