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
- Criação de DTOs para as operações de cadastro e login.
- Criação do enum Role.
- Remoção de dependências sem utilização.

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

    CLI --> ROLE

    CR --> DB
    COR --> DB
    MR --> DB
    SR --> DB

    style RG fill:#e8f5e9,stroke:#2e7d32,color:#222
    style ROLE fill:#e8f5e9,stroke:#2e7d32,color:#222
    style MI fill:#e8f5e9,stroke:#2e7d32,color:#222
    style CAD fill:#e8f5e9,stroke:#2e7d32,color:#222
    style LOG fill:#e8f5e9,stroke:#2e7d32,color:#222
    style CM fill:#e8f5e9,stroke:#2e7d32,color:#222
```

Os elementos destacados representam componentes criados
ou diretamente relacionados à reorganização das
responsabilidades.

A arquitetura refatorada mantém a divisão original em
camadas, mas melhora a distribuição das operações e
a direção das dependências nos pontos analisados.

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
```

O método responsável pela conversão é:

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

Essa reorganização reduz a quantidade de pontos
que precisam ser modificados quando ocorre uma
alteração nos dados expostos pelo DTO.

**Smells relacionados:**

- CS-04 — Shotgun Surgery.
- CS-05 — Duplicate Code.

**Técnicas aplicadas:**

- Move Method.
- Reutilização de métodos existentes.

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

As diferenças de comportamento entre os endpoints
existentes foram preservadas, incluindo o tratamento
de imagens e as validações de propriedade das conversas.

**Smell relacionado:** CS-03 — Alternative Classes with
Different Interfaces.

**Técnicas aplicadas:**

- Move Method.
- Rename Method.
- Introduce Parameter Object.
- Extract Method.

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

**Smell relacionado:** CS-01 — Large Class.

**Técnicas aplicadas:**

- Extract Class.
- Move Method.
- Extract Method.
- Replace Magic Number with Symbolic Constant.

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

### Benefícios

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

A quantidade de dependências injetadas no
ClienteController foi reduzida em 50%.

Além disso, foi eliminada a dependência direta entre
o ClienteController e a camada de persistência.

### 12.3 Limitações da medição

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

### 13.2 ClienteService

As operações de login e cadastro podem ser testadas
diretamente na camada de serviços, utilizando
Mockito para simular o repository.

Isso permite verificar o comportamento dessas operações
sem depender do controller ou de uma instância
real do PostgreSQL.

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

### 13.5 Indicadores de cobertura

| Pacote | Cobertura de instruções após as refatorações |
|---|---:|
| Services | 99% |
| Mappers | 100% |

Os resultados demonstram que as camadas diretamente
envolvidas nas principais alterações estruturais
foram amplamente exercitadas pelos testes.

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
| H2 | Maven | Banco de dados em memória. | Testes |
| Spring Boot Starter Test | Maven | Testes com JUnit, Mockito e AssertJ. | Testes |
| JaCoCo | Maven Plugin | Medição de cobertura. | Qualidade |
| Checkstyle | Maven Plugin | Verificação de padrões de código. | Qualidade |
| Husky | npm | Gerenciamento dos hooks do Git. | Desenvolvimento |
| Commitlint | npm | Validação das mensagens de commit. | Desenvolvimento |

Arquivos de gerenciamento:

- [pom.xml](../pom.xml)
- [package.json](../package.json)
- [package-lock.json](../package-lock.json)

As dependências relacionadas aos testes possuem
configuração específica para esse ambiente.

A inclusão do H2 não substituiu o PostgreSQL na
execução normal da aplicação.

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

As refatorações mantiveram a arquitetura em camadas,
buscando melhorar a organização interna do backend
sem realizar uma reestruturação arquitetural completa.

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

### Branches e Pull Requests

| Refatoração | Evidência |
|---|---|
| Remoção de código morto | [Branch 007](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/007-dead-code-comments) |
| Centralização dos mappers | [Branch 008](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/008-centraliza-mappers) |
| Unificação dos serviços de mensagens | [Branch 009](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/009-unifica-mensagens) |
| Reorganização das responsabilidades | [Branch 010](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/010-servico-responsabilidades) |
| Desacoplamento do controller | [Branch 011](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/011-desacopla-controller) |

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

### Relatórios e documentação complementar

- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Análise de Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Evidências das refatorações](evidencias/)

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

Durante a apresentação, serão demonstrados os diagramas
da arquitetura antes e depois, destacando a separação
das responsabilidades, a direção das dependências
e o impacto das alterações na testabilidade.