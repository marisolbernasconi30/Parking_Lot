
package com.example.parkinglot.controller;

import com.appointment.example.dto.UserDTO;
import com.appointment.example.entity.User;
import org.springframework.web.bind.annotation.*;
import com.appointment.example.service.UserService;
import java.util.List;



@RestController
@RequestMapping("/usuarios")
public class ParkingController {

    private final ParkingService parkingService;

    //armamos el contructor
    public ParkingController(ParkingService parkingService){
        this.parkingService=parkingService;
    }

    //armamos los endpoints

    //este es para CREAR EL USUARIO
    @PostMapping("/createUser")
    public ParkingDTO create(@RequestBody ParkingDTO parkingDTO){
        return parkingService.createUser(parkingDTO);
    }

//ESTO YA ES NUEVO 

 @GetMapping ("/CitasList") //me lista TODAS LAS CITAS ¿TODAS ? O SEA, ACTIVAS E INACTIVAS
 public List<Parking> listarCitas(){
     return parkingService.listar();
 }

 // CITAS PENDIENTES 

@GetMapping("/baja")
    public List<User> listarCitaBaja(){
        return parkingService.listar();
    }

// Devuelve la lista de tareas NO COMPLETADAS, TAREAS ACTIVAS, TAREAS PENDIENTES A HACER
    @GetMapping("/alta")
    public List<Parking> listarCitaHecha(){
        return parkingService.listar();
    }

    @GetMapping("/{id}") //ME TRAE LA TAREA POR ID 
    public User getCitaById(@PathVariable Long id) {
        return parkingService.getCitaById(id);
    }


 // 5) puedo eliminar de la faz de la tierra esa CITA //METODO DELETE 

    @DeleteMapping("/eliminar/{id}")
    public void deleteCita(@PathVariable Long id) {
       parkingService.deleteCita(id);
    }


    @PutMapping("/{id}/done") //ESTE ES EL METODO PARA COMPLETAR LA CITA, O SEA, PASARLA DE TRUE A FALSE
    public Parking doneCita(@PathVariable Long id){
        return parkingService.doneCita(id);
    }


    //puedo editar el contenido de  esa cita // METODO PUT 

    @PutMapping("/modificar/{id}")
    public Parking updateCita(@PathVariable Long id, @RequestBody User user){
        return parkingService.update(id, user);
    }

}