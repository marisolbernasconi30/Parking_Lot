package com.example.parkinglot.controller;

import org.springframework.web.bind.annotation.*;
import com.example.parkinglot.service.PaymentService;
import com.example.parkinglot.service.ReserveService;

@RestController
@RequestMapping("/payment")

public class PaymentController {
    
    private final PaymentService paymentService;

    //armamos el contructor

    public PaymentController (PaymentService paymentService){
    this.paymentService = paymentService;
   }

      //armamos los endpoints

      //create a payment


      //read a payment 


      //update a payment


      //delete a payment

      /*
      
    
      
      */
}

