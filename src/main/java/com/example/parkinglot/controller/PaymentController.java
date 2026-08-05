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

      //create a payment

      @PostMapping("/createPayment")
      public PaymentDTO createPayment (@RequestBody PaymentDTO paymentDTO){
        return paymentService.create(paymentDTO);
      }

      //read a payment 

      @GetMapping("/allPayments")
      public List<Payment> listPayment1(){
        return paymentService.listAllPayments();
      }

       //read a reserve by id reserve

      @GetMapping("/readId/{idPayment}")
      public Payment getPaymentId(@PathVariable Long idPayment) {
          return paymentService.getPaymentById(idPayment);
      }

      //read a payment for isPaid = true;
        @GetMapping("/allPayments/{isPaid}/covered")
      public List<Payment> listActivePayment(@PathVariable boolean isPaid){
        return paymentService.listAllPaymentsTrue(isPaid);
      }

      //read a payment for isPaid = false; 

      @GetMapping("/allPayments/{isPaid}/notcovered")

/*
      THINGS THAT I CAN DO BETTER: 
      when i use this method in postman, and I don't have any payment in "false", it returns just 200, but 
      it should be a good idea to returnt all the payment with "isPaid" : false
      */

      public List<Payment> listPaymentFalse(@PathVariable boolean isPaid){
        return paymentService.listAllPaymentFalse(isPaid);
      }
      


      //update a payment

      @PutMapping("/updatePayment/{idPayment}")
      /*
      THINGS THAT I CAN DO BETTER: 
      I have to put this on postmant to thest this method: 

      http://localhost:8080/payment/updatePayment/1
      {
         "cost": 25.05, THIS IS NOT A GOOD IDEA, check how to correct this
         "isPaid": true
      }


      */
      public Payment updatePayment (@PathVariable Long idPayment, @RequestBody Payment payment ){
        return paymentService.update(idPayment, payment);
      } 

      //delete a payment
      @DeleteMapping("/delete/{idPayment}") //DELETE THIS METHOD
      public void deleteThePayment(@PathVariable Long idPayment) {
          paymentService.deletePayment(idPayment);
      }

      
}

