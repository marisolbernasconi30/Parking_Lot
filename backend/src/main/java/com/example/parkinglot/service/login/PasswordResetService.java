package com.example.parkinglot.service.login;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.parkinglot.entity.login.PasswordResetToken;
import com.example.parkinglot.entity.login.Usuario;
import com.example.parkinglot.exception.TokenExpiradoException;
import com.example.parkinglot.exception.TokenInvalidoException;
import com.example.parkinglot.repository.login.PasswordResetTokenRepository;
import com.example.parkinglot.repository.login.UsuarioRepository;

@Service
public class PasswordResetService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final MailService mailService;

    public PasswordResetService(UsuarioRepository usuarioRepository,
            PasswordResetTokenRepository tokenRepository,
            PasswordEncoder passwordEncoder,
            MailService mailService) {
        this.usuarioRepository = usuarioRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailService = mailService;
    }

    @Transactional
    public void solicitarReset(String email) {

        Optional<Usuario> userOpt = usuarioRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            return;
        }

        Usuario usuario = userOpt.get();

        tokenRepository.deleteByUsuario(usuario);
        tokenRepository.flush(); // ← esta es la línea nueva

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = new PasswordResetToken(
                token, usuario, LocalDateTime.now().plusMinutes(30));

        tokenRepository.save(resetToken);

        mailService.enviarEmailReset(usuario.getEmail(), token);
    }

    @Transactional
    public void resetearPassword(String token, String nuevaPassword) {

        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new TokenInvalidoException("El link no es válido o ya fue usado."));

        if (resetToken.getFechaExpiracion().isBefore(LocalDateTime.now())) {
            tokenRepository.delete(resetToken);
            throw new TokenExpiradoException("El link expiró. Solicitá uno nuevo.");
        }

        Usuario usuario = resetToken.getUsuario();
        usuario.setpassword(passwordEncoder.encode(nuevaPassword));
        usuarioRepository.save(usuario);

        tokenRepository.delete(resetToken);
    }
}