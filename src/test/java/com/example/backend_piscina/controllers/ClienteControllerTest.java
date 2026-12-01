package com.example.backend_piscina.controllers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.backend_piscina.dtos.ClienteCadastroDTO;
import com.example.backend_piscina.dtos.ClienteDTO;
import com.example.backend_piscina.dtos.ClienteLoginDTO;
import com.example.backend_piscina.dtos.ClienteLoginRequestDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.enums.Role;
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
import com.example.backend_piscina.dtos.ClienteCadastroOutputDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Testes de caracterização do ClienteController.
 * Verificam os retornos HTTP e a delegação das operações ao ClienteService.
 */
@ExtendWith(MockitoExtension.class)
class ClienteControllerTest {

    @Mock
    private ClienteService clienteService;

    private ClienteController controller;

    @BeforeEach
    void setUp() {
        controller = new ClienteController(clienteService);
    }

    @Test
    @DisplayName("login válido devolve 200 com os dados do cliente")
    void loginValidoDevolve200() {
        UUID id = UUID.randomUUID();

        ClienteLoginRequestDTO entrada = new ClienteLoginRequestDTO(
                "ana@email.com", "123456");

        ClienteLoginDTO saida = new ClienteLoginDTO(
                id, "Ana", "USER", "ana@email.com");

        when(clienteService.login(entrada)).thenReturn(Optional.of(saida));

        ResponseEntity<ClienteLoginDTO> resposta = controller.login(entrada);

        assertThat(resposta.getStatusCode().value()).isEqualTo(200);
        assertThat(resposta.getBody()).isSameAs(saida);

        verify(clienteService).login(entrada);
    }

    @Test
    @DisplayName("login com credenciais inválidas devolve 401 sem corpo")
    void loginInvalidoDevolve401() {
        ClienteLoginRequestDTO entrada = new ClienteLoginRequestDTO(
                "ana@email.com", "errada");

        when(clienteService.login(entrada)).thenReturn(Optional.empty());

        ResponseEntity<ClienteLoginDTO> resposta = controller.login(entrada);

        assertThat(resposta.getStatusCode().value()).isEqualTo(401);
        assertThat(resposta.getBody()).isNull();

        verify(clienteService).login(entrada);
    }

    @Test
    @DisplayName("cadastrarCliente sem login devolve 400 com mensagem de erro")
    void cadastrarSemLoginDevolve400() {
        ClienteCadastroDTO entrada = new ClienteCadastroDTO(
                null, null, "123456", "Ana", "11", Role.USER);

        when(clienteService.cadastrarCliente(entrada))
                .thenThrow(new IllegalArgumentException("Login e senha são obrigatórios"));

        ResponseEntity<?> resposta = controller.cadastrarCliente(entrada);

        assertThat(resposta.getStatusCode().value()).isEqualTo(400);
        assertThat(resposta.getBody())
                .isEqualTo(Map.of("error", "Login e senha são obrigatórios"));

        verify(clienteService).cadastrarCliente(entrada);
    }

    @Test
    @DisplayName("cadastrarCliente sem senha devolve 400 com mensagem de erro")
    void cadastrarSemSenhaDevolve400() {
        ClienteCadastroDTO entrada = new ClienteCadastroDTO(
                null, "ana@email.com", null, "Ana", "11", Role.USER);

        when(clienteService.cadastrarCliente(entrada))
                .thenThrow(new IllegalArgumentException("Login e senha são obrigatórios"));

        ResponseEntity<?> resposta = controller.cadastrarCliente(entrada);

        assertThat(resposta.getStatusCode().value()).isEqualTo(400);
        assertThat(resposta.getBody())
                .isEqualTo(Map.of("error", "Login e senha são obrigatórios"));

        verify(clienteService).cadastrarCliente(entrada);
    }

        @Test
        @DisplayName("cadastrarCliente válido devolve DTO sem senha com 201")
        void cadastrarValidoDevolve201() throws Exception {
        ClienteCadastroDTO entrada = new ClienteCadastroDTO(
                null, "ana@email.com", "123456", "Ana", "11", Role.USER);

        ClienteCadastroOutputDTO saida = new ClienteCadastroOutputDTO(
                UUID.randomUUID(), "ana@email.com", "Ana", "11", Role.USER);

        when(clienteService.cadastrarCliente(entrada)).thenReturn(saida);

        ResponseEntity<?> resposta = controller.cadastrarCliente(entrada);

        assertThat(resposta.getStatusCode().value()).isEqualTo(201);
        assertThat(resposta.getBody()).isSameAs(saida);

        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(resposta.getBody());

        assertThat(objectMapper.readTree(json).has("senha")).isFalse();

        verify(clienteService).cadastrarCliente(entrada);
        }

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

        doThrow(new RuntimeException("Cliente não encontrado"))
                .when(clienteService).deleteCliente(id);

        ResponseEntity<?> resposta = controller.deleteCliente(id);

        assertThat(resposta.getStatusCode().value()).isEqualTo(400);
        assertThat(resposta.getBody()).isEqualTo("Cliente não encontrado");
    }

    @Test
    @DisplayName("getAllCliente delega ao serviço")
    void getAllClienteDelegaAoServico() {
        Pageable pageable = PageRequest.of(0, 10);

        Page<ClienteOutputDTO> pagina = new PageImpl<>(
                List.of(new ClienteOutputDTO(
                        UUID.randomUUID(), "ana@email.com", "Ana", "11")),
                pageable, 1);

        when(clienteService.getAllCliente(pageable)).thenReturn(pagina);

        assertThat(controller.getAllCliente(pageable)).isSameAs(pagina);
    }

    @Test
    @DisplayName("getClienteById delega ao serviço")
    void getClienteByIdDelegaAoServico() {
        UUID id = UUID.randomUUID();

        ClienteOutputDTO dto = new ClienteOutputDTO(
                id, "ana@email.com", "Ana", "11");

        when(clienteService.getClienteById(id)).thenReturn(dto);

        assertThat(controller.getClienteById(id)).isSameAs(dto);
    }

    @Test
    @DisplayName("updateCliente delega ao serviço")
    void updateClienteDelegaAoServico() {
        UUID id = UUID.randomUUID();

        ClienteDTO entrada = new ClienteDTO(
                null, "ana@email.com", "Ana Maria", null, "11", null);

        ClienteOutputDTO saida = new ClienteOutputDTO(
                id, "ana@email.com", "Ana Maria", "11");

        when(clienteService.updateCliente(id, entrada)).thenReturn(saida);

        assertThat(controller.updateCliente(id, entrada)).isSameAs(saida);

        verify(clienteService).updateCliente(id, entrada);
    }
}