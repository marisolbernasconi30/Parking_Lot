package com.example.parkinglot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.parkinglot.entity.Reserve;
import java.util.Optional;

public interface ReserveRepository extends JpaRepository<Reserve, Long> {

   Optional<Reserve> findByParking_IdParking(Long idParking);
}
