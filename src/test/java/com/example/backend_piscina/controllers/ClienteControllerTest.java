package com.example.backend_piscina.controllers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.backend_piscina.dtos.ClienteDTO;
import com.example.backend_piscina.dtos.ClienteLoginDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.repositories.ClienteRepository;
import com.example.backend_piscina.services.ClienteService;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/**
 * Testes de caracterização do ClienteController (versão original), SEM subir o
 * Spring: o controller é instanciado direto, com serviço e repositório
 * simulados. Protegem o PR do smell CS-08 (Inappropriate Intimacy), que move o
 * login e o cadastro do controller para o serviço e passa a usar DTOs.
 *
 * <p>Registram os defeitos conhecidos: o cadastro devolve a entidade com a
 * senha, a senha é gravada em texto puro e, no login, os campos "login" e
 * "role" saem trocados.
 */
@ExtendWith(MockitoExtension.class)
class ClienteControllerTest {

    @Mock
    private ClienteService clienteService;

    @Mock
    private ClienteRepository clienteRepository;

    private ClienteController controller;

    @BeforeEach
    void setUp() {
        controller = new ClienteController(clienteService, clienteRepository);
    }

    private Cliente criarCliente(UUID id) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setLogin("ana@email.com");
        cliente.setSenha("123456");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");
        return cliente;
    }

    // ---------- login ----------

    @Test
    @DisplayName("login válido devolve 200 com os dados do cliente (campos login e role trocados)")
    void loginValidoDevolve200() {
        UUID id = UUID.randomUUID();
        when(clienteRepository.findByLoginAndSenha("ana@email.com", "123456"))
                .thenReturn(Optional.of(criarCliente(id)));

        ResponseEntity<ClienteLoginDTO> resposta = controller.login(
                Map.of("login", "ana@email.com", "senha", "123456"));

        assertThat(resposta.getStatusCode().value()).isEqualTo(200);
        ClienteLoginDTO dto = resposta.getBody();
        assertThat(dto.getIdCliente()).isEqualTo(id);
        assertThat(dto.getName()).isEqualTo("Ana");
        // Defeito conhecido: o controller passa role no lugar de login e vice-versa.
        assertThat(dto.getLogin()).isEqualTo("USER");
        assertThat(dto.getRole()).isEqualTo("ana@email.com");
    }

    @Test
    @DisplayName("login com credenciais inválidas devolve 401 sem corpo")
    void loginInvalidoDevolve401() {
        when(clienteRepository.findByLoginAndSenha("ana@email.com", "errada"))
                .thenReturn(Optional.empty());

        ResponseEntity<ClienteLoginDTO> resposta = controller.login(
                Map.of("login", "ana@email.com", "senha", "errada"));

        assertThat(resposta.getStatusCode().value()).isEqualTo(401);
        assertThat(resposta.getBody()).isNull();
    }

    // ---------- cadastrarCliente ----------

    @Test
    @DisplayName("cadastrarCliente sem login devolve 400 com mensagem de erro")
    void cadastrarSemLoginDevolve400() {
        Cliente cliente = new Cliente();
        cliente.setSenha("123456");

        ResponseEntity<?> resposta = controller.cadastrarCliente(cliente);

        assertThat(resposta.getStatusCode().value()).isEqualTo(400);
        assertThat(resposta.getBody()).isEqualTo(Map.of("error", "Login e senha são obrigatórios"));
        verify(clienteRepository, never()).save(any());
    }

    @Test
    @DisplayName("cadastrarCliente sem senha devolve 400 com mensagem de erro")
    void cadastrarSemSenhaDevolve400() {
        Cliente cliente = new Cliente();
        cliente.setLogin("ana@email.com");

        ResponseEntity<?> resposta = controller.cadastrarCliente(cliente);

        assertThat(resposta.getStatusCode().value()).isEqualTo(400);
        assertThat(resposta.getBody()).isEqualTo(Map.of("error", "Login e senha são obrigatórios"));
        verify(clienteRepository, never()).save(any());
    }

    @Test
    @DisplayName("cadastrarCliente grava a entidade como veio (senha em texto puro) e a devolve com 201")
    void cadastrarValidoGravaSenhaEmTextoPuroEDevolveEntidade() {
        Cliente cliente = criarCliente(null);
        when(clienteRepository.save(cliente)).thenReturn(cliente);

        ResponseEntity<?> resposta = controller.cadastrarCliente(cliente);

        assertThat(resposta.getStatusCode().value()).isEqualTo(201);
        assertThat(resposta.getBody()).isSameAs(cliente);
        // Defeitos conhecidos: senha sem criptografia e devolvida na resposta.
        assertThat(((Cliente) resposta.getBody()).getSenha()).isEqualTo("123456");
        verify(clienteRepository).save(cliente);
    }

    // ---------- deleteCliente ----------

    @Test
    @DisplayName("deleteCliente devolve 200 com a mensagem de sucesso")
    void deleteDevolve200ComMensagem() {
        UUID id = UUID.randomUUID();

        ResponseEntity<?> resposta = controller.deleteCliente(id);

        assertThat(resposta.getStatusCode().value()).isEqualTo(200);
        assertThat(resposta.getBody()).isEqualTo("Cliente apagado com sucesso.");
        verify(clienteService).deleteCliente(id);
    }

    @Test
    @DisplayName("deleteCliente devolve 400 com a mensagem do erro quando o serviço falha")
    void deleteComErroDevolve400() {
        UUID id = UUID.randomUUID();
        doThrow(new RuntimeException("Cliente não encontrado")).when(clienteService).deleteCliente(id);

        ResponseEntity<?> resposta = controller.deleteCliente(id);

        assertThat(resposta.getStatusCode().value()).isEqualTo(400);
        assertThat(resposta.getBody()).isEqualTo("Cliente não encontrado");
    }

    // ---------- delegações ao serviço ----------

    @Test
    @DisplayName("getAllCliente delega ao serviço")
    void getAllClienteDelegaAoServico() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<ClienteOutputDTO> pagina = new PageImpl<>(
                List.of(new ClienteOutputDTO(UUID.randomUUID(), "ana@email.com", "Ana", "11")),
                pageable, 1);
        when(clienteService.getAllCliente(pageable)).thenReturn(pagina);

        assertThat(controller.getAllCliente(pageable)).isSameAs(pagina);
    }

    @Test
    @DisplayName("getClienteById delega ao serviço")
    void getClienteByIdDelegaAoServico() {
        UUID id = UUID.randomUUID();
        ClienteOutputDTO dto = new ClienteOutputDTO(id, "ana@email.com", "Ana", "11");
        when(clienteService.getClienteById(id)).thenReturn(dto);

        assertThat(controller.getClienteById(id)).isSameAs(dto);
    }

    @Test
    @DisplayName("updateCliente delega ao serviço")
    void updateClienteDelegaAoServico() {
        UUID id = UUID.randomUUID();
        ClienteDTO entrada = new ClienteDTO(null, "ana@email.com", "Ana Maria", null, "11", null);
        ClienteOutputDTO saida = new ClienteOutputDTO(id, "ana@email.com", "Ana Maria", "11");
        when(clienteService.updateCliente(id, entrada)).thenReturn(saida);

        assertThat(controller.updateCliente(id, entrada)).isSameAs(saida);
        verify(clienteService).updateCliente(id, entrada);
    }
}
