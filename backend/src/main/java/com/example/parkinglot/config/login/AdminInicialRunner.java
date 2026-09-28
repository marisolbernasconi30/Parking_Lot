package com.example.parkinglot.config.login;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.parkinglot.entity.enums.login.Role;
import com.example.parkinglot.entity.login.Usuario;
import com.example.parkinglot.repository.login.UsuarioRepository;

@Component
public class AdminInicialRunner implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInicialRunner(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        boolean existeAdmin = usuarioRepository.findAll().stream()
                .anyMatch(u -> u.getRole() == Role.ADMIN);

        if (!existeAdmin) {
           Usuario admin = Usuario.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("cambiar123"))
                    .firstname("Administrador")
                    .lastname("Sistema")
                    .role(Role.ADMIN)
                    .build();
            usuarioRepository.save(admin);
            System.out.println("Usuario ADMIN inicial creado: admin / cambiar123");
        }
    }
}
