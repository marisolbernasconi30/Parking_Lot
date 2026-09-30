package com.example.parkinglot.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.parkinglot.entity.Reserve;
import com.example.parkinglot.dto.ReserveDTO;
import com.example.parkinglot.repository.ReserveRepository;
import com.example.parkinglot.repository.UserRepository;
import com.example.parkinglot.entity.User;
import com.example.parkinglot.entity.Parking;
//import jakarta.transaction.Transactional;

@Service

public class ReserveService {

    private final ReserveRepository reserveRepository;
    private final UserRepository userRepository; // repository de la entidad User (clientes)

    public ReserveService(ReserveRepository reserveRepository, UserRepository userRepository) {
        this.reserveRepository = reserveRepository;
        this.userRepository = userRepository;
    }

    public ReserveDTO create(ReserveDTO reserveDTO) {

        Parking parking = reserveDTO.getParking();
        User user = userRepository.findById(reserveDTO.getUser().getIdUser())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        if (!user.isActivo()) {
            throw new RuntimeException("The client is not active");
        }

        // Check if the check-in date is later than the check-out date
        if (reserveDTO.getCheckIn().isAfter(reserveDTO.getCheckOut())) {
            throw new RuntimeException(
                    "The check-in date cannot be later than the check-out date.");
        }

        // Check if this parking is already reserved
        if (reserveRepository.existsOverlappingReservation(

                parking.getIdParking(),
                reserveDTO.getCheckIn(), // i add this into the verification, and dont work
                reserveDTO.getCheckOut())) {
            // reserveDTO.setActive(false); //i add this into the verification
            throw new RuntimeException("This parking is already reserved");
        }

        Reserve reserve = new Reserve();

        reserve.setParking(parking);
        reserve.setUser(user);
        reserve.setCheckIn(reserveDTO.getCheckIn());
        reserve.setCheckOut(reserveDTO.getCheckOut());
        reserve.setActive(true);

        reserveRepository.save(reserve);

        ReserveDTO reserveSaveDTO = new ReserveDTO();

        reserveSaveDTO.setIdReserve(reserve.getIdReserve());
        reserveSaveDTO.setUser(reserve.getUser());
        reserveSaveDTO.setParking(reserve.getParking());
        reserveSaveDTO.setCheckIn(reserve.getCheckIn());
        reserveSaveDTO.setCheckOut(reserve.getCheckOut());
        reserveSaveDTO.setActive(reserve.isActive());

        return reserveSaveDTO;
    }

    public List<Reserve> listAllReserve() { // @GetMapping("/allReserve")
        return reserveRepository.findAll();
    }

    public Reserve update(Long idReserve, Reserve reserve) {
        Reserve reserveUpdate = reserveRepository.findById(idReserve)
                .orElseThrow(() -> new RuntimeException("Reserve not found"));

        if (reserve.getCheckIn().isAfter(reserve.getCheckOut())
                || reserve.getCheckIn().isEqual(reserve.getCheckOut())) {
            throw new IllegalArgumentException("El check-in no puede ser igual o posterior al check-out.");
        }

        reserveUpdate.setUser(reserve.getUser());
        reserveUpdate.setParking(reserve.getParking());
        reserveUpdate.setCheckIn(reserve.getCheckIn());
        reserveUpdate.setCheckOut(reserve.getCheckOut());
        reserveUpdate.setActive(reserve.isActive());

        return reserveRepository.save(reserveUpdate);
    }

    // it is only a logical delete method, so, it doesn´t returns a Payment isPaid
    // true, just only Reserve isActive false, and i can see this
    public boolean deleteReserve(Long idReserve) { // @DeleteMapping("/delete/{idReserve}") //FUNCIONA
        return reserveRepository.findById(idReserve).map(reserve -> {
            reserve.setActive(false);
            reserveRepository.save(reserve);
            return true;
        }).orElse(false);

    }

    public Reserve getReserveById(Long idReserve) {
        return reserveRepository.findById(idReserve)
                .orElseThrow(() -> new RuntimeException("Id for Reserve not found"));

    }

    public Reserve getParkingById(Long idParking) { // @GetMapping("/readParkingId/{idParking}")
        return reserveRepository.findByParking_IdParking(idParking)
                .orElseThrow(() -> new RuntimeException("IdParking for Reserve not found"));
    }

    public List<Reserve> getReservesByUser(Long idUser) {
    return reserveRepository.findByUser_IdUser(idUser);
}

}
