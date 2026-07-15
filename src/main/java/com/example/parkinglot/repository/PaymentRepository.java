package com.example.parkinglot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.parkinglot.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    
} 