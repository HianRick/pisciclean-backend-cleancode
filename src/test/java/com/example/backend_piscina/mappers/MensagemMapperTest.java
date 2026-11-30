package com.example.backend_piscina.mappers;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.backend_piscina.dtos.MensagemCreateDTO;
import com.example.backend_piscina.dtos.MensagemDTO;
import com.example.backend_piscina.entities.Conversa;
import com.example.backend_piscina.entities.Mensagem;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes de caracterização do MensagemMapper (versão original). Protegem os PRs
 * dos smells CS-03 (Alternative Classes) e CS-05 (Duplicate Code), que passam a
 * reutilizar este mapper na conversão de mensagens e imagens em Base64.
 */
class MensagemMapperTest {

    private final MensagemMapper mapper = new MensagemMapper();

    @Test
    @DisplayName("toDTO sem imagem devolve imagem nula")
    void toDtoSemImagem() {
        UUID id = UUID.randomUUID();
        LocalDateTime momento = LocalDateTime.of(2025, 11, 20, 10, 30);
        Mensagem mensagem = new Mensagem();
        mensagem.setId_mensagem(id);
        mensagem.setRemetente("cliente");
        mensagem.setConteudo_texto("Olá");
        mensagem.setTimestamp(momento);

        MensagemDTO dto = mapper.toDTO(mensagem);

        assertThat(dto.id_mensagem()).isEqualTo(id);
        assertThat(dto.remetente()).isEqualTo("cliente");
        assertThat(dto.conteudo_texto()).isEqualTo("Olá");
        assertThat(dto.imagem()).isNull();
        assertThat(dto.timestamp()).isEqualTo(momento);
    }

    @Test
    @DisplayName("toDTO converte a imagem para Base64")
    void toDtoConverteImagemParaBase64() {
        byte[] bytes = "bytes-da-imagem".getBytes(StandardCharsets.UTF_8);
        Mensagem mensagem = new Mensagem();
        mensagem.setImagem(bytes);

        MensagemDTO dto = mapper.toDTO(mensagem);

        assertThat(dto.imagem()).isEqualTo(Base64.getEncoder().encodeToString(bytes));
    }

    @Test
    @DisplayName("toEntity sem imagem preenche a mensagem e carimba o horário atual")
    void toEntitySemImagem() {
        Conversa conversa = new Conversa();
        conversa.setIdConversa(UUID.randomUUID());
        MensagemCreateDTO dto = new MensagemCreateDTO(UUID.randomUUID(), "cliente", "Olá", null);
        LocalDateTime antes = LocalDateTime.now();

        Mensagem mensagem = mapper.toEntity(dto, conversa);
        LocalDateTime depois = LocalDateTime.now();

        assertThat(mensagem.getConversa()).isSameAs(conversa);
        assertThat(mensagem.getRemetente()).isEqualTo("cliente");
        assertThat(mensagem.getConteudo_texto()).isEqualTo("Olá");
        assertThat(mensagem.getImagem()).isNull();
        assertThat(mensagem.getTimestamp()).isBetween(antes, depois);
    }

    @Test
    @DisplayName("toEntity decodifica a imagem recebida em Base64")
    void toEntityDecodificaImagem() {
        byte[] bytes = "bytes-da-imagem".getBytes(StandardCharsets.UTF_8);
        String base64 = Base64.getEncoder().encodeToString(bytes);
        MensagemCreateDTO dto = new MensagemCreateDTO(UUID.randomUUID(), "cliente", "foto", base64);

        Mensagem mensagem = mapper.toEntity(dto, new Conversa());

        assertThat(mensagem.getImagem()).isEqualTo(bytes);
    }
}
