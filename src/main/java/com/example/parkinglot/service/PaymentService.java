package com.example.parkinglot.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.parkinglot.repository.PaymentRepository;
import com.example.parkinglot.dto.PaymentDTO;
import com.example.parkinglot.entity.Payment;




@Service

public class PaymentService {

private final PaymentRepository paymentRepository;

public PaymentService (PaymentRepository paymentRepository){
    this.paymentRepository = paymentRepository;
}


    public PaymentDTO create(PaymentDTO paymentDTO) { //@PostMapping("/createPayment")

        // Convert PaymentDTO to Payment entity
        Payment payment = new Payment();
        payment.setIdPayment(paymentDTO.getIdPayment());
        payment.setCost(paymentDTO.getCost());
        payment.setPaid(paymentDTO.isPaid());
        payment.setReserve(paymentDTO.getReserve());

        // Save the payment entity to the database
        Payment savedPayment = paymentRepository.save(payment);
        
        // Convert the saved Payment entity back to PaymentDTO
        PaymentDTO savedPaymentDTO = new PaymentDTO();
        savedPaymentDTO.setIdPayment(savedPayment.getIdPayment());
        savedPaymentDTO.setCost(savedPayment.getCost());
        savedPaymentDTO.setPaid(savedPayment.isPaid());
        savedPaymentDTO.setReserve(savedPayment.getReserve());

        return savedPaymentDTO;
    }


    public List<Payment> listAllPayments() { //@GetMapping("/allPayments")
       return paymentRepository.findAll();
    }


    public Payment update(Long idPayment, Payment payment) { //@PutMapping("/updatePayment/{idPayment}")

        Payment paymentUpdate = paymentRepository.findById(idPayment).orElseThrow(() -> new RuntimeException("User not found"));
        
        paymentUpdate.setIdPayment(payment.getIdPayment());
        paymentUpdate.setCost(payment.getCost());
        paymentUpdate.setPaid(payment.isPaid());
        paymentUpdate.setReserve(payment.getReserve());

        return paymentRepository.save(paymentUpdate);
    }


    public void deletePayment(Long idPayment) {
       Payment existingPayment = paymentRepository.findById(idPayment).orElseThrow(() -> new RuntimeException("Payment not found"));
        paymentRepository.delete(existingPayment);
    }


    public Payment getPaymentById(Long idPayment) {
        return paymentRepository.findById(idPayment).orElseThrow(() -> new RuntimeException("Id for the Payment is not found"));
    }


    public List<Payment> listAllPaymentsTrue(boolean isPaid) {
      return paymentRepository.findByPaidTrue(isPaid);
    }


    public List<Payment> listAllPaymentFalse(boolean isPaid) {
        return paymentRepository.findByPaidFalse(isPaid);
    }

/*
TO DO LIST:
 private double cost; //check how to calculate this





*/
    
}
