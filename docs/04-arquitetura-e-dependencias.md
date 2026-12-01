# 04 — Arquitetura e Dependências

## 1. Organização arquitetural

O backend do Pisciclean foi desenvolvido utilizando Spring
Boot, com uma arquitetura organizada em camadas.

Desde a versão original, o projeto apresentava uma divisão
entre controllers, services, repositories, entities, DTOs
e mappers.

Entretanto, algumas responsabilidades estavam distribuídas
de maneira inadequada entre essas camadas, ocasionando
duplicação de código, acoplamento excessivo e dificuldades
de manutenção.

As refatorações realizadas buscaram melhorar a organização
interna do sistema, sem substituir sua arquitetura original.

Também foram realizados ajustes complementares durante
os code reviews, buscando melhorar a legibilidade,
o encapsulamento e a segurança dos dados retornados
pela aplicação.

## 2. Responsabilidades das camadas

| Camada | Responsabilidade |
|---|---|
| Controllers | Receber requisições HTTP, delegar operações e retornar respostas. |
| Services | Processar as regras de negócio e coordenar as operações da aplicação. |
| Repositories | Realizar operações de persistência e consulta ao banco de dados. |
| Entities | Representar as entidades do domínio e seus relacionamentos. |
| DTOs | Transferir dados entre as camadas e representar entradas e saídas da API. |
| Mappers | Realizar conversões entre entidades e DTOs. |
| Componentes auxiliares | Executar responsabilidades específicas extraídas dos serviços. |

## 3. Arquitetura antes das refatorações

Na versão original, foram identificados problemas na
distribuição das responsabilidades entre as classes.

Entre os principais problemas estavam:

- Acesso direto do ClienteController ao ClienteRepository.
- Operações de mensagens distribuídas entre ConversaService
  e MensagemService.
- Conversões de entidades para DTOs realizadas manualmente
  em diferentes classes.
- Concentração da geração de resumos no ServicoService.
- Navegação direta pelos relacionamentos das entidades.
- Dependências injetadas que não eram utilizadas.
- Utilização direta da entidade Cliente nas entradas
  e respostas da operação de cadastro.

### 3.1 Diagrama da arquitetura original

O diagrama apresenta as principais dependências envolvidas
nos problemas identificados durante o diagnóstico.

```mermaid
flowchart TD
    APP[Aplicativo Mobile]

    subgraph Controllers
        CC[ClienteController]
        CO[ConversaController]
        MC[MensagemController]
        SC[ServicoController]
    end

    subgraph Services
        CS[ClienteService]
        COS[ConversaService]
        MS[MensagemService]
        SS[ServicoService]
        RES[Geracao de resumo]
        CONV[Conversoes manuais de DTOs]
    end

    subgraph Repositories
        CR[ClienteRepository]
        COR[ConversaRepository]
        MR[MensagemRepository]
        SR[ServicoRepository]
    end

    subgraph Mappers
        CM[ClienteMapper]
        COM[ConversaMapper]
        MM[MensagemMapper]
        SM[ServicoMapper]
    end

    DB[(PostgreSQL)]

    APP --> CC
    APP --> CO
    APP --> MC
    APP --> SC

    CC --> CS
    CC --> CR
    CO --> COS
    MC --> MS
    SC --> SS

    CS --> CR
    CS --> CM

    COS --> COR
    COS --> CR
    COS --> MR
    COS --> CONV

    MS --> MR
    MS --> COR
    MS --> MM

    SS --> SR
    SS --> CR
    SS --> COR
    SS --> MR
    SS --> SM
    SS --> RES

    CR --> DB
    COR --> DB
    MR --> DB
    SR --> DB

    style CC fill:#fce8e6,stroke:#c62828,color:#222
    style COS fill:#fce8e6,stroke:#c62828,color:#222
    style SS fill:#fce8e6,stroke:#c62828,color:#222
    style CONV fill:#fce8e6,stroke:#c62828,color:#222
    style RES fill:#fce8e6,stroke:#c62828,color:#222

    linkStyle 5 stroke:#c62828,stroke-width:3px
```

Os elementos destacados representam os principais pontos
de concentração de responsabilidades e acoplamento
identificados no diagnóstico.

O diagrama é uma representação simplificada das
dependências relevantes às refatorações, não incluindo
todos os relacionamentos existentes no projeto.

## 4. Arquitetura após as refatorações

Após as refatorações, as responsabilidades foram
reorganizadas entre os componentes existentes.

Também foram introduzidos novos elementos para melhorar
a representação dos dados e a separação das operações.

As principais alterações foram:

- Remoção da dependência direta do ClienteRepository
  no ClienteController.
- Transferência das operações de login e cadastro
  para o ClienteService.
- Centralização das operações de mensagens no MensagemService.
- Centralização das conversões nos mappers.
- Extração da geração de resumos para ResumoChatGenerator.
- Encapsulamento da validação de propriedade das conversas.
- Criação de DTOs específicos para as operações de cadastro
  e login.
- Separação dos DTOs de entrada e saída do cadastro.
- Criação do enum Role.
- Remoção de dependências e métodos sem utilização.

