package com.example.backend_piscina.services;
import org.springframework.stereotype.Service;
import com.example.backend_piscina.dtos.MensagemDTO;
import com.example.backend_piscina.entities.Conversa;
import com.example.backend_piscina.entities.Mensagem;
import com.example.backend_piscina.mappers.MensagemMapper;
import com.example.backend_piscina.repositories.ConversaRepository;
import com.example.backend_piscina.repositories.MensagemRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import com.example.backend_piscina.dtos.MensagemInput;
import com.example.backend_piscina.dtos.MensagemCreateDTO;

@Service
public class MensagemService {

    private final MensagemRepository mensagemRepository;
    private final ConversaRepository conversaRepository;
    private final MensagemMapper mensagemMapper;

    public MensagemService(
            MensagemRepository mensagemRepository,
            ConversaRepository conversaRepository,
            MensagemMapper mensagemMapper) {

        this.mensagemRepository = mensagemRepository;
        this.conversaRepository = conversaRepository;
        this.mensagemMapper = mensagemMapper;
    }


public MensagemDTO criarMensagem(MensagemInput input) {
    Conversa conversa = conversaRepository.findById(input.idConversa())
            .orElseThrow(() -> new RuntimeException("Conversa não encontrada"));

    return salvarMensagem(conversa, input);
}

    public MensagemDTO criarMensagem(UUID idConversa, MensagemCreateDTO dto) {
        Conversa conversa = conversaRepository.findById(idConversa)
                .orElseThrow(() -> new RuntimeException("Conversa não encontrada"));

        if (!conversa.getCliente().getIdCliente().equals(dto.idCliente())) {
            throw new RuntimeException("Conversa não pertence ao cliente");
        }

        MensagemInput input = new MensagemInput(
                idConversa,
                dto.remetente(),
                dto.conteudo_texto(),
                null
        );

        return salvarMensagem(conversa, input);
    }

    private MensagemDTO salvarMensagem(Conversa conversa, MensagemInput input) {
        Mensagem mensagem = new Mensagem();
        mensagem.setConversa(conversa);
        mensagem.setRemetente(input.remetente());
        mensagem.setConteudo_texto(input.texto());
        mensagem.setTimestamp(LocalDateTime.now());
        mensagem.setImagem(input.imagem());

        Mensagem salva = mensagemRepository.save(mensagem);

        return mensagemMapper.toDTO(salva);
    }

    public List<MensagemDTO> getMensagensByConversa(UUID idConversa) {

        List<Mensagem> mensagens = mensagemRepository.findByConversa_IdConversaOrderByTimestampAsc(idConversa);

        return mensagens.stream()
                .map(mensagemMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<MensagemDTO> listarMensagens(UUID idConversa, UUID idCliente) {
    Conversa conversa = conversaRepository.findById(idConversa)
            .orElseThrow(() -> new RuntimeException("Conversa não encontrada"));

    if (!conversa.getCliente().getIdCliente().equals(idCliente)) {
        throw new RuntimeException("Conversa não pertence ao cliente");
    }

    return mensagemRepository
            .findByConversa_IdConversaOrderByTimestampAsc(idConversa)
            .stream()
            .map(mensagemMapper::toDTO)
            .toList();
    }
}
