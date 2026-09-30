package com.example.parkinglot.repository;

//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.parkinglot.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

Optional<User> findByVehiclePlate(String vehiclePlate);
List<User> findByActivoTrue();
List<User> findByActivoFalse();
}