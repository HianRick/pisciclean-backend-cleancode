package com.example.backend_piscina.mappers;

import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.dtos.ServicoCreateDTO;
import com.example.backend_piscina.dtos.ServicoDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.Servico;
import org.springframework.stereotype.Component;

@Component
public class ServicoMapper {

    private final ClienteMapper clienteMapper;

    public ServicoMapper(ClienteMapper clienteMapper) {
        this.clienteMapper = clienteMapper;
    }

    public ServicoDTO toDTO(Servico servico) {
        ClienteOutputDTO clienteDTO =
            clienteMapper.toOutputDTO(servico.getCliente());

        return new ServicoDTO(
                servico.getIdServico(),
                servico.isConcluido(),
                servico.getStatus(),
                servico.getDescricao(),
                servico.getEndereco(),
                servico.getConversa() != null ? servico.getConversa().getIdConversa() : null,
                servico.getResumoChat(),
                clienteDTO
        );
    }

    public Servico toEntity(ServicoCreateDTO dto, Cliente cliente) {
        Servico servico = new Servico();
        servico.setDescricao(dto.getDescricao());
        servico.setEndereco(dto.getEndereco());
        servico.setCliente(cliente);
        servico.setStatus(com.example.backend_piscina.entities.enums.StatusServico.PENDENTE);
        return servico;
    }
}
