package com.example.parkinglot.controller.login;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.parkinglot.dto.login.UsuarioCreateDTO;
import com.example.parkinglot.dto.login.UsuarioResponseDTO;
import com.example.parkinglot.dto.login.UsuarioUpdateDTO;
import com.example.parkinglot.service.login.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UserController {

    private final UsuarioService usuarioService;

    public UserController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<UsuarioResponseDTO> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UsuarioResponseDTO obtenerPorId(@PathVariable Long id) {
        return usuarioService.obtenerPorId(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public UsuarioResponseDTO crear(@RequestBody UsuarioCreateDTO dto) {
        return usuarioService.crear(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UsuarioResponseDTO actualizar(@PathVariable Long id, @RequestBody UsuarioUpdateDTO dto) {
        return usuarioService.actualizar(id, dto);
    }

    @PutMapping("/{id}/baja")
    @PreAuthorize("hasAuthority('ADMIN')")
    public void darDeBaja(@PathVariable Long id) {
        usuarioService.darDeBaja(id);
    }
}