package com.example.backend_piscina.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.backend_piscina.dtos.ConversaCreateDTO;
import com.example.backend_piscina.dtos.ConversaDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.Conversa;
import com.example.backend_piscina.entities.Mensagem;
import com.example.backend_piscina.mappers.ClienteMapper;
import com.example.backend_piscina.mappers.ConversaMapper;
import com.example.backend_piscina.repositories.ClienteRepository;
import com.example.backend_piscina.repositories.ConversaRepository;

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

    private ConversaService service;

    @BeforeEach
    void setUp() {
        service = new ConversaService(
                conversaRepository,
                clienteRepository,
                new ConversaMapper(new ClienteMapper()));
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
}
