package com.example.parkinglot.repository.login;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.parkinglot.entity.login.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario, Long>  {
     public Optional<Usuario> findByUsername (String username);

    Optional<Usuario> findByEmail(String email); 
}
