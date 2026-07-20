package com.example.parkinglot.service;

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
        parking.setSpaceNumber(parkingDTO.getSpaceNumber());
        parking.setAvailable(parkingDTO.isAvailable());    

          // Save the parking entity to the database

          Parking savedParking = parkingRepository.save(parking);

           // Convert the saved Parking entity back to ParkingDTO

        ParkingDTO savedParkingDTO =new ParkingDTO();
        savedParkingDTO.setIdParking(savedParking.getIdParking());
        savedParkingDTO.setSpaceNumber(savedParking.getSpaceNumber());
        savedParkingDTO.setAvailable(savedParking.isAvailable());

        return savedParkingDTO;
   
    }

    public List<Parking> getAllParkings() { // @GetMapping("/allParking")
        return parkingRepository.findAll();
    }

    public Parking updateUser(Long idParking, Parking parking) {
      
        Parking parkingUpdate = parkingRepository.findById(idParking).orElseThrow(() -> new RuntimeException("User not found"));
        
       parkingUpdate.setIdParking(parking.getIdParking());
       parkingUpdate.setSpaceNumber(parking.getSpaceNumber());
       parkingUpdate.setAvailable(parking.isAvailable());

        return parkingRepository.save(parkingUpdate);
    }

    public void deleteParking(Long idParking) {
        Parking existingParking = parkingRepository.findById(idParking).orElseThrow(() -> new RuntimeException("Parking not found"));
        parkingRepository.delete(existingParking);
    }

    public Parking getParkingById(Long idParking) {
         return parkingRepository.findById(idParking).orElseThrow(() -> new RuntimeException("Id for the Parking is not found"));
    }

    public Parking getParkingSpaceNumber(Integer spaceNumber) { //  @GetMapping("/readSpace/{spaceNumber}")
          return parkingRepository.findBySpaceNumber(spaceNumber).orElseThrow(() -> new RuntimeException("Id for the Parking is not found"));

    }
    
   
    


}
