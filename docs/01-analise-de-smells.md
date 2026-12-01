# 01 — Análise de Code Smells

## 1. Identificação dos code smells

A análise inicial do backend do Pisciclean foi realizada
por meio da inspeção do código-fonte, com apoio de ferramentas
de inteligência artificial e análise das responsabilidades,
dependências e duplicações existentes nas classes.

Foram identificados nove code smells, distribuídos entre
as cinco categorias estudadas na disciplina de Clean Code.

As localizações apresentadas na tabela correspondem à versão
original do código.

## 2. Catálogo de code smells

| ID | Code smell | Categoria | Arquivo:linha | Impacto |
|---|---|---|---|---|
| CS-01 | Large Class | Inchaços | `ServicoService.java:20-145` | Concentração de responsabilidades relacionadas à criação de serviços, validações, status e geração de resumos. |
| CS-02 | Primitive Obsession | Inchaços | `Cliente.java:18`, `ClienteService.java:48`, `ClienteDTO.java:11` | Representação dos papéis dos clientes por strings, permitindo valores inválidos. |
| CS-03 | Alternative Classes with Different Interfaces | Abusos de orientação a objetos | `MensagemService.java:32-48`, `ConversaService.java:78-106` | Operações equivalentes de mensagens implementadas em serviços diferentes, com interfaces e comportamentos distintos. |
| CS-04 | Shotgun Surgery | Impedidores de mudança | `ConversaService.java:49-54,68-73`, `ServicoMapper.java:16-21`, `ConversaMapper.java:15-21` | Alterações na conversão dos dados do cliente exigem modificações em vários arquivos. |
| CS-05 | Duplicate Code | Dispensáveis | `ConversaService.java:94-105,119-129,82-84,112-114`, `ServicoService.java:79-81` | Repetição da conversão de mensagens e das validações de propriedade das conversas. |
| CS-06 | Dead Code | Dispensáveis | `ServicoService.java:123-129`, `ClienteService.java:41-52,76-83`, `SecurityConfig.java:14-19`, `ConversaService.java:24` | Métodos, dependências e imports sem utilização, dificultando a compreensão do código. |
| CS-07 | Comments | Dispensáveis | `ServicoService.java:49,57,72,96,103-104,112,123`, `ConversaService.java:25,31,36`, `ServicoDTO.java:10,19,30,40` | Comentários obsoletos e relacionados ao histórico de alterações, sem contribuição para a compreensão do código. |
| CS-08 | Inappropriate Intimacy | Acopladores | `ClienteController.java:26,49,70-79` | Acesso direto do controller ao repositório e utilização da entidade de persistência nas requisições e respostas. |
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

Foram selecionados cinco code smells para detalhamento,
representando as cinco categorias identificadas no diagnóstico.

Os trechos apresentados a seguir são recortes das partes
relevantes do código, não correspondendo necessariamente
ao conteúdo completo dos métodos e classes.

### 3.1 CS-01 — Large Class

**Categoria:** Inchaços (Bloaters).

**Localização:** `ServicoService.java`.

**Problema:** o serviço de solicitações concentrava
diferentes responsabilidades, incluindo a geração do
resumo das conversas do chatbot.

#### Antes

A geração do resumo estava implementada dentro da própria
classe `ServicoService`, no método `gerarResumoSimples`.

```java
private String gerarResumoSimples(List<Mensagem> msgs) {
    // Lógica de geração do resumo da conversa.
}
```

#### Técnicas aplicadas

- Extract Class.
- Move Method.
- Extract Method.
- Replace Magic Number with Symbolic Constant.

#### Depois

A responsabilidade pela geração dos resumos foi transferida
para um componente específico, denominado
`ResumoChatGenerator`.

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

O `ServicoService` passou a utilizar o componente por
injeção de dependência.

```java
private final ResumoChatGenerator resumoChatGenerator;
```

