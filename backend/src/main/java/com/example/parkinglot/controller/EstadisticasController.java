package com.example.parkinglot.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.example.parkinglot.dto.IngresoProyectadoDTO;
import com.example.parkinglot.dto.OcupacionDTO;
import com.example.parkinglot.dto.PagoPendienteDTO;
import com.example.parkinglot.dto.ParkingOcupadoDTO;
import com.example.parkinglot.service.EstadisticasService;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticasController {

    private final EstadisticasService estadisticasService;

    public EstadisticasController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/ocupacion-hoy")
    public OcupacionDTO ocupacionHoy() {
        return estadisticasService.getOcupacionHoy();
    }

    @GetMapping("/pagos-pendientes")
    public List<PagoPendienteDTO> pagosPendientes() {
        return estadisticasService.getPagosPendientes();
    }

    @GetMapping("/ocupados")
    public List<ParkingOcupadoDTO> ocupados() {
        return estadisticasService.getOcupados();
    }

    @GetMapping("/ingreso-proyectado")
    public IngresoProyectadoDTO ingresoProyectado() {
        return estadisticasService.getIngresoProyectado();
    }
}