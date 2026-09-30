package com.example.parkinglot.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.parkinglot.repository.ParkingRepository;
import com.example.parkinglot.dto.ParkingDTO;
import com.example.parkinglot.entity.Parking;




@Service

public class ParkingService {

    private final ParkingRepository parkingRepository;

    public ParkingService (ParkingRepository parkingRepository){
        this.parkingRepository = parkingRepository;
    }

    public ParkingDTO createParking(ParkingDTO parkingDTO) { //@PostMapping("/createParking")
        // Convert ParkingDTO to Parking entity

        Parking parking =new Parking();
        parking.setIdParking(parkingDTO.getIdParking());
       

          // Save the parking entity to the database

          Parking savedParking = parkingRepository.save(parking);

           // Convert the saved Parking entity back to ParkingDTO

        ParkingDTO savedParkingDTO =new ParkingDTO();
        savedParkingDTO.setIdParking(savedParking.getIdParking());
        

        return savedParkingDTO;
   
    }

    public List<Parking> getAllParkings() { // @GetMapping("/allParking")
        return parkingRepository.findAll();
    }

   

    public Parking getParkingById(Long idParking) {
         return parkingRepository.findById(idParking).orElseThrow(() -> new RuntimeException("Id for the Parking is not found"));
    }

   
    public List<Parking> getAvailableParkings(LocalDateTime checkIn, LocalDateTime checkOut) {
    if (checkIn.isAfter(checkOut)) {
        throw new RuntimeException("The check-in date cannot be later than the check-out date.");
    }
    return parkingRepository.findAvailable(checkIn, checkOut);
}
   
    


}
