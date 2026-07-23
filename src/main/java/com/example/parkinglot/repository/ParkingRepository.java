package com.example.parkinglot.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.parkinglot.entity.Parking;

public interface ParkingRepository extends JpaRepository<Parking, Long> {

    
}
