package com.example.parkinglot.repository.login;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.parkinglot.entity.login.PasswordResetToken;
import com.example.parkinglot.entity.login.Usuario;


public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
    void deleteByUsuario(Usuario usuario);
}
