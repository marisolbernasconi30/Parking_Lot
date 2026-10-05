package com.example.parkinglot.controller;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.example.parkinglot.entity.Reserve;
import com.example.parkinglot.entity.User;
import com.example.parkinglot.repository.ReserveRepository;
import com.example.parkinglot.repository.UserRepository;
 
@RestController
@RequestMapping("/clientes")
public class ClienteController {
 
    private final UserRepository userRepository;
    private final ReserveRepository reserveRepository;
 
    public ClienteController(UserRepository userRepository, ReserveRepository reserveRepository) {
        this.userRepository = userRepository;
        this.reserveRepository = reserveRepository;
    }
 
    @GetMapping("/vehiclePlate/{vehiclePlate}")
    public ResponseEntity<User> getByVehiclePlate(@PathVariable String vehiclePlate) {
        return userRepository.findByVehiclePlate(vehiclePlate)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    @GetMapping
    public List<User> listarClientes() {
        return userRepository.findByActivoTrue();
    }
 
    @GetMapping("/baja")
    public List<User> listarClientesInactivos() {
        return userRepository.findByActivoFalse();
    }
 
    @PostMapping
    public ResponseEntity<User> crearCliente(@RequestBody User cliente) {
        cliente.setActivo(true);
        cliente.setFechaAltaCliente(java.time.LocalDate.now());
        User guardado = userRepository.save(cliente);
        return ResponseEntity.status(201).body(guardado);
    }
 
    // NUEVO: clientes con un vehículo DENTRO del estacionamiento en este momento
    // (tienen una reserva no cancelada con checkIn <= ahora <= checkOut)
    @GetMapping("/con-vehiculo-activo")
    public List<User> clientesConVehiculoActivo() {
        LocalDateTime ahora = LocalDateTime.now();
        return reserveRepository.findOcupadosAhora(ahora).stream()
                .map(Reserve::getUser)
                .filter(User::isActivo)
                .distinct()
                .collect(Collectors.toList());
    }
 
    // NUEVO: clientes vigentes que AHORA MISMO no tienen un vehículo adentro
    // (pueden hacer una reserva nueva)
    @GetMapping("/sin-vehiculo-activo")
    public List<User> clientesSinVehiculoActivo() {
        LocalDateTime ahora = LocalDateTime.now();
        List<Long> idsConVehiculo = reserveRepository.findOcupadosAhora(ahora).stream()
                .map(r -> r.getUser().getIdUser())
                .collect(Collectors.toList());
 
        return userRepository.findByActivoTrue().stream()
                .filter(u -> !idsConVehiculo.contains(u.getIdUser()))
                .collect(Collectors.toList());
    }
}