package com.example.parkinglot.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.parkinglot.repository.PaymentRepository;
import com.example.parkinglot.repository.ReserveRepository;
import com.example.parkinglot.dto.PaymentDTO;
import com.example.parkinglot.entity.Payment;
import com.example.parkinglot.entity.Reserve;
import java.time.LocalDateTime;
import java.time.Duration;


@Service

public class PaymentService {

private final PaymentRepository paymentRepository;
private final ReserveRepository reserveRepository;

public PaymentService (PaymentRepository paymentRepository, ReserveRepository reserveRepository) {
    this.paymentRepository = paymentRepository;
    this.reserveRepository = reserveRepository;
}


    //@PostMapping("/createPayment")

public PaymentDTO create(PaymentDTO paymentDTO) {

    Reserve reserve = reserveRepository.findById(paymentDTO.getIdReserve())
            .orElseThrow(() -> new RuntimeException("Reserve not found"));

    Payment payment = new Payment();

    payment.setReserve(reserve);
    payment.setCost(calculateCostParking(
            reserve.getCheckIn(),
            reserve.getCheckOut()));
    payment.setPaid(false);

    paymentRepository.save(payment);

    PaymentDTO dto = new PaymentDTO();
    dto.setIdPayment(payment.getIdPayment());
    dto.setCost(payment.getCost());
    dto.setPaid(payment.isPaid());
    dto.setIdReserve(payment.getReserve().getIdReserve());

    return dto;
}

    


    public List<Payment> listAllPayments() { //@GetMapping("/allPayments")
       return paymentRepository.findAll();
    }


    public Payment update(Long idPayment, Payment payment) { //@PutMapping("/updatePayment/{idPayment}")

        Payment paymentUpdate = paymentRepository.findById(idPayment).orElseThrow(() -> new RuntimeException("User not found"));
        
        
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

    public double calculateCostParking(LocalDateTime checkIn, LocalDateTime checkOut) {
        // 1. Validar que la salida no sea anterior al ingreso
        if (checkOut.isBefore(checkIn)) {
            throw new IllegalArgumentException("La fecha de salida no puede ser menor a la de ingreso.");
        }

        // 2. Calcular la duración exacta
        Duration duration = Duration.between(checkIn, checkOut);
        Long totalMinutes = duration.toMinutes();


        // 3. Calcular costo base
        double ratePerHour = 10.02;
        double ratePerMinute = ratePerHour / 60.0;
        double totalCost = totalMinutes * ratePerMinute;

        // 4. Redondear a 2 decimales para evitar problemas con flotantes
        return Math.round(totalCost * 100.0) / 100.0;
    }
    

  
}
