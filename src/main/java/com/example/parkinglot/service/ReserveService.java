package com.example.parkinglot.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.parkinglot.entity.Reserve;
import com.example.parkinglot.dto.ReserveDTO;
import com.example.parkinglot.repository.ReserveRepository;

@Service


public class ReserveService {

    private final ReserveRepository reserveRepository;

    public ReserveService(ReserveRepository reserveRepository){
        this.reserveRepository = reserveRepository;
    }


    public ReserveDTO create(ReserveDTO reserveDTO) { // @PostMapping("/createReserve")
       
    // Convert PaymentDTO to Payment entity
        Reserve reserve = new Reserve();
        reserve.setIdReserve(reserveDTO.getIdReserve());
        reserve.setUser(reserveDTO.getUser());
        reserve.setParking(reserveDTO.getParking());
        reserve.setCheckIn(reserveDTO.getCheckIn());
        reserve.setCheckOut(reserveDTO.getCheckOut());
        reserve.setActive(reserveDTO.isActive());

    // Save the payment entity to the database
        Reserve saveReserve = reserveRepository.save(reserve);

    // Convert the saved Payment entity back to PaymentDTO
        ReserveDTO reserveSaveDTO = new ReserveDTO();
        reserveSaveDTO.setIdReserve(saveReserve.getIdReserve());
        reserveSaveDTO.setUser(saveReserve.getUser());
        reserveSaveDTO.setParking(saveReserve.getParking());
        reserveSaveDTO.setCheckIn(saveReserve.getCheckIn());
        reserveSaveDTO.setCheckOut(saveReserve.getCheckOut());
        reserveSaveDTO.setActive(saveReserve.isActive());

        return reserveSaveDTO;
    }


    public List<Reserve> listAllReserve() { //@GetMapping("/allReserve")
       return reserveRepository.findAll();
    }


    public Reserve update(Long idReserve, Reserve reserve) { //  @PutMapping ("/updateReserve/ {idReserve}")
       
        Reserve reserveUpdate = reserveRepository.findById(idReserve).orElseThrow(() -> new RuntimeException("User not found"));
         
        reserveUpdate.setIdReserve(reserve.getIdReserve());
        reserveUpdate.setUser(reserve.getUser());
        reserveUpdate.setParking(reserve.getParking());
        reserveUpdate.setCheckIn(reserve.getCheckIn());
        reserveUpdate.setCheckOut(reserve.getCheckOut());
        reserveUpdate.setActive(reserve.isActive());

        return reserveRepository.save(reserveUpdate);
    }


    public void deleteReserve(Long idReserve) { //@DeleteMapping("/delete/{idReserve}")
        Reserve existingReserve = reserveRepository.findById(idReserve).orElseThrow(() -> new RuntimeException("Reserve not found"));
        reserveRepository.delete(existingReserve);
    }


    public Reserve getReserveById(Long idReserve) {
         return reserveRepository.findById(idReserve).orElseThrow(() -> new RuntimeException("Id for Reserve not found"));
    
    }


    public Reserve getParkingById(Long idParking) { //@GetMapping("/readParkingId/{idParking}")
         return reserveRepository.findById(idParking).orElseThrow(() -> new RuntimeException("IdParking for Reserve not found"));
    }


    public Reserve listAllAvailableTrue(boolean isAvailable) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listAllAvailableTrue'");
    }


    public Reserve listAllAvailableFalse(boolean isAvailable) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listAllAvailableFalse'");
    }


    
    
}
