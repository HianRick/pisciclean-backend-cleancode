package com.example.backend_piscina.mappers;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.backend_piscina.dtos.ClienteCadastroDTO;
import com.example.backend_piscina.dtos.ClienteCadastroOutputDTO;
import com.example.backend_piscina.dtos.ClienteLoginDTO;
import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.enums.Role;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes de caracterização das conversões realizadas pelo ClienteMapper.
 */
class ClienteMapperTest {

    private final ClienteMapper mapper = new ClienteMapper();

    private Cliente criarCliente(UUID id) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setLogin("ana@email.com");
        cliente.setSenha("segredo");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");
        cliente.setRole(Role.USER);
        return cliente;
    }

    @Test
    @DisplayName("toOutputDTO copia id, login, nome e telefone (sem a senha)")
    void toOutputDtoCopiaCampos() {
        UUID id = UUID.randomUUID();
        Cliente cliente = criarCliente(id);

        ClienteOutputDTO dto = mapper.toOutputDTO(cliente);

        assertThat(dto.id()).isEqualTo(id);
        assertThat(dto.login()).isEqualTo("ana@email.com");
        assertThat(dto.name()).isEqualTo("Ana");
        assertThat(dto.telefone()).isEqualTo("11999990000");
    }

    @Test
    @DisplayName("toEntity converte os dados do cadastro para a entidade")
    void toEntityConverteCadastro() {
        UUID id = UUID.randomUUID();

        ClienteCadastroDTO dto = new ClienteCadastroDTO(
                id, "ana@email.com", "segredo", "Ana", "11", Role.ADMIN);

        Cliente cliente = mapper.toEntity(dto);

        assertThat(cliente.getIdCliente()).isEqualTo(id);
        assertThat(cliente.getLogin()).isEqualTo("ana@email.com");
        assertThat(cliente.getSenha()).isEqualTo("segredo");
        assertThat(cliente.getName()).isEqualTo("Ana");
        assertThat(cliente.getTelefone()).isEqualTo("11");
        assertThat(cliente.getRole()).isEqualTo(Role.ADMIN);
    }

    @Test
    @DisplayName("toCadastroDTO copia os campos do cadastro sem expor a senha")
    void toCadastroDtoCopiaCampos() {
        UUID id = UUID.randomUUID();
        Cliente cliente = criarCliente(id);

        ClienteCadastroOutputDTO dto = mapper.toCadastroDTO(cliente);

        assertThat(dto.idCliente()).isEqualTo(id);
        assertThat(dto.login()).isEqualTo("ana@email.com");
        assertThat(dto.name()).isEqualTo("Ana");
        assertThat(dto.telefone()).isEqualTo("11999990000");
        assertThat(dto.role()).isEqualTo(Role.USER);
    }

    @Test
    @DisplayName("toLoginDTO preserva o comportamento original do login")
    void toLoginDtoCopiaCampos() {
        UUID id = UUID.randomUUID();
        Cliente cliente = criarCliente(id);

        ClienteLoginDTO dto = mapper.toLoginDTO(cliente);

        assertThat(dto.getIdCliente()).isEqualTo(id);
        assertThat(dto.getName()).isEqualTo("Ana");
        assertThat(dto.getLogin()).isEqualTo("USER");
        assertThat(dto.getRole()).isEqualTo("ana@email.com");
    }

    @Test
    @DisplayName("toLoginDTO trata o papel nulo")
    void toLoginDtoComRoleNulo() {
        Cliente cliente = criarCliente(UUID.randomUUID());
        cliente.setRole(null);

        ClienteLoginDTO dto = mapper.toLoginDTO(cliente);

        assertThat(dto.getLogin()).isNull();
        assertThat(dto.getRole()).isEqualTo("ana@email.com");
    }
}