package com.example.backend_piscina.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.backend_piscina.dtos.ServicoCreateDTO;
import com.example.backend_piscina.dtos.ServicoDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.Conversa;
import com.example.backend_piscina.entities.Mensagem;
import com.example.backend_piscina.entities.Servico;
import com.example.backend_piscina.entities.enums.StatusServico;
import com.example.backend_piscina.mappers.ServicoMapper;
import com.example.backend_piscina.repositories.ClienteRepository;
import com.example.backend_piscina.repositories.ConversaRepository;
import com.example.backend_piscina.repositories.MensagemRepository;
import com.example.backend_piscina.repositories.ServicoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

/**
 * Testes de caracterização do ServicoService: registram o comportamento ATUAL
 * (versão original), inclusive regras estranhas, para proteger as refatorações
 * dos smells CS-01 (Large Class), CS-05 (Duplicate Code), CS-06 (Dead Code),
 * CS-07 (Comments) e CS-09 (Message Chains).
 *
 * <p>Usa o ServicoMapper real (é uma classe simples, sem dependências) e
 * simula apenas os repositórios.
 */
@ExtendWith(MockitoExtension.class)
class ServicoServiceTest {

    @Mock
    private ServicoRepository servicoRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ConversaRepository conversaRepository;

    @Mock
    private MensagemRepository mensagemRepository;

    private ServicoService service;

    @BeforeEach
    void setUp() {
        service = new ServicoService(
                servicoRepository,
                clienteRepository,
                new ServicoMapper(),
                conversaRepository,
                mensagemRepository);
    }

    // ---------- helpers ----------

