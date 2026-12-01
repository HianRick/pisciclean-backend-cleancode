package com.example.backend_piscina.mappers;

import com.example.backend_piscina.dtos.ClienteCadastroDTO;
import com.example.backend_piscina.dtos.ClienteCadastroOutputDTO;
import com.example.backend_piscina.dtos.ClienteLoginDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteOutputDTO toOutputDTO(Cliente cliente) {
        return new ClienteOutputDTO(
                cliente.getIdCliente(),
                cliente.getLogin(),
                cliente.getName(),
                cliente.getTelefone()
        );
    }

    public Cliente toEntity(ClienteCadastroDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.idCliente());
        cliente.setLogin(dto.login());
        cliente.setSenha(dto.senha());
        cliente.setName(dto.name());
        cliente.setTelefone(dto.telefone());
        cliente.setRole(dto.role());

        return cliente;
    }

    public ClienteCadastroOutputDTO toCadastroDTO(Cliente cliente) {
        return new ClienteCadastroOutputDTO(
                cliente.getIdCliente(),
                cliente.getLogin(),
                cliente.getName(),
                cliente.getTelefone(),
                cliente.getRole()
        );
    }

    public ClienteLoginDTO toLoginDTO(Cliente cliente) {
        return new ClienteLoginDTO(
                cliente.getIdCliente(),
                cliente.getName(),
                cliente.getRole() == null ? null : cliente.getRole().name(),
                cliente.getLogin()
        );
    }
}