### 4.1 Diagrama da arquitetura refatorada

```mermaid
flowchart TD
    APP[Aplicativo Mobile]

    subgraph Controllers
        CC[ClienteController]
        CO[ConversaController]
        MC[MensagemController]
        SC[ServicoController]
    end

    subgraph Services
        CS[ClienteService]
        COS[ConversaService]
        MS[MensagemService]
        SS[ServicoService]
        RG[ResumoChatGenerator]
    end

    subgraph Repositories
        CR[ClienteRepository]
        COR[ConversaRepository]
        MR[MensagemRepository]
        SR[ServicoRepository]
    end

    subgraph Mappers
        CM[ClienteMapper]
        COM[ConversaMapper]
        MM[MensagemMapper]
        SM[ServicoMapper]
    end

    subgraph Entities
        CON[Conversa]
        CLI[Cliente]
        ROLE[Role]
    end

    subgraph DTOs
        CAD[ClienteCadastroDTO]
        OUT[ClienteCadastroOutputDTO]
        LOG[ClienteLoginRequestDTO]
        MI[MensagemInput]
    end

    DB[(PostgreSQL)]

    APP --> CC
    APP --> CO
    APP --> MC
    APP --> SC

    CC --> CS
    CC --> CAD
    CC --> OUT
    CC --> LOG

    CO --> COS
    CO --> MS
    MC --> MS
    SC --> SS

    CS --> CR
    CS --> CM

    COS --> COR
    COS --> CR
    COS --> COM
    COS --> CM

    MS --> MR
    MS --> COR
    MS --> MM
    MS --> MI
    MS --> CON

    SS --> SR
    SS --> CR
    SS --> COR
    SS --> MR
    SS --> SM
    SS --> RG
    SS --> CON

    COM --> CM
    SM --> CM

    CM --> OUT
    CLI --> ROLE

    CR --> DB
    COR --> DB
    MR --> DB
    SR --> DB

    style RG fill:#e8f5e9,stroke:#2e7d32,color:#222
    style ROLE fill:#e8f5e9,stroke:#2e7d32,color:#222
    style MI fill:#e8f5e9,stroke:#2e7d32,color:#222
    style CAD fill:#e8f5e9,stroke:#2e7d32,color:#222
    style OUT fill:#e8f5e9,stroke:#2e7d32,color:#222
    style LOG fill:#e8f5e9,stroke:#2e7d32,color:#222
    style CM fill:#e8f5e9,stroke:#2e7d32,color:#222
```

Os elementos destacados representam componentes criados
ou diretamente relacionados à reorganização das
responsabilidades.

A arquitetura refatorada mantém a divisão original em
camadas, mas melhora a distribuição das operações e
a direção das dependências nos pontos analisados.

O ClienteCadastroOutputDTO foi incorporado durante
o code review do PR #11, complementando a separação
das responsabilidades entre as camadas e evitando
a exposição da senha na resposta do cadastro.

Assim como o diagrama original, esta representação
apresenta um recorte das principais dependências,
não correspondendo a um levantamento completo de
todos os relacionamentos existentes.

## 5. Direção das dependências

### 5.1 Antes das refatorações

O ClienteController dependia diretamente tanto do
ClienteService quanto do ClienteRepository.

```mermaid
flowchart LR
    A[ClienteController] --> B[ClienteService]
    A --> C[ClienteRepository]
    B --> C

    linkStyle 1 stroke:#c62828,stroke-width:3px
```

Essa estrutura permitia que o controller realizasse
operações de persistência sem passar pela camada
responsável pelas regras de negócio.

Trecho original:

```java
private final ClienteService clienteService;
private final ClienteRepository clienteRepository;
```

O controller realizava diretamente as consultas de
autenticação e a persistência dos dados de cadastro.

### 5.2 Após as refatorações

As operações de cadastro e autenticação foram
transferidas para o ClienteService.

```mermaid
flowchart LR
    A[ClienteController] --> B[ClienteService]
    B --> C[ClienteRepository]
    B --> D[ClienteMapper]
```

O controller passou a possuir somente uma dependência
injetada.

```java
private final ClienteService clienteService;

public ClienteController(ClienteService clienteService) {
    this.clienteService = clienteService;
}
```

Dessa forma, o acesso à persistência relacionado às
operações de clientes passou a ser intermediado
pelo serviço.

Essa alteração está relacionada ao smell CS-08
(Inappropriate Intimacy).

### 5.3 Separação dos dados de entrada e saída

Na versão original, a entidade Cliente era utilizada
diretamente como entrada e resposta da operação
de cadastro.

Além de aumentar o acoplamento entre a API e o modelo
de persistência, essa abordagem permitia o retorno
de informações que não deveriam ser disponibilizadas
ao consumidor da API.

Durante a refatoração, foram introduzidos DTOs
específicos para as operações de cadastro e login.

No code review do PR #11, foi identificado que o DTO
inicialmente utilizado na resposta do cadastro ainda
continha a senha do cliente.

Para solucionar esse problema, foi criado o
ClienteCadastroOutputDTO.

