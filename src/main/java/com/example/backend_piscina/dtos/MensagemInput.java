package com.example.backend_piscina.dtos;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public record MensagemInput(
        UUID idConversa,
        String remetente,
        String texto,
        byte[] imagem
) {
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof MensagemInput other)) {
            return false;
        }

        return Objects.equals(idConversa, other.idConversa)
                && Objects.equals(remetente, other.remetente)
                && Objects.equals(texto, other.texto)
                && Arrays.equals(imagem, other.imagem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idConversa, remetente, texto, Arrays.hashCode(imagem));
    }

    @Override
    public String toString() {
        return "MensagemInput[idConversa=" + idConversa
                + ", remetente=" + remetente
                + ", texto=" + texto
                + ", imagem=" + Arrays.toString(imagem) + "]";
    }
}