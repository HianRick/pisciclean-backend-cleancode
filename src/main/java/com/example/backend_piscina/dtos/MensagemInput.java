package com.example.backend_piscina.dtos;

import java.util.UUID;

public record MensagemInput(
        UUID idConversa,
        String remetente,
        String texto,
        byte[] imagem
) {}