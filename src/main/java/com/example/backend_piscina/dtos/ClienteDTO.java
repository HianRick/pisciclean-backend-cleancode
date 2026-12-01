package com.example.backend_piscina.dtos;
import com.example.backend_piscina.entities.enums.Role;

import java.util.UUID;

public record ClienteDTO(
        UUID id_cliente,
        String login,
        String name,
        String senha,
        String telefone,
        Role role
) {
}

