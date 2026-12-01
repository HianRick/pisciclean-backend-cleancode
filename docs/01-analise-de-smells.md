# 01 — Análise de Code Smells

## 1. Identificação dos code smells

A análise do backend do Pisciclean foi realizada por meio da inspeção do código-fonte, com apoio de ferramentas de inteligência artificial, considerando as responsabilidades, dependências e duplicações existentes nas classes.

Foram identificados nove code smells, distribuídos entre as cinco categorias estudadas no Tópico 10 da disciplina de Clean Code.

## 2. Catálogo de code smells

As localizações correspondem à versão original do código.

| ID | Code smell | Categoria | Arquivo:linha | Impacto |
|---|---|---|---|---|
| CS-01 | Large Class | Inchaços | `ServicoService.java:20-145` | Concentração de responsabilidades relacionadas à criação de serviços, validações, status e geração de resumos. |
| CS-02 | Primitive Obsession | Inchaços | `Cliente.java:18`, `ClienteService.java:48`, `ClienteDTO.java:11` | Representação dos papéis dos clientes por strings, permitindo valores inválidos. |
| CS-03 | Alternative Classes with Different Interfaces | Abusos de orientação a objetos | `MensagemService.java:32-48`, `ConversaService.java:78-106` | Operações equivalentes implementadas em serviços diferentes, com interfaces e comportamentos distintos. |
| CS-04 | Shotgun Surgery | Impedidores de mudança | `ConversaService.java:49-54,68-73`, `ServicoMapper.java:16-21`, `ConversaMapper.java:15-21` | Alterações na conversão dos dados do cliente exigem modificações em vários arquivos. |
| CS-05 | Duplicate Code | Dispensáveis | `ConversaService.java:94-105,119-129,82-84,112-114`, `ServicoService.java:79-81` | Repetição da conversão de mensagens e das validações de propriedade das conversas. |
| CS-06 | Dead Code | Dispensáveis | `ServicoService.java:123-129`, `ClienteService.java:41-52,76-83`, `SecurityConfig.java:14-19`, `ConversaService.java:24` | Métodos, dependências e imports sem utilização. |
| CS-07 | Comments | Dispensáveis | `ServicoService.java:49,57,72,96,103-104,112,123`, `ConversaService.java:25,31,36`, `ServicoDTO.java:10,19,30,40` | Comentários obsoletos e relacionados ao histórico de alterações. |
| CS-08 | Inappropriate Intimacy | Acopladores | `ClienteController.java:26,49,70-79` | Acesso direto do controller ao repositório e utilização da entidade de persistência na comunicação com a API. |
| CS-09 | Message Chains | Acopladores | `ConversaService.java:82,112`, `ServicoService.java:79`, `ConversaMapper.java:16-19` | Navegação pela estrutura interna das entidades para acessar informações e realizar validações. |

### Distribuição por categoria

| Categoria | Quantidade |
|---|---:|
| Inchaços | 2 |
| Abusos de orientação a objetos | 1 |
| Impedidores de mudança | 1 |
| Dispensáveis | 3 |
| Acopladores | 2 |
| **Total** | **9** |

## 3. Principais refatorações

Foram selecionados cinco code smells para detalhamento, representando as cinco categorias identificadas.

Os exemplos de código são recortes simplificados das implementações, destinados a demonstrar as alterações relevantes. O código completo pode ser consultado nas respectivas Pull Requests.

### 3.1 CS-01 — Large Class

**Categoria:** Inchaços.

**Problema:** o `ServicoService` concentrava diferentes responsabilidades, incluindo validações, criação de solicitações e geração de resumos das conversas.

#### Antes

A geração do resumo estava implementada no próprio `ServicoService`.

```java
private String gerarResumoSimples(List<Mensagem> msgs) {
    // Lógica de geração do resumo da conversa.
}
```

#### Depois

A responsabilidade foi transferida para um componente específico.

