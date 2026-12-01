package com.example.backend_piscina.services;

import com.example.backend_piscina.dtos.ClienteCadastroDTO;
import com.example.backend_piscina.dtos.ClienteDTO;
import com.example.backend_piscina.dtos.ClienteLoginDTO;
import com.example.backend_piscina.dtos.ClienteLoginRequestDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.mappers.ClienteMapper;
import com.example.backend_piscina.repositories.ClienteRepository;
import com.example.backend_piscina.dtos.ClienteCadastroOutputDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ClienteService {

    private final ClienteMapper clienteMapper;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(
            ClienteMapper clienteMapper,
            ClienteRepository clienteRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.clienteMapper = clienteMapper;
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Page<ClienteOutputDTO> getAllCliente(Pageable pageable) {
        Page<Cliente> clienteList = clienteRepository.findAll(pageable);
        return clienteList.map(clienteMapper::toOutputDTO);
    }

    public ClienteOutputDTO getClienteById(UUID id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("O cliente não existe"));

        return clienteMapper.toOutputDTO(cliente);
    }

    public Optional<ClienteLoginDTO> login(ClienteLoginRequestDTO dto) {
        return clienteRepository
                .findByLoginAndSenha(dto.login(), dto.senha())
                .map(clienteMapper::toLoginDTO);
    }

    public ClienteCadastroOutputDTO cadastrarCliente(ClienteCadastroDTO dto) {
        if (dto.login() == null || dto.senha() == null) {
            throw new IllegalArgumentException("Login e senha são obrigatórios");
        }

        Cliente cliente = clienteMapper.toEntity(dto);
        Cliente salvo = clienteRepository.save(cliente);

        return clienteMapper.toCadastroDTO(salvo);
    }

    public ClienteOutputDTO updateCliente(UUID id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("O cliente não existe"));

        if (dto.senha() != null && !dto.senha().isBlank()) {
            cliente.setSenha(passwordEncoder.encode(dto.senha()));
        }

        if (dto.name() != null) {
            cliente.setName(dto.name());
        }

        if (dto.telefone() != null) {
            cliente.setTelefone(dto.telefone());
        }

        clienteRepository.save(cliente);

        return clienteMapper.toOutputDTO(cliente);
    }

    public void deleteCliente(UUID idCliente) {
        clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }
}