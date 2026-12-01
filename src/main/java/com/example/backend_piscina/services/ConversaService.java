package com.example.backend_piscina.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.backend_piscina.dtos.ConversaCreateDTO;
import com.example.backend_piscina.dtos.ConversaDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.Conversa;
import com.example.backend_piscina.mappers.ConversaMapper;
import com.example.backend_piscina.repositories.ClienteRepository;
import com.example.backend_piscina.repositories.ConversaRepository;

@Service
public class ConversaService {

    private final ConversaRepository conversaRepository;
    private final ClienteRepository clienteRepository;
    private final ConversaMapper conversaMapper;

    public ConversaService(
            ConversaRepository conversaRepository,
            ClienteRepository clienteRepository,
            ConversaMapper conversaMapper
    ) {
        this.conversaRepository = conversaRepository;
        this.clienteRepository = clienteRepository;
        this.conversaMapper = conversaMapper;
    }

    public ConversaDTO criarConversa(ConversaCreateDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.idCliente())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Conversa conversa = new Conversa();
        conversa.setCliente(cliente);
        conversa.setDataConversa(LocalDateTime.now());

        Conversa saved = conversaRepository.save(conversa);

        return conversaMapper.toDTO(saved);
    }

    public ConversaDTO ultimaConversa(UUID idCliente) {
        clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado."));

        List<Conversa> conversas = conversaRepository
                .findByCliente_IdClienteOrderByDataConversaDesc(idCliente);

        if (conversas.isEmpty()) {
            return null;
        }

        return conversaMapper.toDTO(conversas.get(0));
    }
}