package com.example.parkinglot.dto.login;

import com.example.parkinglot.entity.enums.login.Role;
import com.example.parkinglot.entity.login.Usuario;

public class UsuarioResponseDTO {
    private Long id;
    private String username;
    private String firstname;
    private String lastname;
    private Role role;
    private boolean activo;

    public UsuarioResponseDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.username = usuario.getusername();
        this.firstname = usuario.getfirstname();
        this.lastname = usuario.getlastname();
        this.role = usuario.getRole();
        this.activo = usuario.isActivo();
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public Role getRole() {
        return role;
    }

    public boolean isActivo() {
        return activo;
    }
}