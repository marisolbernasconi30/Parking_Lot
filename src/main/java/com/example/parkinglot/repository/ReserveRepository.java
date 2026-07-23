package com.example.parkinglot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.parkinglot.entity.Reserve;

public interface ReserveRepository extends JpaRepository<Reserve, Long> {

    Reserve findByisAvailableTrue(boolean isAvailable);

    Reserve findByisAvailableFalse(boolean isAvailable);
    
}
