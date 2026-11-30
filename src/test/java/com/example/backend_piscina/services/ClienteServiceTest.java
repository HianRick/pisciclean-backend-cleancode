package com.example.backend_piscina.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import com.example.backend_piscina.dtos.ClienteDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.mappers.ClienteMapper;
import com.example.backend_piscina.repositories.ClienteRepository;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Testes de caracterização do ClienteService (versão original). Protegem os
 * PRs dos smells CS-02 (Primitive Obsession), CS-06 (Dead Code) e CS-08
 * (Inappropriate Intimacy).
 *
 * <p>Usa o ClienteMapper real; simula o repositório e o PasswordEncoder.
 */
@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private ClienteService service;

    @BeforeEach
    void setUp() {
        service = new ClienteService(new ClienteMapper(), clienteRepository, passwordEncoder);
    }

    // ---------- helpers ----------

    private Cliente criarCliente(UUID id) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setLogin("ana@email.com");
        cliente.setSenha("senhaAntiga");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");
        return cliente;
    }

    private ClienteDTO criarDto(String senha, String name, String telefone, String role) {
        return new ClienteDTO(null, "bia@email.com", name, senha, telefone, role);
    }

    // ---------- consultas ----------

    @Test
    @DisplayName("getAllCliente devolve a página convertida para ClienteOutputDTO")
    void getAllClienteConverteAPagina() {
        UUID id = UUID.randomUUID();
        Pageable pageable = PageRequest.of(0, 10);
        Page<Cliente> pagina = new PageImpl<>(List.of(criarCliente(id)), pageable, 1);
        when(clienteRepository.findAll(pageable)).thenReturn(pagina);

        Page<ClienteOutputDTO> resultado = service.getAllCliente(pageable);

        assertThat(resultado.getContent()).hasSize(1);
        ClienteOutputDTO dto = resultado.getContent().get(0);
        assertThat(dto.id()).isEqualTo(id);
        assertThat(dto.login()).isEqualTo("ana@email.com");
        assertThat(dto.name()).isEqualTo("Ana");
        assertThat(dto.telefone()).isEqualTo("11999990000");
    }

    @Test
    @DisplayName("getClienteById devolve o cliente sem expor a senha")
    void getClienteByIdRetornaDto() {
        UUID id = UUID.randomUUID();
        when(clienteRepository.findById(id)).thenReturn(Optional.of(criarCliente(id)));

        ClienteOutputDTO dto = service.getClienteById(id);

        assertThat(dto.id()).isEqualTo(id);
        assertThat(dto.name()).isEqualTo("Ana");
    }

    @Test
    @DisplayName("getClienteById lança 'O cliente não existe' quando não encontra")
    void getClienteByIdNaoEncontrado() {
        UUID id = UUID.randomUUID();
        when(clienteRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getClienteById(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("O cliente não existe");
    }

    // ---------- createCliente ----------

    @Test
    @DisplayName("createCliente grava a senha criptografada e o papel padrão USER")
    void createClienteCriptografaSenhaEUsaRoleUser() {
        when(passwordEncoder.encode("123456")).thenReturn("HASH");

        ClienteOutputDTO saida = service.createCliente(
                criarDto("123456", "Bia", "11888880000", null));

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteRepository).save(captor.capture());
        Cliente salvo = captor.getValue();
        assertThat(salvo.getLogin()).isEqualTo("bia@email.com");
        assertThat(salvo.getSenha()).isEqualTo("HASH");
        assertThat(salvo.getName()).isEqualTo("Bia");
        assertThat(salvo.getTelefone()).isEqualTo("11888880000");
        assertThat(salvo.getRole()).isEqualTo("USER");
        assertThat(saida.login()).isEqualTo("bia@email.com");
        assertThat(saida.name()).isEqualTo("Bia");
    }

    @Test
    @DisplayName("createCliente mantém o papel informado")
    void createClienteMantemRoleInformada() {
        when(passwordEncoder.encode("123456")).thenReturn("HASH");

        service.createCliente(criarDto("123456", "Bia", "11888880000", "ADMIN"));

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteRepository).save(captor.capture());
        assertThat(captor.getValue().getRole()).isEqualTo("ADMIN");
    }

    @Test
    @DisplayName("createCliente aceita qualquer texto como papel (Primitive Obsession, CS-02)")
    void createClienteAceitaQualquerTextoComoRole() {
        when(passwordEncoder.encode("123456")).thenReturn("HASH");

        service.createCliente(criarDto("123456", "Bia", "11888880000", "QUALQUER_COISA"));

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteRepository).save(captor.capture());
        assertThat(captor.getValue().getRole()).isEqualTo("QUALQUER_COISA");
    }

    // ---------- updateCliente ----------

    @Test
    @DisplayName("updateCliente lança 'O cliente não existe' quando não encontra")
    void updateClienteNaoEncontrado() {
        UUID id = UUID.randomUUID();
        when(clienteRepository.findById(id)).thenReturn(Optional.empty());
        ClienteDTO dto = criarDto("nova", "Novo", "11", null);

        assertThatThrownBy(() -> service.updateCliente(id, dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("O cliente não existe");
        verify(clienteRepository, never()).save(any());
    }

    @Test
    @DisplayName("updateCliente altera nome, telefone e senha (criptografada)")
    void updateClienteAlteraCampos() {
        UUID id = UUID.randomUUID();
        Cliente existente = criarCliente(id);
        when(clienteRepository.findById(id)).thenReturn(Optional.of(existente));
        when(passwordEncoder.encode("novaSenha")).thenReturn("HASH_NOVO");

        ClienteOutputDTO saida = service.updateCliente(
                id, criarDto("novaSenha", "Ana Maria", "11777770000", null));

        assertThat(existente.getSenha()).isEqualTo("HASH_NOVO");
        assertThat(existente.getName()).isEqualTo("Ana Maria");
        assertThat(existente.getTelefone()).isEqualTo("11777770000");
        assertThat(saida.name()).isEqualTo("Ana Maria");
        verify(clienteRepository).save(existente);
    }

    @Test
    @DisplayName("updateCliente com senha em branco e campos nulos não altera nada")
    void updateClienteIgnoraSenhaEmBrancoECamposNulos() {
        UUID id = UUID.randomUUID();
        Cliente existente = criarCliente(id);
        when(clienteRepository.findById(id)).thenReturn(Optional.of(existente));

        service.updateCliente(id, criarDto("   ", null, null, null));

        assertThat(existente.getSenha()).isEqualTo("senhaAntiga");
        assertThat(existente.getName()).isEqualTo("Ana");
        assertThat(existente.getTelefone()).isEqualTo("11999990000");
        verify(passwordEncoder, never()).encode(any());
        verify(clienteRepository).save(existente);
    }

    // ---------- deleteCliente ----------

    @Test
    @DisplayName("deleteCliente só consulta o cliente e NÃO apaga nada (defeito conhecido)")
    void deleteClienteNaoApagaNada() {
        UUID id = UUID.randomUUID();
        when(clienteRepository.findById(id)).thenReturn(Optional.of(criarCliente(id)));

        service.deleteCliente(id);

        verify(clienteRepository).findById(id);
        verifyNoMoreInteractions(clienteRepository);
    }

    @Test
    @DisplayName("deleteCliente lança 'Cliente não encontrado' quando não existe")
    void deleteClienteNaoEncontrado() {
        UUID id = UUID.randomUUID();
        when(clienteRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.deleteCliente(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Cliente não encontrado");
    }
}