| Componente | Responsabilidade |
|---|---|
| `ClienteCadastroDTO` | Representar os dados recebidos na requisição de cadastro. |
| `ClienteCadastroOutputDTO` | Representar os dados retornados após o cadastro, sem incluir a senha. |
| `ClienteLoginRequestDTO` | Representar os dados recebidos na operação de autenticação. |
| `ClienteLoginDTO` | Representar os dados retornados pela operação de autenticação. |
| `ClienteMapper` | Realizar as conversões entre entidades e DTOs. |

O DTO de saída do cadastro possui a seguinte estrutura:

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

Dessa forma, a representação dos dados retornados pela
API não depende diretamente dos atributos existentes
na entidade de persistência.

### 5.4 Fluxo da operação de cadastro

```mermaid
flowchart TD
    A[Requisicao HTTP POST /cliente]
    B[ClienteCadastroDTO]
    C[ClienteController]
    D[ClienteService]
    E[Validacao dos dados]
    F[ClienteMapper.toEntity]
    G[ClienteRepository.save]
    H[(PostgreSQL)]
    I[ClienteMapper.toCadastroDTO]
    J[ClienteCadastroOutputDTO]
    K[Resposta HTTP 201 sem senha]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G --> H
    G --> I
    I --> J
    J --> K

    style J fill:#e8f5e9,stroke:#2e7d32,color:#222
    style K fill:#e8f5e9,stroke:#2e7d32,color:#222
```

A operação de cadastro passou a delegar a validação,
conversão e persistência ao ClienteService.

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

O ClienteController permanece responsável pelo recebimento
da requisição e pela definição da resposta HTTP.

Essa organização melhora a separação das responsabilidades
e permite testar cada componente de maneira isolada.

A remoção da senha da resposta representa uma correção
pontual de segurança e uma alteração intencional
no contrato original da API.

A forma de armazenamento das senhas e os demais problemas
de autenticação permaneceram fora do escopo.

**Evidência:**

