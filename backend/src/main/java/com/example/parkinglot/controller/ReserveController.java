package com.example.parkinglot.controller;
 
import java.util.List;
 
import org.springframework.web.bind.annotation.*;
 
import com.example.parkinglot.dto.ReserveDTO;
import com.example.parkinglot.dto.ReserveResumenDTO;
import com.example.parkinglot.entity.Reserve;
import com.example.parkinglot.service.ReserveService;
 
@RestController
@RequestMapping("/reserve")
public class ReserveController {
 
    private final ReserveService reserveService;
 
    public ReserveController(ReserveService reserveService) {
        this.reserveService = reserveService;
    }
 
    @PostMapping("/createReserve")
    public ReserveDTO createReserve(@RequestBody ReserveDTO reserveDTO) {
        return reserveService.create(reserveDTO);
    }
 
    @GetMapping("/allReserve")
    public List<Reserve> listReserve() {
        return reserveService.listAllReserve();
    }
 
    @GetMapping("/readId/{idReserve}")
    public Reserve getReserveId(@PathVariable Long idReserve) {
        return reserveService.getReserveById(idReserve);
    }
 
    @GetMapping("/readParkingId/{idParking}")
    public Reserve getParkingId(@PathVariable Long idParking) {
        return reserveService.getParkingById(idParking);
    }
 
    @PutMapping("/updateReserve/{idReserve}")
    public Reserve updateTheReserve(@PathVariable Long idReserve, @RequestBody Reserve reserve) {
        return reserveService.update(idReserve, reserve);
    }
 
    @DeleteMapping("/delete/{idReserve}")
    public boolean deleteTheReserve(@PathVariable Long idReserve) {
        return reserveService.deleteReserve(idReserve);
    }
 
    // NUEVO: usado por Reservas.html — todas las reservas vigentes,
    // con estado (PENDIENTE/ACTIVA/VENCIDA) y si están pagadas.
    @GetMapping("/resumen")
    public List<ReserveResumenDTO> resumen() {
        return reserveService.getResumen();
    }
 
    // Reemplaza al endpoint viejo: ahora devuelve el resumen, no la entidad cruda.
    // Lo usa NuevoPago.html para listar las reservas de un cliente.
    @GetMapping("/cliente/{idUser}")
    public List<ReserveResumenDTO> porCliente(@PathVariable Long idUser) {
        return reserveService.getResumenPorCliente(idUser);
    }
 
    // NUEVO: usado por el botón "Inactivas" en Reservas.html
    @GetMapping("/resumen/canceladas")
    public List<ReserveResumenDTO> resumenCanceladas() {
        return reserveService.getResumenCanceladas();
    }
}
 