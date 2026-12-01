package com.example.backend_piscina.dtos;

public record ClienteLoginRequestDTO(
        String login,
        String senha
) {
}