[PR #11 — Desacoplamento do ClienteController e introdução do enum Role](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

## 6. Centralização das conversões nos mappers

Na versão original, a construção de ClienteOutputDTO
era realizada em diferentes classes.

```mermaid
flowchart TD
    A[ConversaService] --> D[Conversao manual]
    B[ConversaMapper] --> E[Conversao manual]
    C[ServicoMapper] --> F[Conversao manual]

    D --> G[ClienteOutputDTO]
    E --> G
    F --> G
```

Essa duplicação fazia com que uma alteração na
representação dos dados do cliente exigisse modificações
em diferentes pontos do código.

Após a refatoração, as conversões foram centralizadas
no ClienteMapper.

```mermaid
flowchart TD
    A[ConversaService] --> D[ClienteMapper]
    B[ConversaMapper] --> D
    C[ServicoMapper] --> D
    E[ClienteService] --> D

    D --> F[ClienteOutputDTO]
    D --> G[ClienteCadastroOutputDTO]
```

O método responsável pela conversão dos dados gerais
do cliente é:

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

Para a operação de cadastro, foi implementada uma
conversão específica:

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

Essa reorganização reduz a quantidade de pontos
que precisam ser modificados quando ocorre uma
alteração nos dados expostos pelos DTOs.

A existência de diferentes DTOs permite representar
os dados necessários a cada operação, evitando
a utilização indiscriminada da entidade de persistência.

Durante o code review do PR #8, também foi ajustada
a organização interna do ConversaMapper, buscando
maior consistência na disposição dos atributos,
construtores e métodos.

**Smells relacionados:**

- CS-04 — Shotgun Surgery.
- CS-05 — Duplicate Code.

**Técnicas aplicadas:**

- Move Method.
- Reutilização de métodos existentes.

**Evidências:**

- [PR #8 — Centralização dos mappers](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8)
- [PR #11 — Separação dos DTOs](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

## 7. Separação das operações de mensagens

As operações de criação e listagem de mensagens
estavam distribuídas entre duas classes:

- ConversaService.
- MensagemService.

Essa distribuição gerava duplicação de responsabilidades
e diferenças nas interfaces utilizadas para operações
semelhantes.

### 7.1 Antes

```mermaid
flowchart TD
    A[ConversaController] --> B[ConversaService]
    C[MensagemController] --> D[MensagemService]

    B --> E[Criar mensagens]
    B --> F[Listar mensagens]

    D --> G[Criar mensagens]
    D --> H[Listar mensagens]
```

### 7.2 Depois

```mermaid
flowchart TD
    A[ConversaController] --> B[ConversaService]
    A --> D[MensagemService]
    C[MensagemController] --> D

    B --> E[Criar e listar conversas]

    D --> F[Criar mensagens]
    D --> G[Listar mensagens]
```

O MensagemService passou a concentrar as operações
relacionadas às mensagens.

O ConversaService passou a concentrar as operações
relacionadas às conversas.

Também foi criado o record MensagemInput para agrupar
os parâmetros necessários à criação de mensagens.

```java
public record MensagemInput(
        UUID idConversa,
        String remetente,
        String texto,
        byte[] imagem
) {
    // Implementacoes de equals, hashCode e toString.
}
```

O trecho apresenta a estrutura do record, omitindo
as implementações auxiliares.

A implementação dos métodos equals, hashCode e toString
foi realizada considerando os apontamentos do SonarQube
relacionados à utilização de um array dentro do record.

Também foram adicionados testes específicos para
validar esses comportamentos.

As diferenças de comportamento entre os endpoints
existentes foram preservadas, incluindo o tratamento
de imagens e as validações de propriedade das conversas.

### 7.3 Centralização das validações

Durante o code review, foi identificada a repetição
da lógica responsável por buscar uma conversa
e validar sua propriedade.

Essa responsabilidade foi centralizada em um método
auxiliar denominado buscarConversaDoCliente.

A alteração complementou a reorganização das operações
de mensagens e reduziu a duplicação de código
dentro do serviço.

Posteriormente, com a criação do método pertenceAo
na entidade Conversa, a validação passou a utilizar
uma operação que representa diretamente a intenção
do comportamento.

**Smells relacionados:**

- CS-03 — Alternative Classes with Different Interfaces.
- CS-05 — Duplicate Code.
- CS-09 — Message Chains.

**Técnicas aplicadas:**

- Move Method.
- Rename Method.
- Introduce Parameter Object.
- Extract Method.

**Evidência:**

[PR #9 — Unificação dos serviços de mensagens](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9)

## 8. Extração de responsabilidades do ServicoService

Na versão original, o ServicoService concentrava
diferentes responsabilidades:

- Criação de solicitações.
- Consulta de serviços.
- Atualização de status.
- Validação de propriedade das conversas.
- Geração de resumos do chatbot.

A geração de resumos foi identificada como uma
responsabilidade que poderia ser extraída para
um componente específico.

### 8.1 Antes

```mermaid
flowchart TD
    A[ServicoService] --> B[Criacao de solicitacoes]
    A --> C[Consulta de servicos]
    A --> D[Atualizacao de status]
    A --> E[Validacao de conversas]
    A --> F[Geracao de resumo]
```

### 8.2 Depois

```mermaid
flowchart TD
    A[ServicoService] --> B[Criacao de solicitacoes]
    A --> C[Consulta de servicos]
    A --> D[Atualizacao de status]
    A --> E[Coordenacao da validacao]
    A --> F[ResumoChatGenerator]

    E --> G[Conversa.pertenceAo]
    F --> H[Geracao de resumo]
```

Foi criado o componente ResumoChatGenerator, responsável
pela geração do resumo textual das conversas.

O componente não acessa diretamente os repositories,
recebendo os dados necessários por meio dos parâmetros
de seu método.

O ServicoService utiliza o novo componente por
injeção de dependência.

```java
private final ResumoChatGenerator resumoChatGenerator;
```

Também foram extraídos métodos auxiliares para vincular
conversas às solicitações e validar sua propriedade.

A quantidade de dependências do ServicoService aumentou
com a inclusão do novo componente, mas a responsabilidade
pela geração dos resumos deixou de estar concentrada
na classe.

Portanto, essa alteração representa principalmente
uma melhoria de coesão e separação de responsabilidades,
e não uma redução numérica das dependências desse serviço.

### 8.3 Padronização das constantes

Durante a extração da geração de resumos, os limites
utilizados pelo componente foram representados por
constantes simbólicas.

Durante o code review do PR #10, também foi sugerida
a substituição de textos fixos por constantes,
resultando na criação de:

- `REMETENTE_DESCONHECIDO`.
- `SUFIXO_TRUNCAMENTO`.

Essas alterações melhoram a legibilidade e a organização
do componente, evitando a utilização direta de
valores cujo significado poderia não estar evidente.

O comportamento da geração dos resumos foi preservado.

**Smell relacionado:** CS-01 — Large Class.

**Técnicas aplicadas:**

- Extract Class.
- Move Method.
- Extract Method.
- Replace Magic Number with Symbolic Constant.

**Evidência:**

[PR #10 — Reorganização das responsabilidades dos serviços](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)

## 9. Encapsulamento dos relacionamentos entre entidades

Antes das refatorações, os serviços precisavam navegar
pela estrutura interna da entidade Conversa para
validar se ela pertencia a determinado cliente.

### Antes

```java
conversa.getCliente().getIdCliente().equals(idCliente);
```

### Depois

A validação passou a ser disponibilizada por um
método da própria entidade Conversa.

```java
public boolean pertenceAo(UUID idCliente) {
    return cliente.getIdCliente().equals(idCliente);
}
```

Os serviços passaram a utilizar:

```java
conversa.pertenceAo(idCliente);
```

Essa alteração encapsula a navegação entre os objetos
e reduz o conhecimento que os serviços precisam ter
sobre a estrutura interna das entidades.

```mermaid
flowchart LR
    subgraph Antes
        A[Service] --> B[Conversa]
        B --> C[Cliente]
        C --> D[IdCliente]
    end

    subgraph Depois
        E[Service] --> F[Conversa.pertenceAo]
        F --> G[Validacao interna]
    end
```

A responsabilidade pela identificação da propriedade
da conversa permanece associada à entidade que
possui os dados necessários para essa validação.

**Smells relacionados:**

- CS-09 — Message Chains.
- CS-05 — Duplicate Code.

**Técnica aplicada:** Hide Delegate.

## 10. Injeção de dependências

O projeto utiliza injeção de dependências por construtor,
permitindo que o Spring gerencie a criação e a
disponibilização dos componentes.

Essa abordagem evita que os serviços precisem
instanciar diretamente suas dependências.

Exemplo do ClienteService:

```java
public ClienteService(
        ClienteMapper clienteMapper,
        ClienteRepository clienteRepository,
        PasswordEncoder passwordEncoder
) {
    this.clienteMapper = clienteMapper;
    this.clienteRepository = clienteRepository;
    this.passwordEncoder = passwordEncoder;
}
```

As dependências são declaradas como atributos finais,
atribuídos durante a construção do objeto.

### 10.1 Benefícios

| Benefício | Impacto |
|---|---|
| Dependências explícitas | Facilita a identificação dos componentes utilizados por cada classe. |
| Testabilidade | Permite substituir dependências por mocks durante os testes. |
| Organização | Evita a criação direta de componentes dentro dos serviços. |
| Manutenção | Facilita alterações na implementação dos componentes. |
| Imutabilidade das referências | Evita a substituição das dependências após a construção do objeto. |

A injeção de dependências já estava presente na versão
original e foi mantida durante as refatorações.

Também foi utilizada nos componentes reorganizados
e nas novas dependências entre os mappers.

### 10.2 Injeção de dependências e inversão de dependências

A injeção de dependências é um mecanismo utilizado
para disponibilizar os componentes necessários
ao funcionamento de uma classe.

O princípio da inversão de dependências, por sua vez,
estabelece que módulos de alto nível não devem
depender diretamente de detalhes de implementação,
priorizando abstrações quando apropriado.

No projeto, a utilização das interfaces dos repositories
permite que os serviços dependam dos contratos
de persistência disponibilizados pelo Spring Data JPA.

Entretanto, a utilização de injeção por construtor
não significa, isoladamente, que todos os componentes
atendam integralmente ao princípio da inversão
de dependências.

As refatorações buscaram melhorar os relacionamentos
existentes sem introduzir abstrações desnecessárias
ou substituir completamente a arquitetura original.

## 11. Dependências circulares

Dependências circulares ocorrem quando duas ou mais
classes dependem umas das outras direta ou indiretamente,
formando um ciclo.

Exemplo ilustrativo:

```mermaid
flowchart LR
    A[Componente A] --> B[Componente B]
    B --> A
```

Nos principais relacionamentos analisados durante
as refatorações, não foram identificados ciclos
de dependências entre os componentes injetados.

Por exemplo, ServicoMapper e ConversaMapper passaram
a depender de ClienteMapper, sem que ClienteMapper
dependa desses dois componentes.

```mermaid
flowchart TD
    A[ServicoMapper] --> C[ClienteMapper]
    B[ConversaMapper] --> C
```

A centralização das operações de mensagens também
foi realizada sem criar uma dependência mútua
entre ConversaService e MensagemService.

O teste de carregamento do contexto do Spring Boot
auxilia na identificação de problemas na criação
e na injeção dos componentes.

```java
@SpringBootTest
@ActiveProfiles("test")
class BackendPiscinaApplicationTests {

    @Test
    void contextLoads() {
    }
}
```

A utilização do perfil de testes com H2 permite
validar o carregamento do contexto sem depender
de uma instância externa do PostgreSQL.

Entretanto, esse teste não substitui uma análise
automatizada completa das dependências entre todas
as classes e pacotes.

## 12. Métricas de acoplamento

Para avaliar as alterações estruturais, foram
consideradas as seguintes métricas:

| Métrica | Descrição |
|---|---|
| Fan-in | Quantidade de componentes que dependem de determinado componente. |
| Fan-out | Quantidade de componentes dos quais determinado componente depende. |
| Instabilidade | Relação entre as dependências de saída e o total de dependências de entrada e saída. |

A instabilidade pode ser calculada pela fórmula:

```text
I = Fan-out / (Fan-in + Fan-out)
```

Valores próximos de zero indicam maior estabilidade
estrutural, enquanto valores próximos de um indicam
maior dependência de outros componentes, considerando
o recorte analisado.

### 12.1 Comparação das dependências injetadas

Foi realizada uma comparação manual das dependências
injetadas por construtor nos componentes selecionados.

| Componente | Antes | Depois | Observação |
|---|---:|---:|---|
| ClienteController | 2 | 1 | Remoção da dependência direta do ClienteRepository. |
| ClienteService | 3 | 3 | Manutenção das dependências necessárias. |
| ServicoService | 5 | 6 | Inclusão do ResumoChatGenerator para separar responsabilidades. |
| ClienteMapper | 0 | 0 | Componente responsável pelas conversões de clientes. |
| ResumoChatGenerator | Não existia | 0 | Componente criado sem dependências injetadas. |

Essa comparação representa uma medida parcial de
fan-out baseada nas dependências injetadas, não
incluindo todos os tipos referenciados pelas classes.

### 12.2 Análise localizada do acoplamento

| Indicador | Antes | Depois |
|---|---:|---:|
| Dependências injetadas no ClienteController | 2 | 1 |
| Dependências diretas do ClienteController com repositories | 1 | 0 |
| Serviços responsáveis pelas operações de mensagens | 2 | 1 |
| Componentes específicos para geração de resumos | 0 | 1 |
| Representação do papel do cliente por enum | Não | Sim |
| DTOs específicos de entrada e saída do cadastro | Não | Sim |
| Retorno direto da entidade no cadastro | Sim | Não |

A quantidade de dependências injetadas no
ClienteController foi reduzida em 50%.

Além disso, foi eliminada a dependência direta entre
o ClienteController e a camada de persistência.

A separação dos DTOs de cadastro também reduziu
a dependência da representação externa dos dados
em relação à estrutura da entidade Cliente.

### 12.3 Interpretação dos resultados

A redução de dependências não foi utilizada como
único critério de qualidade arquitetural.

No caso do ServicoService, por exemplo, a inclusão
do ResumoChatGenerator aumentou a quantidade de
dependências injetadas.

Entretanto, essa alteração permitiu retirar uma
responsabilidade da classe, melhorando sua coesão
e facilitando a manutenção da lógica de geração
de resumos.

Portanto, a avaliação considerou tanto a quantidade
quanto a finalidade das dependências existentes.

### 12.4 Limitações da medição

Não foi utilizada uma ferramenta específica para
calcular automaticamente fan-in, fan-out e instabilidade
de todas as classes do projeto.

As medições apresentadas foram realizadas por inspeção
das dependências estruturais dos componentes envolvidos
nas refatorações.

Por esse motivo, não foram atribuídos valores globais
de instabilidade à arquitetura.

A análise considera as mudanças localizadas e seus
impactos na separação de responsabilidades, coesão
e acoplamento.

## 13. Impacto na testabilidade

A reorganização das responsabilidades facilitou
o isolamento dos componentes durante a implementação
dos testes automatizados.

### 13.1 ClienteController

Antes das refatorações, os testes do ClienteController
precisavam simular duas dependências:

```java
@Mock
private ClienteService clienteService;

@Mock
private ClienteRepository clienteRepository;
```

O controller era instanciado da seguinte forma:

```java
controller = new ClienteController(
        clienteService,
        clienteRepository);
```

Após a refatoração, somente o ClienteService precisa
ser simulado.

```java
@Mock
private ClienteService clienteService;
```

```java
controller = new ClienteController(clienteService);
```

As regras de cadastro e autenticação passaram a ser
testadas no ClienteServiceTest, enquanto o
ClienteControllerTest passou a concentrar a verificação
dos retornos HTTP e da delegação das operações.

Durante o code review do PR #11, os testes também
foram atualizados para utilizar ClienteCadastroOutputDTO.

A representação JSON do objeto retornado pelo controller
passou a ser verificada com Jackson, garantindo que
o campo senha não esteja presente na resposta testada.

### 13.2 ClienteService

As operações de login e cadastro podem ser testadas
diretamente na camada de serviços, utilizando
Mockito para simular o repository.

Isso permite verificar o comportamento dessas operações
sem depender do controller ou de uma instância
real do PostgreSQL.

A utilização de DTOs específicos também permite
validar os dados retornados pelo serviço sem expor
diretamente a entidade de persistência.

### 13.3 ResumoChatGenerator

A extração da geração de resumos criou um componente
que recebe os dados necessários por parâmetro e não
possui dependências injetadas.

Essa característica permite testar a lógica de geração
de resumos isoladamente, sem simular repositories.

Durante as refatorações, o comportamento da geração
de resumos permaneceu protegido pelos testes de
ServicoServiceTest.

### 13.4 Mappers

A centralização das conversões permite verificar
os dados retornados pelos DTOs em testes específicos
dos mappers.

Dessa forma, as regras de conversão podem ser validadas
sem depender dos controllers ou do banco de dados.

Os testes do ClienteMapper foram adaptados para
considerar as conversões relacionadas ao novo DTO
de saída do cadastro.

### 13.5 Indicadores de cobertura

| Pacote | Cobertura de instruções após as refatorações |
|---|---:|
| Services | 99% |
| Mappers | 100% |

Os resultados demonstram que as camadas diretamente
envolvidas nas principais alterações estruturais
foram amplamente exercitadas pelos testes.

Os valores correspondem às medições realizadas
após as cinco refatorações estruturais, antes dos
ajustes complementares e da validação final.

Os detalhes das medições estão disponíveis em
[Cobertura de Testes](02-cobertura-de-testes.md).

## 14. Organização das dependências externas

As dependências externas do backend são gerenciadas
por meio do Maven, enquanto as ferramentas relacionadas
aos hooks e à validação de commits são gerenciadas
pelo npm.

| Dependência ou grupo | Gerenciador | Finalidade | Ambiente |
|---|---|---|---|
| Spring Web | Maven | Disponibilização da API REST. | Aplicação |
| Spring Data JPA | Maven | Persistência de dados. | Aplicação |
| Spring Security | Maven | Recursos de segurança. | Aplicação |
| PostgreSQL Driver | Maven | Comunicação com o PostgreSQL. | Aplicação |
| Jackson | Maven, gerenciamento do Spring Boot | Serialização e desserialização de dados JSON. | Aplicação e testes |
| H2 | Maven | Banco de dados em memória. | Testes |
| Spring Boot Starter Test | Maven | Testes com JUnit, Mockito e AssertJ. | Testes |
| JaCoCo | Maven Plugin | Medição de cobertura. | Qualidade |
| Checkstyle | Maven Plugin | Verificação de padrões de código. | Qualidade |
| OWASP Dependency Check | Maven Plugin | Análise de vulnerabilidades em dependências. | Qualidade |
| Husky | npm | Gerenciamento dos hooks do Git. | Desenvolvimento |
| Commitlint | npm | Validação das mensagens de commit. | Desenvolvimento e CI |

Arquivos de gerenciamento:

- [pom.xml](../pom.xml)
- [package.json](../package.json)
- [package-lock.json](../package-lock.json)

As dependências relacionadas aos testes possuem
configuração específica para esse ambiente.

A inclusão do H2 não substituiu o PostgreSQL na
execução normal da aplicação.

### 14.1 Consulta das dependências

A árvore de dependências do Maven pode ser consultada
por meio do comando:

```powershell
.\mvnw.cmd dependency:tree
```

Esse comando permite identificar as dependências
diretas e transitivas utilizadas no projeto.

### 14.2 Dependências no ambiente de integração contínua

O GitHub Actions foi integrado ao projeto por meio
do PR #15.

O workflow utiliza Java e Maven para executar
a compilação e os testes, além de Node.js e npm
para realizar a validação das mensagens de commit.

A utilização do Maven Wrapper e do package-lock.json
auxilia na reprodução das configurações utilizadas
durante as verificações.

O banco H2 permite executar os testes de contexto
sem disponibilizar uma instância externa do PostgreSQL.

A configuração do CI está disponível no arquivo:

[.github/workflows/ci.yml](../.github/workflows/ci.yml)

Os detalhes das ferramentas e do pipeline estão
disponíveis em [Ferramentas de Qualidade](03-ferramentas.md).

## 15. Resumo das alterações estruturais

| Alteração | Smell relacionado | Benefício |
|---|---|---|
| Remoção do acesso direto ao repository no ClienteController | Inappropriate Intimacy | Redução do acoplamento entre as camadas web e de persistência. |
| Centralização das conversões nos mappers | Shotgun Surgery e Duplicate Code | Redução da duplicação e dos pontos de alteração. |
| Centralização das operações de mensagens | Alternative Classes with Different Interfaces | Organização das responsabilidades relacionadas às mensagens. |
| Extração do ResumoChatGenerator | Large Class | Melhoria da coesão e separação de responsabilidades. |
| Criação de Conversa.pertenceAo | Message Chains | Encapsulamento dos relacionamentos entre entidades. |
| Criação do enum Role | Primitive Obsession | Representação explícita e restrita dos papéis dos clientes. |
| Remoção de métodos e dependências sem utilização | Dead Code | Redução de elementos desnecessários. |
| Remoção de comentários obsoletos | Comments | Melhoria da legibilidade. |
| Centralização das validações de propriedade | Duplicate Code | Reutilização da lógica de validação. |
| Separação dos DTOs de entrada e saída do cadastro | Complemento ao tratamento de Inappropriate Intimacy | Separação da representação dos dados e eliminação da exposição da senha na resposta. |

As refatorações mantiveram a arquitetura em camadas,
buscando melhorar a organização interna do backend
sem realizar uma reestruturação arquitetural completa.

## 16. Limitações e decisões arquiteturais

As alterações foram direcionadas aos problemas
identificados durante o diagnóstico inicial.

Não foi realizada uma migração para outro padrão
arquitetural, nem uma substituição dos frameworks
e tecnologias utilizados pelo projeto.

Algumas características foram mantidas para preservar
o escopo, a compatibilidade e os contratos existentes.

| Característica | Decisão |
|---|---|
| Arquitetura em camadas | Mantida e reorganizada nos pontos identificados. |
| Banco PostgreSQL | Mantido como banco de dados da aplicação. |
| H2 | Utilizado exclusivamente no ambiente de testes. |
| Quantidade de dependências do ServicoService | Mantida a injeção explícita das dependências necessárias, incluindo o novo componente de resumos. |
| Estrutura do ServicoDTO | Mantida para preservar a representação dos dados. |
| Nomenclatura da entidade Mensagem | Mantida para evitar alterações nos contratos existentes. |
| Métodos de consulta dos repositories | Mantidas as convenções de consultas derivadas do Spring Data JPA. |
| Autenticação e autorização | Reestruturação completa fora do escopo. |
| Resposta do cadastro | Alterada intencionalmente para remover a exposição da senha. |

As características relacionadas às violações remanescentes
do Checkstyle foram encaminhadas para tratamento
por meio de supressões específicas e justificadas
no PR #16.

As supressões não representam alterações estruturais
na arquitetura, mas exceções justificadas às regras
de qualidade configuradas.

Os resultados finais dessa configuração deverão
ser confirmados na validação definitiva do projeto.

A existência de melhorias na arquitetura não significa
que todos os problemas funcionais, estruturais e
de segurança da aplicação tenham sido eliminados.

As limitações conhecidas estão registradas no
[Diagnóstico inicial](../DIAGNOSTICO.md) e no
[Changelog](../CHANGELOG.md).

## Evidências

### Código-fonte

- [Código original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Código refatorado](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Controllers](../src/main/java/com/example/backend_piscina/controllers/)
- [Services](../src/main/java/com/example/backend_piscina/services/)
- [Repositories](../src/main/java/com/example/backend_piscina/repositories/)
- [Mappers](../src/main/java/com/example/backend_piscina/mappers/)
- [Entities](../src/main/java/com/example/backend_piscina/entities/)
- [DTOs](../src/main/java/com/example/backend_piscina/dtos/)

### Componentes relacionados às refatorações

- [ClienteController](../src/main/java/com/example/backend_piscina/controllers/ClienteController.java)
- [ClienteService](../src/main/java/com/example/backend_piscina/services/ClienteService.java)
- [ClienteMapper](../src/main/java/com/example/backend_piscina/mappers/ClienteMapper.java)
- [ConversaService](../src/main/java/com/example/backend_piscina/services/ConversaService.java)
- [MensagemService](../src/main/java/com/example/backend_piscina/services/MensagemService.java)
- [ServicoService](../src/main/java/com/example/backend_piscina/services/ServicoService.java)
- [Conversa](../src/main/java/com/example/backend_piscina/entities/Conversa.java)
- [Role](../src/main/java/com/example/backend_piscina/entities/enums/Role.java)
- [MensagemInput](../src/main/java/com/example/backend_piscina/dtos/MensagemInput.java)
- [ClienteCadastroDTO](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroDTO.java)
- [ClienteCadastroOutputDTO](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroOutputDTO.java)
- [ClienteLoginRequestDTO](../src/main/java/com/example/backend_piscina/dtos/ClienteLoginRequestDTO.java)

### Branches e Pull Requests

| Refatoração | Branch | Pull Request |
|---|---|---|
| Remoção de código morto | [Branch 007](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/007-dead-code-comments) | [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| Centralização dos mappers | [Branch 008](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/008-centraliza-mappers) | [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) |
| Unificação dos serviços de mensagens | [Branch 009](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/009-unifica-mensagens) | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| Reorganização das responsabilidades | [Branch 010](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/010-servico-responsabilidades) | [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) |
| Desacoplamento do controller | [Branch 011](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/011-desacopla-controller) | [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |

[Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

### Testes automatizados

- [ClienteControllerTest](../src/test/java/com/example/backend_piscina/controllers/ClienteControllerTest.java)
- [ClienteServiceTest](../src/test/java/com/example/backend_piscina/services/ClienteServiceTest.java)
- [ServicoServiceTest](../src/test/java/com/example/backend_piscina/services/ServicoServiceTest.java)
- [ConversaServiceTest](../src/test/java/com/example/backend_piscina/services/ConversaServiceTest.java)
- [MensagemServiceTest](../src/test/java/com/example/backend_piscina/services/MensagemServiceTest.java)
- [Testes dos mappers](../src/test/java/com/example/backend_piscina/mappers/)

### Comandos de validação

Execução dos testes:

```powershell
.\mvnw.cmd clean test
```

Verificação do carregamento do contexto:

```powershell
.\mvnw.cmd test "-Dtest=BackendPiscinaApplicationTests"
```

Consulta das dependências Maven:

```powershell
.\mvnw.cmd dependency:tree
```

Validação completa:

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

Validação utilizada no CI:

```powershell
.\mvnw.cmd -B verify "-Ddependency-check.skip=true"
```

### Relatórios e documentação complementar

- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Análise de Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Organização do Repositório](05-repositorio.md)
- [Changelog](../CHANGELOG.md)
- [Evidências das refatorações](evidencias/)
- [Workflow de integração contínua](../.github/workflows/ci.yml)

## Roteiro de 1 minuto

O backend do Pisciclean já possuía uma arquitetura
organizada em camadas, porém algumas responsabilidades
estavam distribuídas de maneira inadequada.

Durante as refatorações, centralizamos as conversões
nos mappers, unificamos as operações de mensagens
e extraímos a geração de resumos para um componente
específico.

Também removemos o acesso direto do ClienteController
ao repository, fazendo com que as operações de cadastro
e autenticação fossem delegadas ao ClienteService.

Com isso, reduzimos de duas para uma as dependências
injetadas no controller e facilitamos o isolamento
das classes durante os testes.

Além disso, separamos os DTOs de entrada e saída
do cadastro, corrigindo a exposição da senha na
resposta da API.

Durante a apresentação, serão demonstrados os diagramas
da arquitetura antes e depois, destacando a separação
das responsabilidades, a direção das dependências
e o impacto das alterações na testabilidade.