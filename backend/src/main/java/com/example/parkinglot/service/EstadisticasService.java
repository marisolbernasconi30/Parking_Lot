package com.example.parkinglot.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.example.parkinglot.dto.IngresoProyectadoDTO;
import com.example.parkinglot.dto.OcupacionDTO;
import com.example.parkinglot.dto.PagoPendienteDTO;
import com.example.parkinglot.dto.ParkingOcupadoDTO;
import com.example.parkinglot.entity.Payment;
import com.example.parkinglot.entity.Reserve;
import com.example.parkinglot.repository.ParkingRepository;
import com.example.parkinglot.repository.PaymentRepository;
import com.example.parkinglot.repository.ReserveRepository;

@Service
public class EstadisticasService {

    private final ParkingRepository parkingRepository;
    private final ReserveRepository reserveRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentService paymentService; // reutilizamos calculateCostParking

    public EstadisticasService(ParkingRepository parkingRepository,
            ReserveRepository reserveRepository,
            PaymentRepository paymentRepository,
            PaymentService paymentService) {
        this.parkingRepository = parkingRepository;
        this.reserveRepository = reserveRepository;
        this.paymentRepository = paymentRepository;
        this.paymentService = paymentService;
    }

    public OcupacionDTO getOcupacionHoy() {
        LocalDateTime ahora = LocalDateTime.now();
        long total = parkingRepository.count();
        long ocupados = reserveRepository.findOcupadosAhora(ahora).size();
        double porcentaje = total == 0 ? 0.0 : Math.round(ocupados * 10000.0 / total) / 100.0;
        return new OcupacionDTO(total, ocupados, porcentaje);
    }

    public List<PagoPendienteDTO> getPagosPendientes() {
        List<Reserve> activas = reserveRepository.findByIsActiveTrue();
        List<PagoPendienteDTO> resultado = new ArrayList<>();

        for (Reserve r : activas) {
            Optional<Payment> pagoOpt = paymentRepository.findByReserve_IdReserve(r.getIdReserve());
            boolean pagado = pagoOpt.isPresent() && pagoOpt.get().isPaid();

            if (!pagado) {
                PagoPendienteDTO dto = new PagoPendienteDTO();
                dto.setIdReserve(r.getIdReserve());
                dto.setCliente(r.getUser().getName() + " " + r.getUser().getLastname());
                dto.setIdParking(r.getParking().getIdParking());
                dto.setCheckIn(r.getCheckIn());
                dto.setCheckOut(r.getCheckOut());
                dto.setMonto(pagoOpt.map(Payment::getCost)
                        .orElseGet(() -> paymentService.calculateCostParking(r.getCheckIn(), r.getCheckOut())));
                resultado.add(dto);
            }
        }
        return resultado;
    }

    public List<ParkingOcupadoDTO> getOcupados() {
        LocalDateTime ahora = LocalDateTime.now();
        List<Reserve> ocupadas = reserveRepository.findOcupadosAhora(ahora); // ya viene ordenado por checkOut asc
        List<ParkingOcupadoDTO> resultado = new ArrayList<>();

        for (Reserve r : ocupadas) {
            Optional<Payment> pagoOpt = paymentRepository.findByReserve_IdReserve(r.getIdReserve());

            ParkingOcupadoDTO dto = new ParkingOcupadoDTO();
            dto.setIdParking(r.getParking().getIdParking());
            dto.setCliente(r.getUser().getName() + " " + r.getUser().getLastname());
            dto.setCheckIn(r.getCheckIn());
            dto.setCheckOut(r.getCheckOut());
            dto.setPagado(pagoOpt.map(Payment::isPaid).orElse(false));
            dto.setMonto(pagoOpt.map(Payment::getCost)
                    .orElseGet(() -> paymentService.calculateCostParking(r.getCheckIn(), r.getCheckOut())));
            resultado.add(dto);
        }
        return resultado;
    }

    public IngresoProyectadoDTO getIngresoProyectado() {
        LocalDateTime inicioMes = LocalDate.now().withDayOfMonth(1).atStartOfDay();

        double cobrado = paymentRepository.findByIsPaidTrue(true).stream()
                .filter(p -> p.getReserve() != null && !p.getReserve().getCheckIn().isBefore(inicioMes))
                .mapToDouble(Payment::getCost)
                .sum();

        double porCobrar = reserveRepository.findByIsActiveTrue().stream()
                .filter(r -> !r.getCheckIn().isBefore(inicioMes))
                .filter(r -> {
                    Optional<Payment> pagoOpt = paymentRepository.findByReserve_IdReserve(r.getIdReserve());
                    return pagoOpt.isEmpty() || !pagoOpt.get().isPaid();
                })
                .mapToDouble(r -> paymentService.calculateCostParking(r.getCheckIn(), r.getCheckOut()))
                .sum();

        return new IngresoProyectadoDTO(cobrado, porCobrar, cobrado + porCobrar);
    }
}