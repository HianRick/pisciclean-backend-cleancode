package com.example.backend_piscina.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.example.backend_piscina.dtos.MensagemDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.Conversa;
import com.example.backend_piscina.entities.Mensagem;
import com.example.backend_piscina.mappers.MensagemMapper;
import com.example.backend_piscina.repositories.ConversaRepository;
import com.example.backend_piscina.repositories.MensagemRepository;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.backend_piscina.dtos.MensagemInput;

/**
 * Testes de caracterização do MensagemService (versão original). Protegem o PR
 * do smell CS-03 (Alternative Classes with Different Interfaces), que unifica
 * as operações de mensagem em um único serviço.
 *
 * <p>Registram as diferenças em relação ao ConversaService: aqui a mensagem
 * ACEITA imagem e NÃO verifica o dono da conversa.
 */
@ExtendWith(MockitoExtension.class)
class MensagemServiceTest {

    @Mock
    private MensagemRepository mensagemRepository;

    @Mock
    private ConversaRepository conversaRepository;

    private MensagemService service;

    @BeforeEach
    void setUp() {
        service = new MensagemService(mensagemRepository, conversaRepository, new MensagemMapper());
    }

    private Conversa criarConversa(UUID idConversa) {
        Cliente dono = new Cliente();
        dono.setIdCliente(UUID.randomUUID());
        Conversa conversa = new Conversa();
        conversa.setIdConversa(idConversa);
        conversa.setCliente(dono);
        return conversa;
    }

    private Mensagem criarMensagem(String remetente, String texto, byte[] imagem) {
        Mensagem mensagem = new Mensagem();
        mensagem.setId_mensagem(UUID.randomUUID());
        mensagem.setRemetente(remetente);
        mensagem.setConteudo_texto(texto);
        mensagem.setImagem(imagem);
        mensagem.setTimestamp(LocalDateTime.of(2025, 11, 20, 10, 31));
        return mensagem;
    }

    @Test
    @DisplayName("createMensagem lança 'Conversa não encontrada' quando a conversa não existe")
    void createMensagemConversaInexistente() {
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.empty()); 

        assertThatThrownBy(() -> service.criarMensagem(
                new MensagemInput(idConversa, "cliente", "Olá", null)))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não encontrada");
        verify(mensagemRepository, never()).save(any());
    }

    @Test
    @DisplayName("createMensagem grava a mensagem com imagem, sem verificar o dono da conversa")
    void createMensagemGravaComImagemSemVerificarDono() {
        UUID idConversa = UUID.randomUUID();
        Conversa conversa = criarConversa(idConversa);
        byte[] bytes = "foto".getBytes(StandardCharsets.UTF_8);
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.of(conversa));
        when(mensagemRepository.save(any(Mensagem.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        MensagemDTO dto = service.criarMensagem(
                new MensagemInput(idConversa, "cliente", "foto da piscina", bytes));

        ArgumentCaptor<Mensagem> captor = ArgumentCaptor.forClass(Mensagem.class);
        verify(mensagemRepository).save(captor.capture());
        assertThat(captor.getValue().getConversa()).isSameAs(conversa);
        assertThat(captor.getValue().getTimestamp()).isNotNull();
        assertThat(dto.remetente()).isEqualTo("cliente");
        assertThat(dto.conteudo_texto()).isEqualTo("foto da piscina");
        assertThat(dto.imagem()).isEqualTo(Base64.getEncoder().encodeToString(bytes));
    }

    @Test
    @DisplayName("createMensagem sem imagem devolve imagem nula")
    void createMensagemSemImagem() {
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.of(criarConversa(idConversa)));
        when(mensagemRepository.save(any(Mensagem.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        MensagemDTO dto = service.criarMensagem(
                new MensagemInput(idConversa, "bot", "Tente aplicar cloro", null));

        assertThat(dto.imagem()).isNull();
        assertThat(dto.remetente()).isEqualTo("bot");
    }

    @Test
    @DisplayName("getMensagensByConversa converte as mensagens usando o mapper")
    void getMensagensByConversaConverteComMapper() {
        UUID idConversa = UUID.randomUUID();
        byte[] bytes = "foto".getBytes(StandardCharsets.UTF_8);
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(List.of(
                        criarMensagem("cliente", "Olá", null),
                        criarMensagem("bot", "foto recebida", bytes)));

        List<MensagemDTO> resultado = service.getMensagensByConversa(idConversa);

        assertThat(resultado).hasSize(2);
        assertThat(resultado.get(0).conteudo_texto()).isEqualTo("Olá");
        assertThat(resultado.get(0).imagem()).isNull();
        assertThat(resultado.get(1).imagem()).isEqualTo(Base64.getEncoder().encodeToString(bytes));
    }

    @Test
    @DisplayName("getMensagensByConversa não consulta a conversa e devolve lista vazia sem mensagens")
    void getMensagensByConversaNaoConsultaConversa() {
        UUID idConversa = UUID.randomUUID();
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(List.of());

        List<MensagemDTO> resultado = service.getMensagensByConversa(idConversa);

        assertThat(resultado).isEmpty();
        verifyNoInteractions(conversaRepository);
    }
}