```java
@Component
public class ResumoChatGenerator {

    private static final int LIMITE_MENSAGENS = 30;
    private static final int LIMITE_CARACTERES = 2500;
    private static final String REMETENTE_DESCONHECIDO = "desconhecido";
    private static final String SUFIXO_TRUNCAMENTO = "...";

    public String gerarResumoSimples(List<Mensagem> msgs) {
        // Lógica de geração do resumo da conversa.
    }
}
```

O `ServicoService` passou a utilizar o componente por injeção de dependência.

```java
private final ResumoChatGenerator resumoChatGenerator;
```

Também foram extraídos métodos auxiliares para vincular conversas às solicitações e validar sua propriedade.

Durante o code review, os textos fixos utilizados nos resumos foram substituídos por constantes simbólicas.

**Técnicas aplicadas:** Extract Class, Move Method, Extract Method e Replace Magic Number with Symbolic Constant.

**Resultado:** redução das responsabilidades concentradas no serviço e melhoria da manutenibilidade. O smell foi parcialmente tratado, pois o serviço ainda possui uma quantidade elevada de dependências.

| Evidência | Referência |
|---|---|
| Pull Request | [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) |
| Code review | [Extração de constantes](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10#discussion_r4747314015) |
| Teste de proteção | `ServicoServiceTest.java` |
| Relatórios | [Evidências](evidencias/05-large-class-message-chains/) |

### 3.2 CS-03 — Alternative Classes with Different Interfaces

**Categoria:** Abusos de orientação a objetos.

**Problema:** `MensagemService` e `ConversaService` possuíam operações equivalentes relacionadas às mensagens, com diferentes assinaturas e validações.

#### Antes

```text
MensagemService
    createMensagem(...)
    listarMensagens(...)

ConversaService
    salvarMensagem(...)
    listarMensagens(...)
```

#### Depois

Foi criado o record `MensagemInput` para agrupar os dados necessários à criação de mensagens.

```java
public record MensagemInput(
        UUID idConversa,
        String remetente,
        String texto,
        byte[] imagem
) {
    // Implementações de equals, hashCode e toString.
}
```

As operações foram centralizadas no `MensagemService`.

```text
MensagemService
    criarMensagem(MensagemInput)
    criarMensagem(UUID, MensagemCreateDTO)
    salvarMensagem(Conversa, MensagemInput)
    listarMensagens(UUID)
    listarMensagens(UUID, UUID)
```

O `ConversaService` passou a concentrar as operações relacionadas às conversas.

Também foi centralizada a lógica de busca e validação da propriedade das conversas, conforme sugestão realizada no code review.

As diferenças de comportamento entre os endpoints foram preservadas para evitar alterações funcionais fora do escopo.

**Técnicas aplicadas:** Move Method, Rename Method, Introduce Parameter Object e Extract Method.

**Resultado:** centralização das responsabilidades relacionadas às mensagens e eliminação da distribuição inadequada dessas operações entre os serviços.

| Evidência | Referência |
|---|---|
| Pull Request | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| Code review | [Centralização da validação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9#discussion_r4743034651) |
| Testes de proteção | `MensagemServiceTest.java`, `ConversaServiceTest.java` e `MensagemInputTest.java` |
| Relatórios | [Evidências](evidencias/04-unificacao-servicos/) |

### 3.3 CS-04 — Shotgun Surgery

**Categoria:** Impedidores de mudança.

**Problema:** a conversão dos dados do cliente para `ClienteOutputDTO` era realizada manualmente em diferentes classes.

#### Antes

A construção do DTO era repetida em vários pontos do sistema.

```java
new ClienteOutputDTO(
        cliente.getIdCliente(),
        cliente.getLogin(),
        cliente.getName(),
        cliente.getTelefone()
);
```

#### Depois

As conversões foram centralizadas no `ClienteMapper`.

```java
public ClienteOutputDTO toOutputDTO(Cliente cliente) {
    return new ClienteOutputDTO(
            cliente.getIdCliente(),
            cliente.getLogin(),
            cliente.getName(),
            cliente.getTelefone()
    );
}
```

Os demais mappers passaram a utilizar o componente por injeção de dependência.

```java
private final ClienteMapper clienteMapper;
```

Durante o code review, também foi ajustada a organização dos atributos e construtores do `ConversaMapper`.

**Técnicas aplicadas:** Move Method e reutilização de métodos existentes.

**Resultado:** redução dos pontos que precisam ser modificados quando a representação dos dados do cliente é alterada.

| Evidência | Referência |
|---|---|
| Pull Request | [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) |
| Code review | [Organização do ConversaMapper](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8#discussion_r4742907912) |
| Testes de proteção | `ClienteMapperTest.java`, `ConversaMapperTest.java`, `ConversaServiceTest.java` e `ServicoServiceTest.java` |
| Relatórios | [Evidências](evidencias/03-centralizacao-mappers/) |

Não existe uma classe de teste exclusiva para o `ServicoMapper` na suíte final. Sua cobertura pode ser consultada no relatório do JaCoCo.

### 3.4 CS-06 — Dead Code

**Categoria:** Dispensáveis.

**Problema:** métodos, imports e dependências sem utilização dificultavam a compreensão e manutenção do código.

#### Antes

Entre os métodos sem utilização identificados estavam:

```text
ServicoService
    atualizarStatus(...)

ClienteService
    createCliente(...)

ClienteMapper
    toEntity(...) — implementação original
```

O método `atualizarStatus`, por exemplo, não era utilizado pelos controllers, pois a aplicação utilizava a operação `atualizarStatusDTO`.

#### Depois

Os métodos sem utilização foram removidos, mantendo as operações efetivamente utilizadas.

```text
ServicoService
    atualizarStatusDTO(...) — mantido

ClienteService
    createCliente(...) — removido

ClienteMapper
    toEntity(...) — implementação original removida
```

Também foram removidos imports desnecessários, dependências sem utilização e comentários obsoletos relacionados ao CS-07.

A configuração do `PasswordEncoder` foi centralizada na classe de configuração de segurança.

Durante o code review, foi identificado e removido o método `existsByLogin` do `ClienteRepository`.

Posteriormente, um novo método `toEntity` foi implementado para converter o DTO de cadastro, passando a possuir uma responsabilidade efetivamente utilizada.

**Técnicas aplicadas:** Remove Dead Code e Remove Parameter.

**Resultado:** remoção dos elementos sem utilização identificados no diagnóstico e melhoria da legibilidade.

| Evidência | Referência |
|---|---|
| Pull Request | [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| Code review | [Remoção do método existsByLogin](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7#discussion_r4742734244) |
| Testes de proteção | `ServicoServiceTest.java`, `ClienteServiceTest.java`, `ClienteControllerTest.java` e suíte de caracterização |
| Relatórios | [Evidências](evidencias/02-dead-code-comments/) |

### 3.5 CS-08 — Inappropriate Intimacy

**Categoria:** Acopladores.

**Problema:** o `ClienteController` acessava diretamente o `ClienteRepository` e utilizava a entidade de persistência nas operações da API.

#### Antes

```java
private final ClienteService clienteService;
private final ClienteRepository clienteRepository;
```

O cadastro realizava a persistência diretamente no controller e retornava a entidade salva.

```java
Cliente salvo = clienteRepository.save(cliente);

return ResponseEntity.status(HttpStatus.CREATED)
        .body(salvo);
```

#### Depois

O controller passou a depender exclusivamente do `ClienteService`.

```java
private final ClienteService clienteService;

public ClienteController(ClienteService clienteService) {
    this.clienteService = clienteService;
}
```

A operação de cadastro passou a delegar as responsabilidades ao serviço.

```java
ClienteCadastroOutputDTO salvo =
        clienteService.cadastrarCliente(dto);

return ResponseEntity.status(HttpStatus.CREATED)
        .body(salvo);
```

As operações de persistência e conversão foram centralizadas no serviço e no mapper.

```java
Cliente cliente = clienteMapper.toEntity(dto);
Cliente salvo = clienteRepository.save(cliente);

return clienteMapper.toCadastroDTO(salvo);
```

A operação de login também foi transferida para o serviço.

#### Correção realizada durante o code review

Durante a revisão do PR #11, foi identificado que o DTO inicialmente utilizado na resposta do cadastro ainda continha o campo de senha.

O comentário foi classificado como bloqueante. Para corrigir o problema, foram separados os DTOs de entrada e saída.

| DTO | Responsabilidade |
|---|---|
| `ClienteCadastroDTO` | Receber os dados necessários ao cadastro, incluindo a senha. |
| `ClienteCadastroOutputDTO` | Retornar os dados do cliente cadastrado, sem a senha. |

```java
public record ClienteCadastroOutputDTO(
        UUID idCliente,
        String login,
        String name,
        String telefone,
        Role role
) {
}
```

Os testes foram atualizados, incluindo uma verificação da ausência do campo `senha` no JSON retornado pelo cadastro.

**Técnicas aplicadas:** Move Method, Introduce Parameter Object e substituição da entidade por DTOs.

**Resultado:** redução do acoplamento entre as camadas, melhoria da testabilidade e correção da exposição da senha na resposta do cadastro.

Essa correção representa uma alteração pontual no contrato original da API, justificada por questões de segurança.

| Evidência | Referência |
|---|---|
| Pull Request | [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |
| Code review | [Comentário bloqueante](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882) |
| Commit da correção | [140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4) |
| Testes de proteção | `ClienteControllerTest.java`, `ClienteServiceTest.java` e `ClienteMapperTest.java` |
| Relatórios | [Evidências](evidencias/06-controller-primitive-obsession/) |

## 4. Demais smells refatorados

| ID | Smell | Alteração realizada | Técnica | PR |
|---|---|---|---|---|
| CS-02 | Primitive Obsession | Substituição das strings de papéis pelo enum `Role`. | Replace Type Code with Class | [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |
| CS-05 | Duplicate Code | Centralização das conversões, operações de mensagens e validações de propriedade. | Extract Method e Move Method | [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) e [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| CS-07 | Comments | Remoção de comentários obsoletos e relacionados ao histórico de modificações. | Remoção de comentários desnecessários | [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| CS-09 | Message Chains | Criação do método `pertenceAo` na entidade `Conversa`. | Hide Delegate | [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) |

### 4.1 Primitive Obsession

Antes:

```java
private String role = "USER";
```

Depois:

```java
public enum Role {
    USER,
    ADMIN
}
```

```java
@Enumerated(EnumType.STRING)
private Role role = Role.USER;
```

O enum restringe os valores possíveis e mantém a representação textual na persistência. O valor `USER` também é utilizado como padrão no DTO de cadastro quando o papel informado é nulo.

### 4.2 Message Chains

Antes:

```java
conversa.getCliente().getIdCliente().equals(idCliente);
```

Depois:

```java
conversa.pertenceAo(idCliente);
```

Implementação na entidade:

```java
public boolean pertenceAo(UUID idCliente) {
    return cliente.getIdCliente().equals(idCliente);
}
```

A alteração encapsula a navegação entre as entidades, evitando que os serviços precisem conhecer sua estrutura interna para validar a propriedade da conversa.

## 5. Grupos de técnicas de refatoração

As técnicas utilizadas contemplaram quatro grupos do catálogo estudado no Tópico 11.

| Grupo | Técnicas aplicadas | PRs relacionadas |
|---|---|---|
| Composição de métodos | Extract Method | #9 e #10 |
| Movimentação de recursos | Move Method, Extract Class e Hide Delegate | #8, #9, #10 e #11 |
| Organização de dados | Replace Magic Number with Symbolic Constant e Replace Type Code with Class | #10 e #11 |
| Simplificação de chamadas | Rename Method, Remove Parameter e Introduce Parameter Object | #7, #9 e #11 |

Foram contemplados os quatro grupos mínimos de técnicas exigidos pela disciplina.

## 6. Resultados da análise de smells

### 6.1 Situação dos smells catalogados

| ID | Code smell | Situação | Resultado |
|---|---|---|---|
| CS-01 | Large Class | Parcialmente tratado | Extração de responsabilidades, permanecendo uma quantidade elevada de dependências no `ServicoService`. |
| CS-02 | Primitive Obsession | Eliminado no ponto identificado | Substituição das strings de papéis pelo enum `Role`. |
| CS-03 | Alternative Classes with Different Interfaces | Eliminado no ponto identificado | Centralização das operações de mensagens. |
| CS-04 | Shotgun Surgery | Eliminado nos pontos identificados | Centralização das conversões nos mappers. |
| CS-05 | Duplicate Code | Eliminado nos pontos tratados | Centralização das conversões e validações duplicadas. |
| CS-06 | Dead Code | Eliminado nos pontos identificados | Remoção dos métodos, imports e dependências sem utilização. |
| CS-07 | Comments | Eliminado nos pontos identificados | Remoção dos comentários obsoletos catalogados. |
| CS-08 | Inappropriate Intimacy | Eliminado nos pontos identificados | Remoção do acesso direto ao repository pelo `ClienteController` e utilização de DTOs. |
| CS-09 | Message Chains | Eliminado nos pontos de validação tratados | Encapsulamento da verificação de propriedade das conversas. |

### 6.2 Indicadores de tratamento

| Indicador | Quantidade |
|---|---:|
| Smells catalogados inicialmente | 9 |
| Categorias contempladas | 5 |
| Smells que receberam intervenções | 9 |
| Smells eliminados nos pontos tratados | 8 |
| Smells parcialmente tratados | 1 |
| Smells catalogados sem intervenção | 0 |
| Grupos de técnicas aplicados | 4 |
| Etapas de refatoração estrutural | 5 |

A classificação considera os pontos delimitados pelo diagnóstico e pelas refatorações realizadas, não representando uma garantia de eliminação de todas as ocorrências desses smells no sistema.

### 6.3 Problemas remanescentes

| Característica | Localização | Justificativa |
|---|---|---|
| Lista extensa de parâmetros | `ServicoDTO.java` | Preservação da estrutura de representação dos dados. |
| Quantidade elevada de dependências | `ServicoService.java` | Manutenção da injeção explícita das dependências necessárias; CS-01 parcialmente tratado. |
| Nomenclatura fora do padrão camelCase | `Mensagem.java` | Preservação dos contratos de persistência e comunicação da API. |
| Underscores em métodos de consulta | Repositories | Manutenção das consultas derivadas do Spring Data JPA. |

Essas características estão relacionadas às 13 violações remanescentes do Checkstyle após as refatorações estruturais.

As ocorrências foram tratadas por supressões justificadas, introduzidas no [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16).

As supressões configuram exceções às regras do linter e não representam a eliminação estrutural dos problemas.

### 6.4 Limitações funcionais e de segurança

A exposição da senha na resposta do cadastro foi corrigida durante o code review do PR #11.

Os demais problemas identificados permaneceram fora do escopo:

- Armazenamento da senha em texto puro durante o cadastro.
- Inconsistências no processo de autenticação.
- Inversão dos campos login e role na resposta de login.
- Possibilidade de informar ADMIN durante o cadastro.
- Ausência de exclusão efetiva do cliente.
- Diferenças de validação entre os endpoints de mensagens.
- Configuração de segurança com rotas liberadas.

Essas limitações estão registradas no [Diagnóstico](../DIAGNOSTICO.md) e no [Changelog](../CHANGELOG.md) e devem ser consideradas antes de uma eventual utilização do sistema em produção.

## 7. Evolução dos indicadores de qualidade

### 7.1 Resultados por etapa

| Etapa | Violações Checkstyle | Cobertura de instruções | Cobertura de branches |
|---|---:|---:|---:|
| Baseline | 34 | 89% | 80% |
| Dead Code e Comments | 22 | 90% | 82% |
| Centralização dos mappers | 22 | 89% | 83% |
| Unificação dos serviços | 20 | 90% | 86% |
| Large Class e Message Chains | 15 | 90% | 86% |
| Primitive Obsession e Inappropriate Intimacy | 13 | 91% | 86% |
| Validação final com supressões | 0 não suprimidas | 91% | 86% |

### 7.2 Comparação dos resultados

| Indicador | Baseline | Final | Evolução |
|---|---:|---:|---|
| Violações antes das supressões | 34 | 13 | Redução de 61,8% |
| Violações não suprimidas | 34 | 0 | Nenhuma violação reportada após as supressões |
| Cobertura de instruções | 89% | 91% | +2 pontos percentuais |
| Cobertura de branches | 80% | 86% | +6 pontos percentuais |

A redução de 34 para 13 violações corresponde às melhorias obtidas durante as refatorações. As 13 violações remanescentes foram tratadas por supressões justificadas, resultando em zero violações não suprimidas.

As violações do Checkstyle são indicadores de conformidade com padrões de código e não correspondem diretamente à quantidade de code smells.

### 7.3 Validação final

A validação final foi realizada em 01/12/2026, utilizando:

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

| Indicador | Resultado |
|---|---:|
| Testes executados | 80 |
| Classes de teste | 10 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Cobertura de instruções | 91% |
| Cobertura de linhas | 90,9% |
| Cobertura de branches | 86% |
| Arquivos contabilizados no relatório HTML do Checkstyle | 42 |
| Violações não suprimidas | 0 |
| Checkstyle bloqueante | Ativado |
| Resultado do build | BUILD SUCCESS |

A cobertura de linhas superou o percentual de aproximadamente 50% previsto na disciplina.

A validação incluiu testes automatizados, Checkstyle e JaCoCo. As alterações também foram submetidas a code reviews, análises do SonarQube Cloud e verificações de integração contínua.

O Dependency Check foi ignorado nessa execução, conforme o parâmetro utilizado.

Os detalhes complementares estão disponíveis em:

- [Cobertura de Testes](02-cobertura-de-testes.md).
- [Ferramentas de Qualidade](03-ferramentas.md).
- [Organização do Repositório](05-repositorio.md).

## Evidências

### Código-fonte

- [Versão original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Versão refatorada](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)
- [Diagnóstico inicial](../DIAGNOSTICO.md)

### Pull Requests

| PR | Refatoração ou configuração |
|---|---|
| [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Dead Code e Comments |
| [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Centralização dos mappers |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação dos serviços de mensagens |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Large Class e Message Chains |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Primitive Obsession e Inappropriate Intimacy |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Integração contínua |
| [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Supressões justificadas do Checkstyle |

### Relatórios

- [Relatório inicial do Checkstyle](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Baseline anterior às refatorações](evidencias/01-antes-das-refatoracoes/)
- [Dead Code e Comments](evidencias/02-dead-code-comments/)
- [Centralização dos mappers](evidencias/03-centralizacao-mappers/)
- [Unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Large Class e Message Chains](evidencias/05-large-class-message-chains/)
- [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/)
- [Evidências da validação final](evidencias/07-validacao-final/)

### Evidências finais

- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Resultado do build e dos testes](evidencias/07-validacao-final/checkstyle-terminal2.png)

### Integração contínua

- [Workflow de CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Configuração das supressões](../checkstyle-suppressions.xml)

### Comandos de validação

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

Para gerar o relatório HTML do Checkstyle:

```powershell
Remove-Item target/checkstyle-cachefile -ErrorAction SilentlyContinue
.\mvnw.cmd checkstyle:checkstyle
```

Relatórios gerados:

- `target/site/jacoco/index.html`
- `target/reports/checkstyle.html`

## Roteiro de 1 minuto

Inicialmente, foram identificados nove code smells no backend do Pisciclean, contemplando as cinco categorias estudadas na disciplina.

As refatorações foram organizadas em cinco etapas, utilizando técnicas de quatro grupos diferentes do catálogo de refatoração.

Entre as principais alterações, destacam-se a extração de responsabilidades do ServicoService, a centralização das conversões nos mappers e o desacoplamento do ClienteController da persistência.

Todos os smells catalogados receberam intervenções, sendo que o Large Class foi parcialmente tratado.

As violações do Checkstyle foram reduzidas de 34 para 13, representando uma redução de 61,8%. As ocorrências remanescentes receberam supressões justificadas.

Na validação final, os 80 testes foram executados com sucesso, alcançando 90,9% de cobertura de linhas e 86% de cobertura de branches, além de zero violações não suprimidas do Checkstyle.