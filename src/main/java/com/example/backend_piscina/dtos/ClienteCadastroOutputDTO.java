package com.example.backend_piscina.dtos;

import java.util.UUID;

import com.example.backend_piscina.entities.enums.Role;

public record ClienteCadastroOutputDTO(
        UUID idCliente,
        String login,
        String name,
        String telefone,
        Role role
) {
}