Também foram extraídos métodos auxiliares para vincular
uma conversa à solicitação e validar sua propriedade.

Durante o code review do PR #10, foi sugerida a substituição
dos textos fixos utilizados na geração dos resumos por
constantes simbólicas.

A sugestão foi aplicada mediante a criação das constantes
`REMETENTE_DESCONHECIDO` e `SUFIXO_TRUNCAMENTO`,
mantendo a consistência do componente e preservando
seu comportamento.

**Resultado:** melhor separação de responsabilidades,
redução da concentração de regras no serviço e maior
facilidade de manutenção.

| Evidência | Referência |
|---|---|
| Branch | [`refactor/010-servico-responsabilidades`](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/010-servico-responsabilidades) |
| Pull Request | [PR #10 — Reorganização das responsabilidades dos serviços](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) |
| Teste de proteção | `ServicoServiceTest.java` |
| Relatórios | [Evidências da refatoração](evidencias/05-large-class-message-chains/) |

### 3.2 CS-03 — Alternative Classes with Different Interfaces

**Categoria:** Abusos de orientação a objetos
(Object-Orientation Abusers).

**Localização:** `MensagemService.java` e `ConversaService.java`.

**Problema:** os dois serviços possuíam operações relacionadas
à criação e listagem de mensagens, utilizando diferentes
assinaturas e validações.

#### Antes

As operações estavam distribuídas em dois serviços:

```text
MensagemService
    createMensagem(...)
    listarMensagens(...)

ConversaService
    salvarMensagem(...)
    listarMensagens(...)
```

Essa distribuição gerava duplicação de responsabilidades
e dificultava a manutenção das operações de mensagens.

#### Técnicas aplicadas

- Move Method.
- Rename Method.
- Introduce Parameter Object.
- Extract Method.

#### Depois

Foi criado o objeto `MensagemInput` para agrupar os dados
necessários à criação de mensagens.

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

As operações foram centralizadas no `MensagemService`,
com métodos responsáveis pelas diferentes formas de
entrada das mensagens.

```text
MensagemService
    criarMensagem(MensagemInput)
    criarMensagem(UUID, MensagemCreateDTO)
    salvarMensagem(Conversa, MensagemInput)
    listarMensagens(UUID)
    listarMensagens(UUID, UUID)
```

O `ConversaService` passou a concentrar as operações
relacionadas às conversas.

Durante o code review, também foi identificada uma
duplicação relacionada à busca da conversa e à validação
de sua propriedade.

Essa lógica foi centralizada no método auxiliar
`buscarConversaDoCliente`.

```java
private Conversa buscarConversaDoCliente(
        UUID idConversa, UUID idCliente) {

    Conversa conversa = conversaRepository.findById(idConversa)
            .orElseThrow(() ->
                    new RuntimeException(CONVERSA_NAO_ENCONTRADA));

    if (!conversa.pertenceAo(idCliente)) {
        throw new RuntimeException(
                "Conversa não pertence ao cliente");
    }

    return conversa;
}
```

O exemplo apresenta a implementação após a integração
das refatorações de mensagens e de encapsulamento
da propriedade da conversa.

As diferenças de comportamento entre os endpoints
existentes foram preservadas para evitar alterações
funcionais fora do escopo.

**Resultado:** centralização das responsabilidades
relacionadas às mensagens e redução da duplicação
de código entre os serviços.

| Evidência | Referência |
|---|---|
| Branch | [`refactor/009-unifica-mensagens`](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/009-unifica-mensagens) |
| Pull Request | [PR #9 — Unificação dos serviços de mensagens](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| Testes de proteção | `MensagemServiceTest.java`, `ConversaServiceTest.java` e `MensagemInputTest.java` |
| Relatórios | [Evidências da refatoração](evidencias/04-unificacao-servicos/) |

### 3.3 CS-04 — Shotgun Surgery

**Categoria:** Impedidores de mudança (Change Preventers).

**Localização:** `ConversaService.java`, `ServicoMapper.java`
e `ConversaMapper.java`.

**Problema:** a conversão das informações do cliente
para `ClienteOutputDTO` era realizada manualmente em
diferentes classes, apesar da existência de um mapper
específico.

#### Antes

A construção do DTO era repetida em diferentes pontos
do sistema.

```java
new ClienteOutputDTO(
        cliente.getIdCliente(),
        cliente.getLogin(),
        cliente.getName(),
        cliente.getTelefone()
);
```

Caso os campos do DTO fossem alterados, seria necessário
modificar vários arquivos.

#### Técnicas aplicadas

- Move Method.
- Reutilização de métodos existentes.

#### Depois

As conversões passaram a ser centralizadas no
`ClienteMapper`.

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

Os demais mappers passaram a utilizar o `ClienteMapper`
por injeção de dependência.

```java
private final ClienteMapper clienteMapper;
```

Dessa forma, as classes passaram a delegar a conversão
ao componente responsável.

Durante o code review do PR #8, também foi ajustada
a organização dos atributos, do construtor e dos métodos
do `ConversaMapper`, melhorando a consistência e
a legibilidade da classe.

**Resultado:** redução dos pontos de alteração necessários
para modificar a representação dos dados do cliente,
diminuindo o risco de inconsistências.

| Evidência | Referência |
|---|---|
| Branch | [`refactor/008-centraliza-mappers`](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/008-centraliza-mappers) |
| Pull Request | [PR #8 — Centralização dos mappers](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) |
| Testes de proteção | `ClienteMapperTest.java`, `ConversaMapperTest.java`, `ServicoMapperTest.java` e `ConversaServiceTest.java` |
| Relatórios | [Evidências da refatoração](evidencias/03-centralizacao-mappers/) |

### 3.4 CS-06 — Dead Code

**Categoria:** Dispensáveis (Dispensables).

**Localização:** `ServicoService.java`, `ClienteService.java`,
`ConversaService.java` e `ClienteMapper.java`.

**Problema:** foram identificados métodos, imports e
dependências sem utilização no fluxo da aplicação.

#### Antes

Entre os métodos identificados estavam:

| Classe | Método sem utilização |
|---|---|
| `ServicoService` | `atualizarStatus` |
| `ClienteService` | `createCliente` |
| `ClienteMapper` | `toEntity` (implementação original) |

O método `atualizarStatus`, por exemplo, não era utilizado
pelos controllers, pois a aplicação já utilizava a
operação `atualizarStatusDTO`.

#### Técnicas aplicadas

- Remove Dead Code.
- Remove Parameter.

#### Depois

Os métodos e dependências sem utilização foram removidos,
mantendo as operações efetivamente utilizadas pelo sistema.

Também foram removidos imports desnecessários e comentários
obsoletos relacionados ao smell CS-07.

A configuração do `PasswordEncoder` foi reorganizada,
mantendo a definição do bean na classe de configuração
de segurança.

O método `toEntity` original foi removido nesta etapa.
Posteriormente, foi implementado um novo método com esse
nome para realizar a conversão do DTO de cadastro,
possuindo uma responsabilidade efetivamente utilizada.

Durante o code review do PR #7, também foi identificada
a ausência de utilização do método `existsByLogin`,
declarado no `ClienteRepository`.

O método foi removido, complementando o tratamento
do código morto identificado inicialmente.

**Resultado:** redução de código desnecessário, melhoria
da legibilidade e diminuição das violações identificadas
pelo Checkstyle.

| Evidência | Referência |
|---|---|
| Branch | [`refactor/007-dead-code-comments`](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/007-dead-code-comments) |
| Pull Request | [PR #7 — Remoção de código morto e comentários](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| Testes de proteção | `ServicoServiceTest.java`, `ClienteServiceTest.java`, `ClienteControllerTest.java` e suíte de caracterização |
| Relatórios | [Evidências da refatoração](evidencias/02-dead-code-comments/) |

### 3.5 CS-08 — Inappropriate Intimacy

**Categoria:** Acopladores (Couplers).

**Localização:** `ClienteController.java`.

**Problema:** o controller acessava diretamente o
`ClienteRepository` para realizar operações de login
e cadastro, além de utilizar a entidade `Cliente`
diretamente na comunicação com a API.

Essa estrutura aumentava o acoplamento entre as
camadas e permitia a exposição de informações
sensíveis, como a senha do cliente.

#### Antes

```java
private final ClienteService clienteService;
private final ClienteRepository clienteRepository;
```

O cadastro realizava a persistência diretamente no
controller.

```java
@PostMapping
public ResponseEntity<?> cadastrarCliente(
        @RequestBody Cliente cliente) {

    if (cliente.getLogin() == null
            || cliente.getSenha() == null) {
        return ResponseEntity.badRequest().body(
                Collections.singletonMap(
                        "error",
                        "Login e senha são obrigatórios"));
    }

    Cliente salvo = clienteRepository.save(cliente);

    return ResponseEntity.status(HttpStatus.CREATED)
            .body(salvo);
}
```

Além de realizar operações de persistência, o controller
retornava diretamente a entidade salva, incluindo
o campo de senha.

#### Técnicas aplicadas

- Move Method.
- Introduce Parameter Object.
- Substituição da entidade por DTOs.

#### Depois

O controller passou a depender exclusivamente do
`ClienteService`.

```java
private final ClienteService clienteService;

public ClienteController(ClienteService clienteService) {
    this.clienteService = clienteService;
}
```

A operação de cadastro passou a utilizar DTOs específicos
e delegar a persistência ao serviço.

```java
@PostMapping
public ResponseEntity<?> cadastrarCliente(
        @RequestBody ClienteCadastroDTO dto) {

    try {
        ClienteCadastroOutputDTO salvo =
                clienteService.cadastrarCliente(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(salvo);

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest()
                .body(Collections.singletonMap(
                        "error", e.getMessage()));
    }
}
```

No `ClienteService`, são realizadas a validação, a conversão
do DTO, a persistência e a conversão do resultado.

```java
public ClienteCadastroOutputDTO cadastrarCliente(
        ClienteCadastroDTO dto) {

    if (dto.login() == null || dto.senha() == null) {
        throw new IllegalArgumentException(
                "Login e senha são obrigatórios");
    }

    Cliente cliente = clienteMapper.toEntity(dto);
    Cliente salvo = clienteRepository.save(cliente);

    return clienteMapper.toCadastroDTO(salvo);
}
```

A operação de login também foi transferida para o serviço.

#### Correção identificada durante o code review

Durante a revisão do PR #11, foi identificado que
o DTO utilizado inicialmente na resposta do cadastro
ainda continha o campo de senha.

O apontamento foi classificado como bloqueante,
pois a exposição dessa informação representava
um problema de segurança já registrado no diagnóstico.

Para corrigir esse comportamento, foram separados
os DTOs de entrada e saída da operação de cadastro:

| DTO | Responsabilidade |
|---|---|
| `ClienteCadastroDTO` | Receber os dados necessários ao cadastro, incluindo a senha. |
| `ClienteCadastroOutputDTO` | Retornar os dados do cliente cadastrado, sem incluir a senha. |

O novo DTO de saída foi implementado da seguinte forma:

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

O `ClienteMapper` passou a realizar a conversão
da entidade para esse DTO específico.

```java
public ClienteCadastroOutputDTO toCadastroDTO(
        Cliente cliente) {

    return new ClienteCadastroOutputDTO(
            cliente.getIdCliente(),
            cliente.getLogin(),
            cliente.getName(),
            cliente.getTelefone(),
            cliente.getRole()
    );
}
```

Os testes automatizados do controller, serviço e mapper
foram atualizados para utilizar o novo DTO.

Também foi incluída uma verificação da ausência
do campo `senha` no JSON retornado pelo cadastro.

Essa correção representa uma alteração pontual
no contrato original da API, justificada por questões
de segurança e registrada no diagnóstico e no Changelog.

**Resultado:** redução do acoplamento entre a camada web
e a persistência, separação de responsabilidades,
maior facilidade para testar o controller isoladamente
e eliminação da exposição da senha na resposta
do cadastro de clientes.

Os demais problemas relacionados ao armazenamento
de senhas, autenticação, autorização e exclusão
de clientes permaneceram fora do escopo das refatorações.

| Evidência | Referência |
|---|---|
| Branch | [`refactor/011-desacopla-controller`](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/011-desacopla-controller) |
| Pull Request | [PR #11 — Desacoplamento do ClienteController e introdução do enum Role](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |
| Code review | [Comentário bloqueante sobre a exposição da senha](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882) |
| Testes de proteção | `ClienteControllerTest.java`, `ClienteServiceTest.java` e `ClienteMapperTest.java` |
| Relatórios | [Evidências da refatoração](evidencias/06-controller-primitive-obsession/) |

## 4. Demais smells refatorados

| ID | Smell | Alteração realizada | Técnica |
|---|---|---|---|
| CS-02 | Primitive Obsession | Criação do enum `Role`, com os valores `USER` e `ADMIN`, e utilização na entidade e nos DTOs. | Replace Type Code with Class |
| CS-05 | Duplicate Code | Centralização das conversões nos mappers, das operações de mensagens e da validação de propriedade das conversas. | Extract Method e Move Method |
| CS-07 | Comments | Remoção de comentários obsoletos e relacionados ao histórico de modificações. | Remoção de comentários desnecessários |
| CS-09 | Message Chains | Criação do método `pertenceAo(UUID idCliente)` na entidade `Conversa`. | Hide Delegate |

### Exemplo — Primitive Obsession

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

O enum restringe os valores possíveis, mantendo a
representação textual na persistência.

No DTO de cadastro, o valor `USER` também passou
a ser utilizado como padrão quando o papel informado
é nulo.

Essa alteração reduz a possibilidade de representação
de papéis inválidos no domínio.

### Exemplo — Message Chains

Antes:

```java
conversa.getCliente().getIdCliente().equals(idCliente);
```

Depois:

```java
conversa.pertenceAo(idCliente);
```

Implementação na entidade `Conversa`:

```java
public boolean pertenceAo(UUID idCliente) {
    return cliente.getIdCliente().equals(idCliente);
}
```

Essa alteração encapsula a navegação entre as entidades.

Os serviços passaram a utilizar um método que representa
diretamente a intenção da validação, sem precisar
conhecer a estrutura interna dos objetos.

## 5. Grupos de técnicas de refatoração

As refatorações contemplaram técnicas de quatro grupos
diferentes do catálogo estudado no Tópico 11.

| Grupo | Técnicas aplicadas |
|---|---|
| Composição de métodos | Extract Method |
| Movimentação de recursos | Move Method, Extract Class e Hide Delegate |
| Organização de dados | Replace Magic Number with Symbolic Constant e Replace Type Code with Class |
| Simplificação de chamadas | Rename Method, Remove Parameter e Introduce Parameter Object |

Dessa forma, foram contemplados os quatro grupos mínimos
exigidos para o trabalho.

## 6. Resultados da análise de smells

| ID | Code smell | Situação após as refatorações |
|---|---|---|
| CS-01 | Large Class | Tratado mediante extração de responsabilidades. |
| CS-02 | Primitive Obsession | Tratado mediante criação do enum Role. |
| CS-03 | Alternative Classes with Different Interfaces | Tratado mediante centralização das operações de mensagens. |
| CS-04 | Shotgun Surgery | Tratado mediante centralização das conversões. |
| CS-05 | Duplicate Code | Tratado nos pontos identificados no diagnóstico. |
| CS-06 | Dead Code | Métodos e dependências identificados removidos. |
| CS-07 | Comments | Comentários obsoletos identificados removidos. |
| CS-08 | Inappropriate Intimacy | Acesso direto ao repositório removido do ClienteController e separação dos DTOs de entrada e saída. |
| CS-09 | Message Chains | Navegação encapsulada nos pontos de validação de propriedade da conversa. |

### 6.1 Indicadores de tratamento

| Indicador | Quantidade |
|---|---:|
| Smells catalogados inicialmente | 9 |
| Categorias contempladas | 5 |
| Smells que receberam refatorações | 9 |
| Smells catalogados sem intervenção | 0 |
| Grupos de técnicas aplicados | 4 |
| Refatorações estruturais realizadas | 5 |

Todos os smells catalogados receberam intervenções.

Entretanto, esse resultado não significa que todos os
code smells existentes no sistema foram eliminados.
A análise e as refatorações ficaram restritas aos pontos
identificados no diagnóstico inicial.

### 6.2 Problemas remanescentes

Algumas características do código permaneceram fora
do escopo das refatorações estruturais.

| Característica | Localização | Justificativa |
|---|---|---|
| Lista extensa de parâmetros | `ServicoDTO.java` | Preservação da estrutura de representação dos dados. |
| Quantidade de dependências | `ServicoService.java` | Manutenção da injeção explícita das dependências necessárias. |
| Nomenclatura fora do padrão camelCase | `Mensagem.java` | Preservação dos contratos de persistência e comunicação da API. |
| Underscores em métodos de consulta | Repositories | Manutenção das consultas derivadas do Spring Data JPA. |

Essas características correspondem às violações
remanescentes identificadas pelo Checkstyle após
as cinco refatorações estruturais.

O tratamento dessas ocorrências foi encaminhado
para a etapa de finalização das ferramentas de qualidade,
por meio de supressões específicas e justificadas.

As supressões não representam a eliminação de code smells
ou a alteração estrutural do código, mas a configuração
de exceções para situações justificadas no contexto
do projeto.

A configuração das supressões está associada ao
[PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16).

### 6.3 Limitações funcionais e de segurança

Durante o diagnóstico inicial, foram identificados
problemas funcionais e de segurança que não correspondem
diretamente a code smells.

A exposição da senha na resposta do cadastro foi corrigida
durante o code review do PR #11.

Os demais problemas permaneceram fora do escopo
das refatorações, incluindo:

- Armazenamento da senha em texto puro durante o cadastro.
- Inconsistências no processo de autenticação.
- Inversão dos campos login e role na resposta de login.
- Possibilidade de informar ADMIN durante o cadastro.
- Ausência de exclusão efetiva do cliente.
- Diferenças de validação entre os endpoints de mensagens.
- Configuração de segurança com rotas liberadas.

Essas limitações estão registradas no
[Diagnóstico inicial](../DIAGNOSTICO.md) e no
[Changelog](../CHANGELOG.md).

Devem ser consideradas em futuras alterações,
especialmente antes de uma eventual utilização
do sistema em produção.

## 7. Evolução dos indicadores de qualidade

| Etapa | Violações Checkstyle | Cobertura de instruções | Cobertura de branches |
|---|---:|---:|---:|
| Baseline | 34 | 89% | 80% |
| Dead Code e Comments | 22 | 90% | 82% |
| Centralização dos mappers | 22 | 89% | 83% |
| Unificação dos serviços | 20 | 90% | 86% |
| Large Class e Message Chains | 15 | 90% | 86% |
| Primitive Obsession e Inappropriate Intimacy | 13 | 91% | 86% |

Até a conclusão das cinco refatorações estruturais,
foi observada uma redução de aproximadamente 61,8%
nas violações identificadas pelo Checkstyle.

A cobertura de instruções aumentou de 89% para 91%,
enquanto a cobertura de branches aumentou de 80%
para 86%.

As violações do Checkstyle são indicadores de conformidade
com padrões de código e não correspondem diretamente
à quantidade de code smells identificados.

Os resultados apresentados nesta tabela correspondem
às medições realizadas durante as etapas de refatoração
estrutural, antes dos ajustes finais das ferramentas
de qualidade e das correções solicitadas durante
os code reviews.

Os resultados das supressões justificadas do Checkstyle
e as métricas finais devem ser apresentados separadamente,
após a execução da validação final do projeto.

Os detalhes da cobertura e dos testes estão disponíveis
em [Cobertura de Testes](02-cobertura-de-testes.md).

## 8. Validação das refatorações

As refatorações foram acompanhadas pela execução
dos testes automatizados e das ferramentas de
qualidade configuradas no projeto.

A validação incluiu:

- Execução dos testes de caracterização.
- Implementação de testes adicionais.
- Verificação dos padrões de código com Checkstyle.
- Medição da cobertura com JaCoCo.
- Análise estática com SonarQube Cloud.
- Revisão das alterações por outros integrantes.
- Correção dos apontamentos realizados nos code reviews.
- Execução das verificações automatizadas por meio
  da integração contínua.

O GitHub Actions foi integrado ao projeto por meio
do [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15).

O workflow automatiza a execução dos testes,
das verificações do Checkstyle, da geração do relatório
de cobertura e da validação das mensagens de commit
nas Pull Requests.

Os detalhes da configuração estão disponíveis em
[Ferramentas](03-ferramentas.md) e
[Organização do repositório](05-repositorio.md).

## Evidências

### Código-fonte

- [Versão original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Diagnóstico inicial](../DIAGNOSTICO.md)

### Pull Requests das refatorações

| Pull Request | Refatoração |
|---|---|
| [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Remoção de código morto e comentários. |
| [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Centralização das conversões nos mappers. |
| [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação dos serviços de mensagens. |
| [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Reorganização das responsabilidades dos serviços. |
| [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Desacoplamento do ClienteController e introdução do enum Role. |

### Relatórios

- [Relatório inicial do Checkstyle](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Baseline inicial](evidencias/01-antes-das-refatoracoes/)
- [Dead Code e Comments](evidencias/02-dead-code-comments/)
- [Centralização dos mappers](evidencias/03-centralizacao-mappers/)
- [Unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Large Class e Message Chains](evidencias/05-large-class-message-chains/)
- [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/)

### Integração contínua

- [Workflow de CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

### Comandos de validação

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

```powershell
.\mvnw.cmd checkstyle:checkstyle
```

Relatórios gerados:

- `target/site/jacoco/index.html`
- `target/reports/checkstyle.html`

## Roteiro de 1 minuto

Inicialmente, foram identificados nove code smells no
backend do Pisciclean, contemplando as cinco categorias
estudadas na disciplina.

As refatorações foram organizadas em cinco etapas,
utilizando técnicas de quatro grupos diferentes do
catálogo de refatoração.

Como exemplos, podemos destacar a extração da geração
de resumos do ServicoService, a centralização das
conversões nos mappers e o desacoplamento do
ClienteController da camada de persistência.

Durante os code reviews, também foram realizadas
melhorias complementares, incluindo a correção
da exposição da senha na resposta do cadastro.

Todos os smells identificados receberam intervenções,
com validação por meio de testes automatizados e
ferramentas de qualidade.

Ao final das refatorações estruturais, as violações
do Checkstyle foram reduzidas de 34 para 13,
representando uma redução de aproximadamente 61,8%.

A cobertura de instruções aumentou de 89% para 91%,
demonstrando a manutenção e a ampliação da cobertura
dos testes durante o processo de refatoração.