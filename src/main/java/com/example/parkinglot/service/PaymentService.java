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
      return paymentRepository.findByPaymentTrue(isPaid);
    }

    /*
    
    public List<Inscripcion> listarActivasPorTipo(TipoEntrenamiento tipo) {
        return inscripcionRepository.findByTipoEntrenamientoAndActivaTrue(isPaid);
    }
    */

    public List<Payment> listAllPaymentFalse(boolean isPaid) {
        return paymentRepository.findByPaymentFalse(isPaid);
    }


    /*
     public List<Inscripcion> listarInactivasPorTipo(TipoEntrenamiento tipo) {
        return inscripcionRepository.findByTipoEntrenamientoAndActivaFalse(tipo);
    }
    */


    /*
    
     // Crear una nueva inscripción
    public Inscripcion crear(InscripcionDTO dto) {

        // buscar cliente por id
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        // crear inscripción
        Inscripcion inscripcion = new Inscripcion(
                cliente,
                dto.getTipoEntrenamiento(),
                dto.getFechaInicio()
        );

        // guardar en base de datos
        return inscripcionRepository.save(inscripcion);
    }

    public List<Inscripcion> listar() {
       return inscripcionRepository.findByActivaTrue();
    }

    //para obtener la lista por id
    public List<Inscripcion> obtenerInscripcionesCliente(Long clienteId) {
        return inscripcionRepository.findByClienteId(clienteId);
    }

//-------------------------------------

    

   

   

//-------------------------------------


    //para cancelar la inscripcion
    public Inscripcion cancelar(Long id) {
        Inscripcion inscripcion = inscripcionRepository.findById(id) 
            .orElseThrow(() -> new RuntimeException("Inscripcion no encontrada")); // buscar la inscripción por id

        inscripcion.setActiva(false);// marcar como inactiva

        return inscripcionRepository.save(inscripcion);
    }

    public List<Inscripcion> listarInscripInac() { //ME DEVUELVE TODAS LAS INSCRIPCIONES INACTIVAS 
        return inscripcionRepository.findByActivaFalse();
    }
      
    
    */

   


    
}
