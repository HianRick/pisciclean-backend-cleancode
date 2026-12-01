package com.example.backend_piscina.dtos;

import java.util.UUID;

import com.example.backend_piscina.entities.enums.Role;

public record ClienteCadastroDTO(
        UUID idCliente,
        String login,
        String senha,
        String name,
        String telefone,
        Role role
) {
    public ClienteCadastroDTO {
        if (role == null) {
            role = Role.USER;
        }
    }
}