package com.example.parkinglot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.parkinglot.entity.Parking;

public interface ParkingRepository extends JpaRepository<Parking, Long> {

    Optional<Parking> findBySpaceNumber(Integer spaceNumber);
    
}
