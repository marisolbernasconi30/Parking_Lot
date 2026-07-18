package com.example.parkinglot.service;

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

   

}