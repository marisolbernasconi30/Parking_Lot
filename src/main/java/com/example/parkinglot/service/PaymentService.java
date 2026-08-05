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
//import jakarta.transaction.Transactional;



@Service

public class PaymentService {

private final PaymentRepository paymentRepository;
private final ReserveRepository reserveRepository;

public PaymentService (PaymentRepository paymentRepository, ReserveRepository reserveRepository) {
    this.paymentRepository = paymentRepository;
    this.reserveRepository = reserveRepository;
}


    //@PostMapping("/createPayment")

public PaymentDTO create(PaymentDTO paymentDTO) { //SI FUNCIONA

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

    public List<Payment> listAllPayments() { //@GetMapping("/allPayments") //SI FUNCIONA
       return paymentRepository.findAll();
    }


// --------------------------------------------------------

      public PaymentDTO updatePayment(Long idPayment, PaymentDTO dto) { //@PutMapping("/updatePayment/{idPayment}") //THIS METHOD NOT WORK
        Payment payment = paymentRepository.findById(idPayment)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

                //actualizar el estado del pago
        payment.setPaid(dto.isPaid());
        //guardar los cambios
        Payment status =paymentRepository.save(payment);

        //actualizar el dto
        dto.setIdPayment(status.getIdPayment());

        return dto;
    }
    

/*
    @Transactional
    public Cliente darDeBaja(Long id){

        Cliente cliente = clienteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setActivo(false);

        List <Inscripcion> inscripciones = inscripcionRepository.findByClienteId(id);

        // Desactivar todas las inscripciones del cliente
        for (Inscripcion inscripcion : inscripciones) {
            inscripcion.setActiva(false);
        
        }

        inscripcionRepository.saveAll(inscripciones);

        return clienteRepository.save(cliente);
    }





   public Cliente actualizar(Long id, Cliente clienteActualizado){

        Cliente cliente = clienteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setApellido(clienteActualizado.getApellido());
        cliente.setEdad(clienteActualizado.getEdad());
        cliente.setCelular(clienteActualizado.getCelular());
        cliente.setDomicilio(clienteActualizado.getDomicilio());
        cliente.setLesion(clienteActualizado.getLesion());

        return clienteRepository.save(cliente);
    }

*/


/*

public TurnoDTO updateTurno(Long turnoId, TurnoDTO dto) {

    Turno turno = turnoRepository.findById(turnoId)
            .orElseThrow(() -> new RuntimeException("Turno no encontrado"));

    Especialista especialista = especialistaRepository
            .findById(dto.getEspecialistaId())
            .orElseThrow(() -> new RuntimeException("Especialista no encontrado"));

    User user = userRepository
            .findById(dto.getUserId())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    // Actualizar el turno existente
    turno.setEspecialista(especialista);
    turno.setUser(user);
    turno.setFechaInicial(dto.getFechaInicial());
    turno.setFechaFinal(dto.getFechaInicial().plusMinutes(30));
    turno.setActive(dto.isActive());

    // Guardar los cambios
    Turno guardado = turnoRepository.save(turno);

    // Convertir a DTO
    TurnoDTO respuesta = new TurnoDTO();
    respuesta.setTurnoId(guardado.getTurnoId());
    respuesta.setEspecialistaId(guardado.getEspecialista().getEspecialistaId());
    respuesta.setUserId(guardado.getUser().getUserId());
    respuesta.setFechaInicial(guardado.getFechaInicial());
    respuesta.setFechaFinal(guardado.getFechaFinal());
    respuesta.setActive(guardado.isActive());

    return respuesta;
}



*/





// --------------------------------------------------------

    public Payment getPaymentById(Long idPayment) { //FUNCIONA
        return paymentRepository.findById(idPayment).orElseThrow(() -> new RuntimeException("Id for the Payment is not found"));
    }


    public List<Payment> listAllPaymentsTrue(boolean isPaid) { //NO FUNCIONA
      return paymentRepository.findByIsPaidTrue(isPaid);
    }


    public List<Payment> listAllPaymentFalse(boolean isPaid) { //NO FUNCIONA
        return paymentRepository.findByIsPaidFalse(isPaid);
    }

    public double calculateCostParking(LocalDateTime checkIn, LocalDateTime checkOut) { //SI FUNCIONA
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
