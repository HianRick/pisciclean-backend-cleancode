package com.example.backend_piscina.services;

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
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServicoService {

    private final ServicoRepository servicoRepository;
    private final ClienteRepository clienteRepository;
    private final ServicoMapper servicoMapper;
    private final ConversaRepository conversaRepository;
    private final MensagemRepository mensagemRepository;
    private final ResumoChatGenerator resumoChatGenerator;

    public ServicoService(
            ServicoRepository servicoRepository,
            ClienteRepository clienteRepository,
            ServicoMapper servicoMapper,
            ConversaRepository conversaRepository,
            MensagemRepository mensagemRepository,
            ResumoChatGenerator resumoChatGenerator
    ) {
        this.servicoRepository = servicoRepository;
        this.clienteRepository = clienteRepository;
        this.servicoMapper = servicoMapper;
        this.conversaRepository = conversaRepository;
        this.mensagemRepository = mensagemRepository;
        this.resumoChatGenerator = resumoChatGenerator;
    }

    public Servico getById(UUID id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));
    }

    public List<ServicoDTO> listarTodos() {
        return servicoRepository.findAll()
                .stream()
                .map(servicoMapper::toDTO)
                .toList();
    }

    public List<ServicoDTO> listarPorCliente(UUID idCliente) {
        return servicoRepository
                .findByCliente_IdClienteOrderByConcluidoAscIdServicoDesc(idCliente)
                .stream()
                .map(servicoMapper::toDTO)
                .toList();
    }

    public ServicoDTO getDTOById(UUID id) {
        Servico servico = getById(id);
        return servicoMapper.toDTO(servico);
    }

    public ServicoDTO create(ServicoCreateDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Servico servico = servicoMapper.toEntity(dto, cliente);

        if (servico.getStatus() == null) {
            servico.setStatus(StatusServico.PENDENTE);
        }

        if (dto.getIdConversa() != null) {
            vincularConversa(servico, dto);
        }

        Servico saved = servicoRepository.save(servico);
        return servicoMapper.toDTO(saved);
    }

    private void vincularConversa(Servico servico, ServicoCreateDTO dto) {
        Conversa conversa = buscarConversaValidada(
                dto.getIdConversa(), dto.getIdCliente());

        servico.setConversa(conversa);

        List<Mensagem> msgs = mensagemRepository
                .findByConversa_IdConversaOrderByTimestampAsc(conversa.getIdConversa());

        String resumo = resumoChatGenerator.gerarResumoSimples(msgs);
        servico.setResumoChat(resumo);
    }

    private Conversa buscarConversaValidada(UUID idConversa, UUID idCliente) {
        Conversa conversa = conversaRepository.findById(idConversa)
                .orElseThrow(() -> new RuntimeException("Conversa não encontrada."));

        if (!conversa.pertenceAo(idCliente)) {
            throw new RuntimeException("Conversa não pertence ao cliente.");
        }

        return conversa;
    }

    public ServicoDTO updateConcluidoDTO(UUID id, boolean concluido) {
        Servico servico = getById(id);

        if (concluido) {
            servico.setStatus(StatusServico.CONCLUIDO);
        } else {
            servico.setStatus(StatusServico.PENDENTE);
        }

        Servico saved = servicoRepository.save(servico);
        return servicoMapper.toDTO(saved);
    }

    public ServicoDTO atualizarStatusDTO(UUID id, StatusServico status) {
        Servico servico = getById(id);

        if (status == null) {
            throw new RuntimeException("Status inválido");
        }

        servico.setStatus(status);
        Servico saved = servicoRepository.save(servico);
        return servicoMapper.toDTO(saved);
    }
}