package com.example.backend_piscina.mappers;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.backend_piscina.dtos.ClienteDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes de caracterização do ClienteMapper (versão original). Protegem os PRs
 * dos smells CS-04 (Shotgun Surgery) e CS-05 (Duplicate Code), que passam a
 * usar este mapper em todos os pontos de conversão de Cliente.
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

    @Test
    @DisplayName("toEntity copia login, senha, nome e telefone e ignora o id")
    void toEntityCopiaCamposEIgnoraId() {
        ClienteDTO dto = new ClienteDTO(
                UUID.randomUUID(), "bia@email.com", "Bia", "123456", "11888880000", "ADMIN");

        Cliente cliente = mapper.toEntity(dto);

        assertThat(cliente.getLogin()).isEqualTo("bia@email.com");
        assertThat(cliente.getSenha()).isEqualTo("123456");
        assertThat(cliente.getName()).isEqualTo("Bia");
        assertThat(cliente.getTelefone()).isEqualTo("11888880000");
        assertThat(cliente.getIdCliente()).isNull();
        assertThat(cliente.getRole()).isEqualTo("USER");
    }
}
