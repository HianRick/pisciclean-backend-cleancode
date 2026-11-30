package com.example.backend_piscina.dtos;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MensagemInputTest {

    private final UUID idConversa = UUID.randomUUID();

    @Test
    @DisplayName("equals retorna verdadeiro para o mesmo objeto")
    void equalsMesmoObjeto() {
        MensagemInput input = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{1, 2});

        assertThat(input.equals(input)).isTrue();
    }

    @Test
    @DisplayName("equals retorna verdadeiro para objetos com o mesmo conteúdo")
    void equalsMesmoConteudo() {
        MensagemInput primeiro = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{1, 2});

        MensagemInput segundo = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{1, 2});

        assertThat(primeiro).isEqualTo(segundo);
    }

    @Test
    @DisplayName("equals retorna falso para objetos de tipos diferentes ou nulos")
    void equalsTipoDiferenteOuNulo() {
        MensagemInput input = new MensagemInput(
                idConversa, "cliente", "Olá", null);

        assertThat(input.equals("Outro objeto")).isFalse();
        assertThat(input.equals(null)).isFalse();
    }

    @Test
    @DisplayName("equals retorna falso para IDs de conversa diferentes")
    void equalsIdConversaDiferente() {
        MensagemInput primeiro = new MensagemInput(
                idConversa, "cliente", "Olá", null);

        MensagemInput segundo = new MensagemInput(
                UUID.randomUUID(), "cliente", "Olá", null);

        assertThat(primeiro).isNotEqualTo(segundo);
    }

    @Test
    @DisplayName("equals retorna falso para remetentes diferentes")
    void equalsRemetenteDiferente() {
        MensagemInput primeiro = new MensagemInput(
                idConversa, "cliente", "Olá", null);

        MensagemInput segundo = new MensagemInput(
                idConversa, "bot", "Olá", null);

        assertThat(primeiro).isNotEqualTo(segundo);
    }

    @Test
    @DisplayName("equals retorna falso para textos diferentes")
    void equalsTextoDiferente() {
        MensagemInput primeiro = new MensagemInput(
                idConversa, "cliente", "Olá", null);

        MensagemInput segundo = new MensagemInput(
                idConversa, "cliente", "Outro texto", null);

        assertThat(primeiro).isNotEqualTo(segundo);
    }

    @Test
    @DisplayName("equals retorna falso para imagens com conteúdos diferentes")
    void equalsImagemDiferente() {
        MensagemInput primeiro = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{1, 2});

        MensagemInput segundo = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{3, 4});

        assertThat(primeiro).isNotEqualTo(segundo);
    }

    @Test
    @DisplayName("equals considera iguais objetos sem imagem")
    void equalsImagemNula() {
        MensagemInput primeiro = new MensagemInput(
                idConversa, "cliente", "Olá", null);

        MensagemInput segundo = new MensagemInput(
                idConversa, "cliente", "Olá", null);

        assertThat(primeiro).isEqualTo(segundo);
    }

    @Test
    @DisplayName("hashCode retorna o mesmo valor para objetos iguais")
    void hashCodeMesmoConteudo() {
        MensagemInput primeiro = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{1, 2});

        MensagemInput segundo = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{1, 2});

        assertThat(primeiro.hashCode()).isEqualTo(segundo.hashCode());
    }

    @Test
    @DisplayName("toString apresenta o conteúdo dos campos e da imagem")
    void toStringApresentaConteudo() {
        MensagemInput input = new MensagemInput(
                idConversa, "cliente", "Olá", new byte[]{1, 2});

        assertThat(input.toString())
                .contains(idConversa.toString())
                .contains("remetente=cliente")
                .contains("texto=Olá")
                .contains("imagem=[1, 2]");
    }

    @Test
    @DisplayName("toString apresenta imagem nula quando não existe imagem")
    void toStringImagemNula() {
        MensagemInput input = new MensagemInput(
                idConversa, "cliente", "Olá", null);

        assertThat(input.toString()).contains("imagem=null");
    }
}