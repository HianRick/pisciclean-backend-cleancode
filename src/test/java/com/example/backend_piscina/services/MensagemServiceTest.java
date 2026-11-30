package com.example.backend_piscina.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import com.example.backend_piscina.dtos.MensagemCreateDTO;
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
 * Testes de caracterização do MensagemService.
 * Validam as operações de criação e listagem de mensagens
 * centralizadas durante a refatoração do smell CS-03
 * (Alternative Classes with Different Interfaces).
 *
 * Preservam os comportamentos originais dos endpoints
 * JSON e multipart, incluindo as diferenças no tratamento
 * de imagens e na validação do dono da conversa.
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

    private Cliente criarCliente(UUID id) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setLogin("ana@email.com");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");
        return cliente;
    }

    private Conversa criarConversa(UUID idConversa, Cliente dono) {
        Conversa conversa = new Conversa();
        conversa.setIdConversa(idConversa);
        conversa.setDataConversa(LocalDateTime.of(2025, 11, 20, 10, 30));
        conversa.setCliente(dono);
        return conversa;
    }

    @Test
    @DisplayName("criarMensagem lança 'Conversa não encontrada' quando a conversa não existe")
    void criarMensagemConversaInexistente() {
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.empty());

        MensagemInput input = new MensagemInput(
        idConversa, "cliente", "Olá", null);

        assertThatThrownBy(() -> service.criarMensagem(input))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não encontrada");
        verify(mensagemRepository, never()).save(any());
    }

    @Test
    @DisplayName("criarMensagem grava a mensagem com imagem, sem verificar o dono da conversa")
    void criarMensagemGravaComImagemSemVerificarDono() {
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
    @DisplayName("criarMensagem sem imagem devolve imagem nula")
    void criarMensagemSemImagem() {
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
    @DisplayName("listarMensagens converte as mensagens usando o mapper")
    void listarMensagensConverteComMapper() {
        UUID idConversa = UUID.randomUUID();
        byte[] bytes = "foto".getBytes(StandardCharsets.UTF_8);
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(List.of(
                        criarMensagem("cliente", "Olá", null),
                        criarMensagem("bot", "foto recebida", bytes)));

        List<MensagemDTO> resultado = service.listarMensagens(idConversa);

        assertThat(resultado).hasSize(2);
        assertThat(resultado.get(0).conteudo_texto()).isEqualTo("Olá");
        assertThat(resultado.get(0).imagem()).isNull();
        assertThat(resultado.get(1).imagem()).isEqualTo(Base64.getEncoder().encodeToString(bytes));
    }

    @Test
    @DisplayName("listarMensagens não consulta a conversa e devolve lista vazia sem mensagens")
    void listarMensagensNaoConsultaConversa() {
        UUID idConversa = UUID.randomUUID();
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(List.of());

        List<MensagemDTO> resultado = service.listarMensagens(idConversa);

        assertThat(resultado).isEmpty();
        verifyNoInteractions(conversaRepository);
    }

    @Test
    @DisplayName("criarMensagem via JSON lança 'Conversa não encontrada' quando a conversa não existe")
    void criarMensagemJsonConversaInexistente() {
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.empty());
        MensagemCreateDTO dto = new MensagemCreateDTO(UUID.randomUUID(), "cliente", "Olá", null);

        assertThatThrownBy(() -> service.criarMensagem(idConversa, dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não encontrada");
        verify(mensagemRepository, never()).save(any());
    }

    @Test
    @DisplayName("criarMensagem lança 'Conversa não pertence ao cliente' (sem ponto) para outro dono")
    void criarMensagemDeOutroCliente() {
        UUID idConversa = UUID.randomUUID();
        Cliente dono = criarCliente(UUID.randomUUID());
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.of(criarConversa(idConversa, dono)));
        MensagemCreateDTO dto = new MensagemCreateDTO(UUID.randomUUID(), "cliente", "Olá", null);

        assertThatThrownBy(() -> service.criarMensagem(idConversa, dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não pertence ao cliente");
        verify(mensagemRepository, never()).save(any());
    }

    @Test
    @DisplayName("criarMensagem grava remetente, texto e horário e devolve o DTO")
    void criarMensagemGravaEDevolveDto() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        Conversa conversa = criarConversa(idConversa, criarCliente(idCliente));
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.of(conversa));
        when(mensagemRepository.save(any(Mensagem.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        MensagemCreateDTO dto = new MensagemCreateDTO(idCliente, "cliente", "Minha água está verde", null);

        MensagemDTO resultado = service.criarMensagem(idConversa, dto);

        ArgumentCaptor<Mensagem> captor = ArgumentCaptor.forClass(Mensagem.class);
        verify(mensagemRepository).save(captor.capture());
        assertThat(captor.getValue().getConversa()).isSameAs(conversa);
        assertThat(resultado.remetente()).isEqualTo("cliente");
        assertThat(resultado.conteudo_texto()).isEqualTo("Minha água está verde");
        assertThat(resultado.timestamp()).isNotNull();
        assertThat(resultado.imagem()).isNull();
    }

    @Test
    @DisplayName("criarMensagem via JSON ignora a imagem enviada, diferente do multipart")
    void criarMensagemIgnoraImagem() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa))
                .thenReturn(Optional.of(criarConversa(idConversa, criarCliente(idCliente))));
        when(mensagemRepository.save(any(Mensagem.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        String imagemBase64 = Base64.getEncoder().encodeToString("foto".getBytes(StandardCharsets.UTF_8));
        MensagemCreateDTO dto = new MensagemCreateDTO(idCliente, "cliente", "foto da piscina", imagemBase64);

        MensagemDTO resultado = service.criarMensagem(idConversa, dto);

        ArgumentCaptor<Mensagem> captor = ArgumentCaptor.forClass(Mensagem.class);
        verify(mensagemRepository).save(captor.capture());
        assertThat(captor.getValue().getImagem()).isNull();
        assertThat(resultado.imagem()).isNull();
    }

    @Test
    @DisplayName("listarMensagens lança 'Conversa não encontrada' quando a conversa não existe")
    void listarMensagensConversaInexistente() {
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.empty());
        UUID idCliente = UUID.randomUUID();

        assertThatThrownBy(() -> service.listarMensagens(idConversa, idCliente))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não encontrada");
        verify(mensagemRepository, never()).findByConversa_IdConversaOrderByTimestampAsc(any());
    }

    @Test
    @DisplayName("listarMensagens lança 'Conversa não pertence ao cliente' para outro dono")
    void listarMensagensDeOutroCliente() {
        UUID idConversa = UUID.randomUUID();
        Cliente dono = criarCliente(UUID.randomUUID());
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.of(criarConversa(idConversa, dono)));
        UUID outroCliente = UUID.randomUUID();

        assertThatThrownBy(() -> service.listarMensagens(idConversa, outroCliente))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não pertence ao cliente");
        verify(mensagemRepository, never()).findByConversa_IdConversaOrderByTimestampAsc(any());
    }

    @Test
    @DisplayName("listarMensagens converte as mensagens, com a imagem em Base64 quando existe")
    void listarMensagensConverteComImagemEmBase64() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        byte[] bytes = "foto".getBytes(StandardCharsets.UTF_8);
        when(conversaRepository.findById(idConversa))
                .thenReturn(Optional.of(criarConversa(idConversa, criarCliente(idCliente))));
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(List.of(
                        criarMensagem("cliente", "Olá", null),
                        criarMensagem("bot", "foto recebida", bytes)));

        List<MensagemDTO> resultado = service.listarMensagens(idConversa, idCliente);

        assertThat(resultado).hasSize(2);
        assertThat(resultado.get(0).remetente()).isEqualTo("cliente");
        assertThat(resultado.get(0).conteudo_texto()).isEqualTo("Olá");
        assertThat(resultado.get(0).imagem()).isNull();
        assertThat(resultado.get(1).remetente()).isEqualTo("bot");
        assertThat(resultado.get(1).imagem()).isEqualTo(Base64.getEncoder().encodeToString(bytes));
    }
}