package com.example.backend_piscina.mappers;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.backend_piscina.dtos.ClienteOutputDTO;
import com.example.backend_piscina.dtos.ConversaDTO;
import com.example.backend_piscina.entities.Cliente;
import com.example.backend_piscina.entities.Conversa;
import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes de caracterização do ConversaMapper (versão original). Protegem os PRs
 * dos smells CS-04 (Shotgun Surgery) e CS-09 (Message Chains).
 */
class ConversaMapperTest {

    private final ConversaMapper mapper =
            new ConversaMapper(new ClienteMapper());

    @Test
    @DisplayName("toDTO copia a conversa e monta o ClienteOutputDTO")
    void toDtoCopiaConversaECliente() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        LocalDateTime data = LocalDateTime.of(2025, 11, 20, 10, 30);
        Cliente cliente = new Cliente();
        cliente.setIdCliente(idCliente);
        cliente.setLogin("ana@email.com");
        cliente.setName("Ana");
        cliente.setTelefone("11999990000");
        Conversa conversa = new Conversa();
        conversa.setIdConversa(idConversa);
        conversa.setDataConversa(data);
        conversa.setCliente(cliente);

        ConversaDTO dto = mapper.toDTO(conversa);

        assertThat(dto.idConversa()).isEqualTo(idConversa);
        assertThat(dto.data_conversa()).isEqualTo(data);
        assertThat(dto.cliente().id()).isEqualTo(idCliente);
        assertThat(dto.cliente().login()).isEqualTo("ana@email.com");
        assertThat(dto.cliente().name()).isEqualTo("Ana");
        assertThat(dto.cliente().telefone()).isEqualTo("11999990000");
    }

    @Test
    @DisplayName("toEntity cria a conversa com um cliente que tem apenas o id")
    void toEntityCriaClienteSoComId() {
        UUID idCliente = UUID.randomUUID();
        UUID idConversa = UUID.randomUUID();
        LocalDateTime data = LocalDateTime.of(2025, 11, 20, 10, 30);
        ConversaDTO dto = new ConversaDTO(
                idConversa, data, new ClienteOutputDTO(idCliente, "ana@email.com", "Ana", "11"));

        Conversa conversa = mapper.toEntity(dto);

        assertThat(conversa.getIdConversa()).isEqualTo(idConversa);
        assertThat(conversa.getDataConversa()).isEqualTo(data);
        assertThat(conversa.getCliente().getIdCliente()).isEqualTo(idCliente);
        assertThat(conversa.getCliente().getLogin()).isNull();
        assertThat(conversa.getCliente().getName()).isNull();
    }
}
