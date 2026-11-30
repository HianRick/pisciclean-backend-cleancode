package com.example.backend_piscina.mappers;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes de caracterização das conversões realizadas pelo ClienteMapper.
 */
class ClienteMapperTest {

    private final ClienteMapper mapper = new ClienteMapper();

    @Test
    @DisplayName("toOutputDTO copia id, login, nome e telefone (sem a senha)")
    void toOutputDtoCopiaCampos() {
        UUID id = UUID.randomUUID();
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setLogin("ana@email.com");
        cliente.setSenha("segredo");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");

        ClienteOutputDTO dto = mapper.toOutputDTO(cliente);

        assertThat(dto.id()).isEqualTo(id);
        assertThat(dto.login()).isEqualTo("ana@email.com");
        assertThat(dto.name()).isEqualTo("Ana");
        assertThat(dto.telefone()).isEqualTo("11999990000");
    }
}