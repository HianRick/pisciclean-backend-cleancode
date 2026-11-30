package com.example.backend_piscina.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.backend_piscina.dtos.ConversaCreateDTO;
import com.example.backend_piscina.dtos.ConversaDTO;
import com.example.backend_piscina.dtos.MensagemCreateDTO;
import com.example.backend_piscina.dtos.MensagemDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.Conversa;
import com.example.backend_piscina.entities.Mensagem;
import com.example.backend_piscina.mappers.ConversaMapper;
import com.example.backend_piscina.repositories.ClienteRepository;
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
import com.example.backend_piscina.mappers.ClienteMapper;
import com.example.backend_piscina.mappers.MensagemMapper;

/**
 * Testes de caracterização do ConversaService (versão original). Protegem os
 * PRs dos smells CS-03 (Alternative Classes), CS-04 (Shotgun Surgery), CS-05
 * (Duplicate Code), CS-06 (Dead Code) e CS-09 (Message Chains).
 *
 * <p>Registram também as diferenças em relação ao MensagemService: aqui a
 * mensagem exige o dono da conversa e IGNORA a imagem enviada.
 */
@ExtendWith(MockitoExtension.class)
class ConversaServiceTest {

    @Mock
    private ConversaRepository conversaRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private MensagemRepository mensagemRepository;

    private ConversaService service;

    @BeforeEach
    void setUp() {
        MensagemService mensagemService = new MensagemService(
                mensagemRepository,
                conversaRepository,
                new MensagemMapper());

        service = new ConversaService(
                conversaRepository,
                clienteRepository,
                new ConversaMapper(new ClienteMapper()),
                mensagemService);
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
    @DisplayName("criarConversa grava a conversa do cliente com a data atual e devolve o DTO")
    void criarConversaGravaEDevolveDto() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(criarCliente(idCliente)));
        when(conversaRepository.save(any(Conversa.class))).thenAnswer(invocation -> {
            Conversa conversa = invocation.getArgument(0);
            conversa.setIdConversa(idConversa);
            return conversa;
        });

        ConversaDTO dto = service.criarConversa(new ConversaCreateDTO(idCliente));

        assertThat(dto.idConversa()).isEqualTo(idConversa);
        assertThat(dto.data_conversa()).isNotNull();
        assertThat(dto.cliente().id()).isEqualTo(idCliente);
        assertThat(dto.cliente().login()).isEqualTo("ana@email.com");
        assertThat(dto.cliente().name()).isEqualTo("Ana");
        assertThat(dto.cliente().telefone()).isEqualTo("11999990000");
    }

    @Test
    @DisplayName("criarConversa lança 'Cliente não encontrado' quando o cliente não existe")
    void criarConversaClienteInexistente() {
        UUID idCliente = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.empty());
        ConversaCreateDTO dto = new ConversaCreateDTO(idCliente);

        assertThatThrownBy(() -> service.criarConversa(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Cliente não encontrado");
        verify(conversaRepository, never()).save(any());
    }

    @Test
    @DisplayName("ultimaConversa lança 'Cliente não encontrado.' (com ponto) quando o cliente não existe")
    void ultimaConversaClienteInexistente() {
        UUID idCliente = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.ultimaConversa(idCliente))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Cliente não encontrado.");
    }

    @Test
    @DisplayName("ultimaConversa devolve null quando o cliente não tem conversas")
    void ultimaConversaSemConversasDevolveNull() {
        UUID idCliente = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(criarCliente(idCliente)));
        when(conversaRepository.findByCliente_IdClienteOrderByDataConversaDesc(idCliente))
                .thenReturn(List.of());

        assertThat(service.ultimaConversa(idCliente)).isNull();
    }

    @Test
    @DisplayName("ultimaConversa devolve a primeira da lista (a mais recente)")
    void ultimaConversaDevolveAPrimeiraDaLista() {
        UUID idCliente = UUID.randomUUID();
        Cliente cliente = criarCliente(idCliente);
        UUID maisRecente = UUID.randomUUID();
        UUID maisAntiga = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(cliente));
        when(conversaRepository.findByCliente_IdClienteOrderByDataConversaDesc(idCliente))
                .thenReturn(List.of(criarConversa(maisRecente, cliente), criarConversa(maisAntiga, cliente)));

        ConversaDTO dto = service.ultimaConversa(idCliente);

        assertThat(dto.idConversa()).isEqualTo(maisRecente);
        assertThat(dto.cliente().id()).isEqualTo(idCliente);
        assertThat(dto.cliente().name()).isEqualTo("Ana");
    }

    @Test
    @DisplayName("salvarMensagem lança 'Conversa não encontrada' quando a conversa não existe")
    void salvarMensagemConversaInexistente() {
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.empty());
        MensagemCreateDTO dto = new MensagemCreateDTO(UUID.randomUUID(), "cliente", "Olá", null);

        assertThatThrownBy(() -> service.salvarMensagem(idConversa, dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não encontrada");
        verify(mensagemRepository, never()).save(any());
    }

    @Test
    @DisplayName("salvarMensagem lança 'Conversa não pertence ao cliente' (sem ponto) para outro dono")
    void salvarMensagemDeOutroCliente() {
        UUID idConversa = UUID.randomUUID();
        Cliente dono = criarCliente(UUID.randomUUID());
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.of(criarConversa(idConversa, dono)));
        MensagemCreateDTO dto = new MensagemCreateDTO(UUID.randomUUID(), "cliente", "Olá", null);

        assertThatThrownBy(() -> service.salvarMensagem(idConversa, dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não pertence ao cliente");
        verify(mensagemRepository, never()).save(any());
    }

    @Test
    @DisplayName("salvarMensagem grava remetente, texto e horário e devolve o DTO")
    void salvarMensagemGravaEDevolveDto() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        Conversa conversa = criarConversa(idConversa, criarCliente(idCliente));
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.of(conversa));
        when(mensagemRepository.save(any(Mensagem.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        MensagemCreateDTO dto = new MensagemCreateDTO(idCliente, "cliente", "Minha água está verde", null);

        MensagemDTO resultado = service.salvarMensagem(idConversa, dto);

        ArgumentCaptor<Mensagem> captor = ArgumentCaptor.forClass(Mensagem.class);
        verify(mensagemRepository).save(captor.capture());
        assertThat(captor.getValue().getConversa()).isSameAs(conversa);
        assertThat(resultado.remetente()).isEqualTo("cliente");
        assertThat(resultado.conteudo_texto()).isEqualTo("Minha água está verde");
        assertThat(resultado.timestamp()).isNotNull();
        assertThat(resultado.imagem()).isNull();
    }

    @Test
    @DisplayName("salvarMensagem IGNORA a imagem enviada (diferente do MensagemService)")
    void salvarMensagemIgnoraImagem() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        when(conversaRepository.findById(idConversa))
                .thenReturn(Optional.of(criarConversa(idConversa, criarCliente(idCliente))));
        when(mensagemRepository.save(any(Mensagem.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        String imagemBase64 = Base64.getEncoder().encodeToString("foto".getBytes(StandardCharsets.UTF_8));
        MensagemCreateDTO dto = new MensagemCreateDTO(idCliente, "cliente", "foto da piscina", imagemBase64);

        MensagemDTO resultado = service.salvarMensagem(idConversa, dto);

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
