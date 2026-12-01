package com.example.backend_piscina.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import com.example.backend_piscina.dtos.ClienteCadastroDTO;
import com.example.backend_piscina.dtos.ClienteDTO;
import com.example.backend_piscina.dtos.ClienteLoginDTO;
import com.example.backend_piscina.dtos.ClienteLoginRequestDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.enums.Role;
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
import com.example.backend_piscina.dtos.ClienteCadastroOutputDTO;

/**
 * Testes de caracterização do ClienteService.
 * Utiliza o ClienteMapper real e simula o repositório e o PasswordEncoder.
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

    private Cliente criarCliente(UUID id) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setLogin("ana@email.com");
        cliente.setSenha("senhaAntiga");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");
        return cliente;
    }

    private ClienteDTO criarDto(String senha, String name, String telefone, Role role) {
        return new ClienteDTO(null, "bia@email.com", name, senha, telefone, role);
    }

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

    @Test
    @DisplayName("login válido devolve os dados do cliente")
    void loginValidoDevolveDto() {
        UUID id = UUID.randomUUID();

        when(clienteRepository.findByLoginAndSenha("ana@email.com", "senhaAntiga"))
                .thenReturn(Optional.of(criarCliente(id)));

        Optional<ClienteLoginDTO> resultado = service.login(
                new ClienteLoginRequestDTO("ana@email.com", "senhaAntiga"));

        assertThat(resultado).isPresent();

        ClienteLoginDTO dto = resultado.orElseThrow();

        assertThat(dto.getIdCliente()).isEqualTo(id);
        assertThat(dto.getName()).isEqualTo("Ana");
        assertThat(dto.getLogin()).isEqualTo("USER");
        assertThat(dto.getRole()).isEqualTo("ana@email.com");
    }

    @Test
    @DisplayName("login inválido devolve Optional vazio")
    void loginInvalidoDevolveVazio() {
        when(clienteRepository.findByLoginAndSenha("ana@email.com", "errada"))
                .thenReturn(Optional.empty());

        Optional<ClienteLoginDTO> resultado = service.login(
                new ClienteLoginRequestDTO("ana@email.com", "errada"));

        assertThat(resultado).isEmpty();
    }

    @Test
    @DisplayName("cadastrarCliente sem login lança exceção")
    void cadastrarSemLogin() {
        ClienteCadastroDTO dto = new ClienteCadastroDTO(
                null, null, "123456", "Ana", "11", Role.USER);

        assertThatThrownBy(() -> service.cadastrarCliente(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Login e senha são obrigatórios");

        verify(clienteRepository, never()).save(any());
    }

    @Test
    @DisplayName("cadastrarCliente sem senha lança exceção")
    void cadastrarSemSenha() {
        ClienteCadastroDTO dto = new ClienteCadastroDTO(
                null, "ana@email.com", null, "Ana", "11", Role.USER);

        assertThatThrownBy(() -> service.cadastrarCliente(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Login e senha são obrigatórios");

        verify(clienteRepository, never()).save(any());
    }

    @Test
    @DisplayName("cadastrarCliente preserva os dados e utiliza USER como papel padrão")
    void cadastrarClienteComRolePadrao() {
        ClienteCadastroDTO dto = new ClienteCadastroDTO(
                null, "ana@email.com", "123456", "Ana", "11", null);

        when(clienteRepository.save(any(Cliente.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ClienteCadastroOutputDTO resultado = service.cadastrarCliente(dto);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteRepository).save(captor.capture());

        Cliente salvo = captor.getValue();

        assertThat(salvo.getLogin()).isEqualTo("ana@email.com");
        assertThat(salvo.getSenha()).isEqualTo("123456");
        assertThat(salvo.getName()).isEqualTo("Ana");
        assertThat(salvo.getTelefone()).isEqualTo("11");
        assertThat(salvo.getRole()).isEqualTo(Role.USER);
        assertThat(resultado.role()).isEqualTo(Role.USER);

        verify(passwordEncoder, never()).encode(any());
    }

    @Test
    @DisplayName("cadastrarCliente mantém o papel ADMIN informado")
    void cadastrarClienteComRoleAdmin() {
        ClienteCadastroDTO dto = new ClienteCadastroDTO(
                null, "admin@email.com", "123456", "Admin", "11", Role.ADMIN);

        when(clienteRepository.save(any(Cliente.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ClienteCadastroOutputDTO resultado = service.cadastrarCliente(dto);

        assertThat(resultado.role()).isEqualTo(Role.ADMIN);
    }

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