    private Cliente criarCliente(UUID id) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setLogin("ana@email.com");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");
        return cliente;
    }

    private Servico criarServico(UUID id, Cliente cliente) {
        Servico servico = new Servico(false, "Limpar piscina", "Rua A, 10", cliente);
        servico.setIdServico(id);
        return servico;
    }

    private ServicoCreateDTO criarCreateDto(UUID idCliente, UUID idConversa) {
        ServicoCreateDTO dto = new ServicoCreateDTO();
        ReflectionTestUtils.setField(dto, "descricao", "Água verde");
        ReflectionTestUtils.setField(dto, "endereco", "Rua B, 20");
        ReflectionTestUtils.setField(dto, "idCliente", idCliente);
        ReflectionTestUtils.setField(dto, "idConversa", idConversa);
        return dto;
    }

    private Conversa criarConversa(UUID idConversa, Cliente dono) {
        Conversa conversa = new Conversa();
        conversa.setIdConversa(idConversa);
        conversa.setCliente(dono);
        return conversa;
    }

    private Mensagem criarMensagem(String remetente, String texto) {
        Mensagem mensagem = new Mensagem();
        mensagem.setRemetente(remetente);
        mensagem.setConteudo_texto(texto);
        return mensagem;
    }

    private void salvarRetornandoOArgumento() {
        when(servicoRepository.save(any(Servico.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    // ---------- consultas ----------

    @Test
    @DisplayName("getById retorna o serviço quando existe")
    void getByIdRetornaServico() {
        UUID id = UUID.randomUUID();
        Servico servico = criarServico(id, criarCliente(UUID.randomUUID()));
        when(servicoRepository.findById(id)).thenReturn(Optional.of(servico));

        assertThat(service.getById(id)).isSameAs(servico);
    }

    @Test
    @DisplayName("getById lança RuntimeException quando não existe")
    void getByIdNaoEncontrado() {
        UUID id = UUID.randomUUID();
        when(servicoRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Serviço não encontrado");
    }

    @Test
    @DisplayName("listarTodos converte cada serviço em DTO com status e cliente")
    void listarTodosConverteParaDto() {
        UUID idCliente = UUID.randomUUID();
        Servico servico = criarServico(UUID.randomUUID(), criarCliente(idCliente));
        when(servicoRepository.findAll()).thenReturn(List.of(servico));

        List<ServicoDTO> resultado = service.listarTodos();

        assertThat(resultado).hasSize(1);
        ServicoDTO dto = resultado.get(0);
        assertThat(dto.getDescricao()).isEqualTo("Limpar piscina");
        assertThat(dto.getEndereco()).isEqualTo("Rua A, 10");
        assertThat(dto.getStatus()).isEqualTo(StatusServico.PENDENTE);
        assertThat(dto.isConcluido()).isFalse();
        assertThat(dto.getIdConversa()).isNull();
        assertThat(dto.getCliente().id()).isEqualTo(idCliente);
        assertThat(dto.getCliente().name()).isEqualTo("Ana");
    }

    @Test
    @DisplayName("listarPorCliente usa a consulta ordenada do repositório")
    void listarPorClienteUsaConsultaOrdenada() {
        UUID idCliente = UUID.randomUUID();
        Servico servico = criarServico(UUID.randomUUID(), criarCliente(idCliente));
        when(servicoRepository.findByCliente_IdClienteOrderByConcluidoAscIdServicoDesc(idCliente))
                .thenReturn(List.of(servico));

        List<ServicoDTO> resultado = service.listarPorCliente(idCliente);

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getCliente().id()).isEqualTo(idCliente);
    }

    @Test
    @DisplayName("getDTOById devolve o DTO do serviço encontrado")
    void getDtoByIdRetornaDto() {
        UUID id = UUID.randomUUID();
        Servico servico = criarServico(id, criarCliente(UUID.randomUUID()));
        when(servicoRepository.findById(id)).thenReturn(Optional.of(servico));

        ServicoDTO dto = service.getDTOById(id);

        assertThat(dto.getIdServico()).isEqualTo(id);
        assertThat(dto.getStatus()).isEqualTo(StatusServico.PENDENTE);
    }

    // ---------- create ----------

    @Test
    @DisplayName("create sem conversa grava o serviço como PENDENTE e sem resumo")
    void createSemConversaGravaPendente() {
        UUID idCliente = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(criarCliente(idCliente)));
        salvarRetornandoOArgumento();

        ServicoDTO dto = service.create(criarCreateDto(idCliente, null));

        assertThat(dto.getStatus()).isEqualTo(StatusServico.PENDENTE);
        assertThat(dto.isConcluido()).isFalse();
        assertThat(dto.getDescricao()).isEqualTo("Água verde");
        assertThat(dto.getEndereco()).isEqualTo("Rua B, 20");
        assertThat(dto.getIdConversa()).isNull();
        assertThat(dto.getResumoChat()).isNull();
        verify(conversaRepository, never()).findById(any());
    }

    @Test
    @DisplayName("create com cliente inexistente lança 'Cliente não encontrado'")
    void createClienteInexistente() {
        UUID idCliente = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.empty());
        ServicoCreateDTO dto = criarCreateDto(idCliente, null);

        assertThatThrownBy(() -> service.create(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Cliente não encontrado");
        verify(servicoRepository, never()).save(any());
    }

    @Test
    @DisplayName("create com conversa inexistente lança 'Conversa não encontrada.'")
    void createConversaInexistente() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(criarCliente(idCliente)));
        when(conversaRepository.findById(idConversa)).thenReturn(Optional.empty());
        ServicoCreateDTO dto = criarCreateDto(idCliente, idConversa);

        assertThatThrownBy(() -> service.create(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não encontrada.");
        verify(servicoRepository, never()).save(any());
    }

    @Test
    @DisplayName("create com conversa de outro cliente lança 'Conversa não pertence ao cliente.'")
    void createConversaDeOutroCliente() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        Cliente outroCliente = criarCliente(UUID.randomUUID());
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(criarCliente(idCliente)));
        when(conversaRepository.findById(idConversa))
                .thenReturn(Optional.of(criarConversa(idConversa, outroCliente)));
        ServicoCreateDTO dto = criarCreateDto(idCliente, idConversa);

        assertThatThrownBy(() -> service.create(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Conversa não pertence ao cliente.");
        verify(servicoRepository, never()).save(any());
    }

    @Test
    @DisplayName("create com conversa válida anexa a conversa e gera o resumo do chat")
    void createComConversaGeraResumo() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        Cliente cliente = criarCliente(idCliente);
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(cliente));
        when(conversaRepository.findById(idConversa))
                .thenReturn(Optional.of(criarConversa(idConversa, cliente)));
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(List.of(
                        criarMensagem("cliente", "Minha água está verde"),
                        criarMensagem("bot", "Tente aplicar cloro"),
                        criarMensagem(null, null)));
        salvarRetornandoOArgumento();

        ServicoDTO dto = service.create(criarCreateDto(idCliente, idConversa));

        assertThat(dto.getIdConversa()).isEqualTo(idConversa);
        assertThat(dto.getResumoChat()).isEqualTo(
                "cliente: Minha água está verde\n"
                        + "bot: Tente aplicar cloro\n"
                        + "desconhecido: \n");
    }

    @Test
    @DisplayName("resumo do chat considera apenas as 30 últimas mensagens")
    void resumoUsaApenasUltimas30Mensagens() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        Cliente cliente = criarCliente(idCliente);
        List<Mensagem> mensagens = new ArrayList<>();
        for (int i = 0; i < 35; i++) {
            mensagens.add(criarMensagem("user", "msg" + i));
        }
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(cliente));
        when(conversaRepository.findById(idConversa))
                .thenReturn(Optional.of(criarConversa(idConversa, cliente)));
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(mensagens);
        salvarRetornandoOArgumento();

        String resumo = service.create(criarCreateDto(idCliente, idConversa)).getResumoChat();

        assertThat(resumo).startsWith("user: msg5\n");
        assertThat(resumo).doesNotContain("user: msg4\n");
        assertThat(resumo).endsWith("user: msg34\n");
        assertThat(resumo.split("\n")).hasSize(30);
    }

    @Test
    @DisplayName("resumo maior que 2500 caracteres é cortado e termina com '...'")
    void resumoLongoEhTruncado() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        Cliente cliente = criarCliente(idCliente);
        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(cliente));
        when(conversaRepository.findById(idConversa))
                .thenReturn(Optional.of(criarConversa(idConversa, cliente)));
        when(mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa))
                .thenReturn(List.of(criarMensagem("user", "a".repeat(3000))));
        salvarRetornandoOArgumento();

        String resumo = service.create(criarCreateDto(idCliente, idConversa)).getResumoChat();

        assertThat(resumo).hasSize(2503);
        assertThat(resumo).endsWith("...");
    }

    // ---------- status ----------

    @Test
    @DisplayName("updateConcluidoDTO(true) marca o serviço como CONCLUIDO")
    void updateConcluidoTrueMarcaConcluido() {
        UUID id = UUID.randomUUID();
        Servico servico = criarServico(id, criarCliente(UUID.randomUUID()));
        when(servicoRepository.findById(id)).thenReturn(Optional.of(servico));
        salvarRetornandoOArgumento();

        ServicoDTO dto = service.updateConcluidoDTO(id, true);

        assertThat(dto.getStatus()).isEqualTo(StatusServico.CONCLUIDO);
        assertThat(dto.isConcluido()).isTrue();
    }

    @Test
    @DisplayName("updateConcluidoDTO(false) volta o serviço para PENDENTE, mesmo se estava AGENDADO")
    void updateConcluidoFalseVoltaParaPendente() {
        UUID id = UUID.randomUUID();
        Servico servico = criarServico(id, criarCliente(UUID.randomUUID()));
        servico.setStatus(StatusServico.AGENDADO);
        when(servicoRepository.findById(id)).thenReturn(Optional.of(servico));
        salvarRetornandoOArgumento();

        ServicoDTO dto = service.updateConcluidoDTO(id, false);

        assertThat(dto.getStatus()).isEqualTo(StatusServico.PENDENTE);
        assertThat(dto.isConcluido()).isFalse();
    }

    @Test
    @DisplayName("atualizarStatusDTO altera o status e mantém 'concluido' coerente")
    void atualizarStatusDtoAlteraStatus() {
        UUID id = UUID.randomUUID();
        Servico servico = criarServico(id, criarCliente(UUID.randomUUID()));
        when(servicoRepository.findById(id)).thenReturn(Optional.of(servico));
        salvarRetornandoOArgumento();

        ServicoDTO agendado = service.atualizarStatusDTO(id, StatusServico.AGENDADO);
        assertThat(agendado.getStatus()).isEqualTo(StatusServico.AGENDADO);
        assertThat(agendado.isConcluido()).isFalse();

        ServicoDTO concluido = service.atualizarStatusDTO(id, StatusServico.CONCLUIDO);
        assertThat(concluido.getStatus()).isEqualTo(StatusServico.CONCLUIDO);
        assertThat(concluido.isConcluido()).isTrue();
    }

    @Test
    @DisplayName("atualizarStatusDTO com status nulo lança 'Status inválido' e não grava")
    void atualizarStatusDtoComStatusNulo() {
        UUID id = UUID.randomUUID();
        Servico servico = criarServico(id, criarCliente(UUID.randomUUID()));
        when(servicoRepository.findById(id)).thenReturn(Optional.of(servico));

        assertThatThrownBy(() -> service.atualizarStatusDTO(id, null))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Status inválido");
        verify(servicoRepository, never()).save(any());
    }
}
