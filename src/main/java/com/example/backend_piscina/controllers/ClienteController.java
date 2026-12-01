package com.example.backend_piscina.controllers;

import java.util.Collections;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.backend_piscina.dtos.ClienteCadastroOutputDTO;
import com.example.backend_piscina.dtos.ClienteCadastroDTO;
import com.example.backend_piscina.dtos.ClienteDTO;
import com.example.backend_piscina.dtos.ClienteLoginDTO;
import com.example.backend_piscina.dtos.ClienteLoginRequestDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.services.ClienteService;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public Page<ClienteOutputDTO> getAllCliente(Pageable pageable) {
        return clienteService.getAllCliente(pageable);
    }

    @GetMapping("/{id}")
    public ClienteOutputDTO getClienteById(@PathVariable UUID id) {
        return clienteService.getClienteById(id);
    }

    @PostMapping("/login")
    public ResponseEntity<ClienteLoginDTO> login(
            @RequestBody ClienteLoginRequestDTO dto) {

        return clienteService.login(dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED).build());
    }

    @PostMapping
    public ResponseEntity<?> cadastrarCliente(
            @RequestBody ClienteCadastroDTO dto) {

        try {
            ClienteCadastroOutputDTO salvo = clienteService.cadastrarCliente(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ClienteOutputDTO updateCliente(
            @PathVariable UUID id,
            @RequestBody ClienteDTO clienteDTO) {

        return clienteService.updateCliente(id, clienteDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCliente(@PathVariable UUID id) {
        try {
            clienteService.deleteCliente(id);
            return ResponseEntity.ok().body("Cliente apagado com sucesso.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}