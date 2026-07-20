package com.example.parkinglot.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.parkinglot.entity.User;
import com.example.parkinglot.repository.UserRepository;
import com.example.parkinglot.dto.UserDTO;



@Service


public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO createUser(UserDTO userDTO) {
        // Convert UserDTO to User entity
        User user = new User();
        user.setIdUser(userDTO.getIdUser());
        user.setName(userDTO.getName());
        user.setLastname(userDTO.getLastname());
        user.setPhone(userDTO.getPhone());
        user.setVehiclePlate(userDTO.getVehiclePlate());

        // Save the user entity to the database
        User savedUser = userRepository.save(user);

        // Convert the saved User entity back to UserDTO
        UserDTO savedUserDTO = new UserDTO();
        savedUserDTO.setIdUser(savedUser.getIdUser());
        savedUserDTO.setName(savedUser.getName());
        savedUserDTO.setLastname(savedUser.getLastname());
        savedUserDTO.setPhone(savedUser.getPhone());
        savedUserDTO.setVehiclePlate(savedUser.getVehiclePlate());

        return savedUserDTO;
    }

    public List<User> getAllUsers() { //@GetMapping("/all")
        return userRepository.findAll();
    }

    public User getUserById(Long idUser) { //@GetMapping("/readId/{idUser}")
        return userRepository.findById(idUser).orElseThrow(() -> new RuntimeException("Id for User not found"));
    }

    public User getUserByVehiclePlate(String vehiclePlate) { //@GetMapping("/readVehiclePlate/{vehiclePlate}")
        return userRepository.findByVehiclePlate(vehiclePlate).orElseThrow(() -> new RuntimeException("VehiclePlate for user not found"));
    }

    public String updateUser(Long idUser, User user) { //  @PutMapping("/update/{idUser}")
        User existingUser = userRepository.findById(idUser).orElseThrow(() -> new RuntimeException("User not found"));
        existingUser.setName(user.getName());
        existingUser.setLastname(user.getLastname());
        existingUser.setPhone(user.getPhone());
        existingUser.setVehiclePlate(user.getVehiclePlate());
        userRepository.save(existingUser);
        return "User updated successfully";
    }

    public void deleteUser(Long idUser) {
        User existingUser = userRepository.findById(idUser).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(existingUser);
    }

   

}