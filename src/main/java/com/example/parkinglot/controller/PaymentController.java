package com.example.parkinglot.controller;

import org.springframework.web.bind.annotation.*;
import com.example.parkinglot.service.PaymentService;
import com.example.parkinglot.dto.PaymentDTO;
import com.example.parkinglot.entity.Payment;
import java.util.List;


@RestController
@RequestMapping("/payment")

public class PaymentController {
    
    private final PaymentService paymentService;

    //armamos el contructor

    public PaymentController (PaymentService paymentService){
   this.paymentService = paymentService;
   }

      //armamos los endpoints
/*
    private Long idPayment;
    private double cost;
    private boolean isPaid = false;
    private Reserve reserve;
*/
      //create a payment

      @PostMapping("/createPayment")
      public PaymentDTO createPayment (@RequestBody PaymentDTO paymentDTO){
        return paymentService.create(paymentDTO);
      }

      //read a payment 

      @GetMapping("/allPayments")
      public List<Payment> listPayment1(@RequestParam Payment payment){
        return paymentService.listAllPayments();
      }

       //read a reserve by id reserve

      @GetMapping("/readId/{idPayment}")
      public Payment getPaymentId(@PathVariable Long idPayment) {
          return paymentService.getPaymentById(idPayment);
      }

      //read a payment for isPaid = true;
        @GetMapping("/allPayments/{isPaid}/notcovered")
      public List<Payment> listActivePayment(@PathVariable boolean isPaid){
        return paymentService.listAllPaymentsTrue(isPaid);
      }

      //readd a payment for isPaid = false; 

      @GetMapping("/allPayments/{isPaid}/covered")
      public List<Payment> listPaymentFalse(@PathVariable boolean isPaid){
        return paymentService.listAllPaymentFalse(isPaid);
      }


      //update a payment

      @PutMapping("/updatePayment/{idPayment}")
      public Payment updatePayment (@PathVariable Long idPayment, @RequestBody Payment payment ){
        return paymentService.update(idPayment, payment);
      } 

      //delete a payment
      @DeleteMapping("/delete/{idPayment}")
      public void deleteThePayment(@PathVariable Long idPayment) {
          paymentService.deletePayment(idPayment);
      }

      
}

