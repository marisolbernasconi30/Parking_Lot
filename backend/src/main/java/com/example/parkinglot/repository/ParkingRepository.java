package com.example.parkinglot.repository;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.parkinglot.entity.Parking;

public interface ParkingRepository extends JpaRepository<Parking, Long> {

    @Query("""
    SELECT p FROM Parking p
    WHERE p.idParking NOT IN (
        SELECT r.parking.idParking FROM Reserve r
        WHERE r.isActive = true
          AND r.checkIn < :checkOut
          AND r.checkOut > :checkIn
    )
""")
List<Parking> findAvailable(@Param("checkIn") LocalDateTime checkIn,
                            @Param("checkOut") LocalDateTime checkOut);
}
