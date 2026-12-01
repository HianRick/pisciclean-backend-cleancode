# 04 — Arquitetura e Dependências

## 1. Organização arquitetural

O backend do Pisciclean foi desenvolvido utilizando Spring Boot, com uma arquitetura organizada em camadas.

Na versão original, algumas responsabilidades estavam distribuídas de maneira inadequada entre as classes, ocasionando duplicação de código, acoplamento excessivo e dificuldades de manutenção.

As refatorações buscaram melhorar a organização interna do sistema, preservando sua arquitetura original.

### Responsabilidades das camadas

| Camada | Responsabilidade |
|---|---|
| Controllers | Receber requisições HTTP, delegar operações e retornar respostas. |
| Services | Processar regras de negócio e coordenar as operações da aplicação. |
| Repositories | Realizar operações de persistência e consulta ao banco de dados. |
| Entities | Representar as entidades do domínio e seus relacionamentos. |
| DTOs | Representar os dados transferidos entre as camadas e as entradas e saídas da API. |
| Mappers | Realizar conversões entre entidades e DTOs. |
| Componentes auxiliares | Executar responsabilidades específicas extraídas dos serviços. |

## 2. Arquitetura antes das refatorações

Os principais problemas arquiteturais identificados foram:

- Acesso direto do ClienteController ao ClienteRepository.
- Operações de mensagens distribuídas entre dois serviços.
- Conversões de entidades para DTOs duplicadas.
- Concentração da geração de resumos no ServicoService.
- Navegação direta pelos relacionamentos das entidades.
- Dependências sem utilização.
- Utilização direta da entidade Cliente nas entradas e respostas do cadastro.

### 2.1 Diagrama da arquitetura original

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

Os elementos destacados representam os principais pontos de acoplamento e concentração de responsabilidades identificados no diagnóstico.

O diagrama apresenta um recorte das dependências relevantes às refatorações, não incluindo todos os relacionamentos existentes no projeto.

## 3. Arquitetura após as refatorações

As responsabilidades foram reorganizadas entre os componentes existentes, com a introdução de novos DTOs, do enum Role e do componente ResumoChatGenerator.

A arquitetura em camadas foi preservada.

### 3.1 Diagrama da arquitetura refatorada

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

Os elementos destacados representam componentes criados ou diretamente relacionados à reorganização das responsabilidades.

As setas indicam relações de dependência ou utilização entre os componentes. Os diagramas não representam exclusivamente dependências injetadas por construtor.

## 4. Principais alterações arquiteturais

### 4.1 Direção das dependências — ClienteController

Na versão original, o ClienteController dependia diretamente do ClienteService e do ClienteRepository, realizando operações de persistência e autenticação.

Após a refatoração, essas operações passaram a ser delegadas ao ClienteService.

```mermaid
flowchart LR
    subgraph Antes
        A[ClienteController] --> B[ClienteService]
        A --> C[ClienteRepository]
        B --> C
    end

    subgraph Depois
        D[ClienteController] --> E[ClienteService]
        E --> F[ClienteRepository]
        E --> G[ClienteMapper]
    end

    linkStyle 1 stroke:#c62828,stroke-width:3px
```

Antes:

```java
private final ClienteService clienteService;
private final ClienteRepository clienteRepository;
```

Depois:

```java
private final ClienteService clienteService;

public ClienteController(ClienteService clienteService) {
    this.clienteService = clienteService;
}
```

A alteração reduziu de duas para uma as dependências injetadas no controller, eliminando seu acesso direto à camada de persistência.

**Smell relacionado:** CS-08 — Inappropriate Intimacy.

**Evidência:** [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11).

### 4.2 Separação dos DTOs de entrada e saída

A entidade Cliente era utilizada diretamente como entrada e resposta da operação de cadastro.

Após as refatorações, foram introduzidos DTOs específicos para representar os dados de cada operação.

| Componente | Responsabilidade |
|---|---|
| `ClienteCadastroDTO` | Representar os dados recebidos no cadastro. |
| `ClienteCadastroOutputDTO` | Representar os dados retornados após o cadastro, sem incluir a senha. |
| `ClienteLoginRequestDTO` | Representar os dados recebidos na autenticação. |
| `ClienteLoginDTO` | Representar os dados retornados pela autenticação. |
| `ClienteMapper` | Realizar as conversões entre entidades e DTOs. |

Durante o code review do PR #11, a exposição da senha na resposta do cadastro foi identificada como um problema bloqueante.

A criação do ClienteCadastroOutputDTO permitiu separar os dados recebidos daqueles disponibilizados na resposta da API.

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

#### Fluxo do cadastro após a refatoração

```mermaid
flowchart TD
    A[Requisicao POST /cliente]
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

    A --> B --> C --> D --> E --> F --> G
    G --> H
    G --> I --> J --> K
```

Essa organização separa as responsabilidades de comunicação HTTP, validação, conversão e persistência.

A remoção da senha da resposta representa uma alteração intencional no contrato original da API. Os demais problemas relacionados ao armazenamento de senhas e à autenticação permaneceram fora do escopo.

**Evidências:**

- [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)
- [Comentário bloqueante do code review](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4)

### 4.3 Centralização das conversões nos mappers

A construção de ClienteOutputDTO era realizada manualmente em diferentes classes.

Após a refatoração, as conversões foram centralizadas no ClienteMapper.

```mermaid
flowchart TD
    subgraph Antes
        A[ConversaService] --> D[Conversao manual]
        B[ConversaMapper] --> E[Conversao manual]
        C[ServicoMapper] --> F[Conversao manual]

        D --> G[ClienteOutputDTO]
        E --> G
        F --> G
    end

    subgraph Depois
        H[ConversaService] --> K[ClienteMapper]
        I[ConversaMapper] --> K
        J[ServicoMapper] --> K
        L[ClienteService] --> K

        K --> M[ClienteOutputDTO]
        K --> N[ClienteCadastroOutputDTO]
    end
```

As classes passaram a reutilizar o componente responsável pelas conversões.

```java
private final ClienteMapper clienteMapper;
```

Essa alteração reduz a quantidade de pontos que precisam ser modificados quando a representação dos dados do cliente é alterada.

**Smells relacionados:** CS-04 — Shotgun Surgery e CS-05 — Duplicate Code.

**Evidências:**

- [PR #8 — Centralização dos mappers](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8)
- [PR #11 — Separação dos DTOs](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

### 4.4 Centralização das operações de mensagens

As operações relacionadas à criação e listagem de mensagens estavam distribuídas entre ConversaService e MensagemService.

Após a refatoração, o MensagemService passou a concentrar as operações de mensagens, enquanto o ConversaService passou a concentrar as operações de conversas.

```mermaid
flowchart TD
    subgraph Antes
        A[ConversaController] --> B[ConversaService]
        C[MensagemController] --> D[MensagemService]

        B --> E[Criar e listar mensagens]
        D --> F[Criar e listar mensagens]
    end

    subgraph Depois
        G[ConversaController] --> H[ConversaService]
        G --> I[MensagemService]
        J[MensagemController] --> I

        H --> K[Operacoes de conversas]
        I --> L[Operacoes de mensagens]
    end
```

Também foi criado o record MensagemInput para agrupar os parâmetros necessários à criação de mensagens.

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

Os métodos auxiliares foram implementados considerando os apontamentos do SonarQube relacionados ao atributo `byte[]`.

A busca e a validação da propriedade das conversas também foram centralizadas no método `buscarConversaDoCliente`.

As diferenças de comportamento entre os endpoints foram preservadas para evitar alterações funcionais fora do escopo.

**Smells relacionados:** CS-03 — Alternative Classes with Different Interfaces e CS-05 — Duplicate Code.

**Evidência:** [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9).

### 4.5 Extração de responsabilidades do ServicoService

O ServicoService concentrava operações de criação, consulta e atualização de solicitações, além da validação de conversas e geração de resumos.

A geração dos resumos foi transferida para o componente ResumoChatGenerator.

```mermaid
flowchart TD
    subgraph Antes
        A[ServicoService]
        A --> B[Operacoes de solicitacoes]
        A --> C[Validacao de conversas]
        A --> D[Geracao de resumo]
    end

    subgraph Depois
        E[ServicoService]
        E --> F[Operacoes de solicitacoes]
        E --> G[Conversa.pertenceAo]
        E --> H[ResumoChatGenerator]
        H --> I[Geracao de resumo]
    end
```

O novo componente não possui dependências injetadas e recebe os dados necessários por parâmetro.

O ServicoService passou a utilizar o componente por injeção de dependência.

```java
private final ResumoChatGenerator resumoChatGenerator;
```

Também foram extraídos métodos auxiliares e utilizadas constantes simbólicas para representar os limites e textos empregados na geração dos resumos.

A quantidade de dependências injetadas no ServicoService aumentou de cinco para seis. Entretanto, a alteração melhorou a coesão e a separação de responsabilidades.

Portanto, essa refatoração não representa uma redução numérica do acoplamento do serviço.

**Smell relacionado:** CS-01 — Large Class.

**Evidência:** [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10).

### 4.6 Encapsulamento dos relacionamentos

Antes das refatorações, os serviços navegavam pela estrutura interna da entidade Conversa para validar sua propriedade.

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

A alteração encapsula a navegação entre os objetos, reduzindo o conhecimento que os serviços precisam ter sobre a estrutura interna das entidades.

**Smell relacionado:** CS-09 — Message Chains.

**Evidência:** [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10).

### 4.7 Demais alterações estruturais

| Alteração | Smell relacionado | Benefício | PR |
|---|---|---|---|
| Remoção de métodos e dependências sem utilização | Dead Code | Redução de elementos desnecessários. | [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| Remoção de comentários obsoletos | Comments | Melhoria da legibilidade. | [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| Criação do enum Role | Primitive Obsession | Representação explícita e restrita dos papéis dos clientes. | [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |

Os detalhes das técnicas utilizadas e dos trechos antes e depois estão disponíveis em [Análise de Code Smells](01-analise-de-smells.md).

## 5. Injeção de dependências

O projeto utiliza injeção de dependências por construtor, permitindo que o Spring gerencie a criação e disponibilização dos componentes.

Essa prática já estava presente na versão original e foi preservada durante as refatorações.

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

| Benefício | Impacto |
|---|---|
| Dependências explícitas | Facilita a identificação dos componentes utilizados por cada classe. |
| Testabilidade | Permite substituir dependências por mocks. |
| Organização | Evita a instanciação direta de componentes nos serviços. |
| Manutenção | Facilita alterações nas implementações. |
| Referências finais | Impede a substituição das referências após a construção do objeto. |

### 5.1 Injeção e inversão de dependências

A injeção de dependências é o mecanismo utilizado para disponibilizar os componentes necessários ao funcionamento de uma classe.

O princípio da inversão de dependências estabelece que módulos de alto nível devem depender de abstrações, evitando dependência direta de detalhes de implementação.

No projeto, os serviços utilizam as interfaces dos repositories disponibilizadas pelo Spring Data JPA.

Entretanto, a utilização de injeção por construtor não significa, isoladamente, que todos os componentes atendam integralmente ao princípio da inversão de dependências.

As refatorações buscaram melhorar os relacionamentos existentes sem introduzir abstrações desnecessárias.

## 6. Dependências circulares

Dependências circulares ocorrem quando dois ou mais componentes dependem uns dos outros, direta ou indiretamente, formando um ciclo.

Nos principais relacionamentos analisados durante as refatorações, não foram identificados ciclos entre os componentes injetados.

Por exemplo, ServicoMapper e ConversaMapper passaram a depender de ClienteMapper, sem estabelecer dependências inversas.

```mermaid
flowchart TD
    A[ServicoMapper] --> C[ClienteMapper]
    B[ConversaMapper] --> C
```

A centralização das operações de mensagens também não introduziu uma dependência mútua entre ConversaService e MensagemService.

O carregamento do contexto do Spring Boot foi validado pelo teste:

```java
@SpringBootTest
@ActiveProfiles("test")
class BackendPiscinaApplicationTests {

    @Test
    void contextLoads() {
    }
}
```

Na validação final, esse teste foi executado com sucesso utilizando o banco H2.

Entretanto, o carregamento do contexto não substitui uma análise automatizada completa das dependências entre todas as classes e pacotes.

**Situação:** nenhum ciclo identificado nos relacionamentos analisados, sem comprovação automatizada da ausência global de ciclos.

## 7. Métricas de acoplamento

Foram consideradas as seguintes métricas para a avaliação das alterações estruturais:

| Métrica | Descrição |
|---|---|
| Fan-in | Quantidade de componentes que dependem de determinado componente. |
| Fan-out | Quantidade de componentes dos quais determinado componente depende. |
| Instabilidade | Relação entre as dependências de saída e o total de dependências de entrada e saída. |

A instabilidade pode ser calculada pela fórmula:

```text
I = Fan-out / (Fan-in + Fan-out)
```

Valores próximos de zero indicam maior estabilidade estrutural, enquanto valores próximos de um indicam maior dependência de outros componentes, considerando o recorte analisado.

### 7.1 Comparação das dependências injetadas

Foi realizada uma comparação manual das dependências injetadas por construtor nos componentes selecionados.

| Componente | Antes | Depois | Observação |
|---|---:|---:|---|
| ClienteController | 2 | 1 | Remoção da dependência direta do ClienteRepository. |
| ClienteService | 3 | 3 | Manutenção das dependências necessárias. |
| ServicoService | 5 | 6 | Inclusão do ResumoChatGenerator. |
| ClienteMapper | 0 | 0 | Componente responsável pelas conversões. |
| ResumoChatGenerator | Não existia | 0 | Componente criado sem dependências injetadas. |

Essa comparação representa uma medida parcial de fan-out, considerando somente as dependências injetadas, sem contabilizar todos os tipos referenciados pelas classes.

### 7.2 Indicadores estruturais

| Indicador | Antes | Depois |
|---|---:|---:|
| Dependências injetadas no ClienteController | 2 | 1 |
| Dependências diretas do ClienteController com repositories | 1 | 0 |
| Serviços responsáveis pelas operações de mensagens | 2 | 1 |
| Componentes específicos para geração de resumos | 0 | 1 |
| Representação dos papéis por enum | Não | Sim |
| DTOs específicos de entrada e saída do cadastro | Não | Sim |
| Retorno direto da entidade no cadastro | Sim | Não |

A quantidade de dependências injetadas no ClienteController foi reduzida em 50%, eliminando seu acesso direto à persistência.

No ServicoService, o aumento de dependências foi acompanhado pela extração de uma responsabilidade, proporcionando maior coesão.

### 7.3 Limitações da medição

Não foi utilizada uma ferramenta específica para calcular automaticamente fan-in, fan-out e instabilidade de todas as classes.

Por esse motivo, não foram atribuídos valores globais de instabilidade à arquitetura.

A análise considera os relacionamentos diretamente envolvidos nas refatorações e seus impactos na coesão, no acoplamento e na separação de responsabilidades.

## 8. Impacto na testabilidade

A reorganização das responsabilidades facilitou o isolamento dos componentes durante os testes automatizados.

### 8.1 ClienteController

Antes da refatoração, os testes precisavam simular o ClienteService e o ClienteRepository.

```java
@Mock
private ClienteService clienteService;

@Mock
private ClienteRepository clienteRepository;
```

Após a refatoração, somente o ClienteService precisa ser simulado.

```java
@Mock
private ClienteService clienteService;
```

```java
controller = new ClienteController(clienteService);
```

O ClienteControllerTest passou a concentrar a verificação dos retornos HTTP e da delegação das operações.

As regras de cadastro e autenticação passaram a ser testadas no ClienteServiceTest.

### 8.2 Demais componentes

| Componente | Impacto na testabilidade | Testes relacionados |
|---|---|---|
| ClienteService | Permite testar cadastro e autenticação sem depender do controller ou do PostgreSQL. | `ClienteServiceTest` |
| ClienteMapper | Permite validar as conversões de forma isolada. | `ClienteMapperTest` |
| MensagemService | Centraliza os testes das operações de mensagens. | `MensagemServiceTest` |
| MensagemInput | Permite testar a representação e comparação dos dados de entrada. | `MensagemInputTest` |
| ResumoChatGenerator | Permite exercitar a geração de resumos sem acesso direto aos repositories. | `ServicoServiceTest` |
| Mappers | Permite validar as conversões sem depender da camada web ou da persistência. | Testes dos mappers |

Durante o code review do PR #11, os testes também foram adaptados para verificar a ausência da senha na representação JSON retornada pelo cadastro.

### 8.3 Indicadores finais de cobertura

| Pacote | Instruções | Linhas | Branches |
|---|---:|---:|---:|
| Controllers | 45% | 59,2% | 0% |
| Services | 99% | 99,3% | 94% |
| Mappers | 100% | 100% | 100% |
| **Cobertura geral** | **91%** | **90,9%** | **86%** |

Na validação final, foram executados 80 testes, sem falhas, erros ou testes ignorados.

Os resultados demonstram que as camadas de serviços e mappers, diretamente envolvidas nas principais refatorações, foram amplamente exercitadas pelos testes.

A cobertura não comprova, isoladamente, a ausência de defeitos ou problemas arquiteturais.

**Evidências:**

- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Resultado final dos testes](evidencias/07-validacao-final/checkstyle-terminal2.png)
- [Cobertura de Testes](02-cobertura-de-testes.md)

## 9. Organização das dependências externas

As dependências do backend são gerenciadas pelo Maven. As ferramentas de desenvolvimento relacionadas aos hooks e à validação de commits são gerenciadas pelo npm.

| Dependência ou ferramenta | Gerenciador | Finalidade | Ambiente |
|---|---|---|---|
| Spring Web | Maven | Disponibilização da API REST. | Aplicação |
| Spring Data JPA | Maven | Persistência de dados. | Aplicação |
| Spring Security | Maven | Recursos de segurança. | Aplicação |
| PostgreSQL Driver | Maven | Comunicação com o PostgreSQL. | Aplicação |
| Jackson | Maven | Serialização e desserialização JSON. | Aplicação e testes |
| H2 | Maven | Banco de dados em memória. | Testes |
| Spring Boot Starter Test | Maven | Testes com JUnit, Mockito e AssertJ. | Testes |
| JaCoCo | Maven Plugin | Medição da cobertura. | Qualidade |
| Checkstyle | Maven Plugin | Verificação dos padrões de código. | Qualidade |
| OWASP Dependency Check | Maven Plugin | Análise de vulnerabilidades em dependências. | Qualidade |
| Husky | npm | Gerenciamento dos hooks do Git. | Desenvolvimento |
| Commitlint | npm | Validação das mensagens de commit. | Desenvolvimento e CI |

Arquivos de gerenciamento:

- [pom.xml](../pom.xml)
- [package.json](../package.json)
- [package-lock.json](../package-lock.json)

A inclusão do H2 não substituiu o PostgreSQL na execução normal da aplicação.

### 9.1 Consulta das dependências

A árvore de dependências diretas e transitivas do Maven pode ser consultada com:

```powershell
.\mvnw.cmd dependency:tree
```

As dependências npm instaladas podem ser consultadas com:

```powershell
npm ls --depth=0
```

### 9.2 Dependências na integração contínua

O GitHub Actions utiliza Java 17 e Maven para compilação e testes, além de Node.js 20 e npm para validar as mensagens de commit.

O Maven Wrapper e o package-lock.json auxiliam na reprodução do ambiente.

O H2 permite executar os testes de contexto sem disponibilizar uma instância externa do PostgreSQL.

O OWASP Dependency Check permanece configurado, mas sua execução é ignorada no CI.

**Evidências:**

- [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Ferramentas de Qualidade](03-ferramentas.md)

## 10. Limitações e decisões arquiteturais

As alterações foram direcionadas aos problemas identificados no diagnóstico, sem realizar uma substituição completa da arquitetura ou das tecnologias existentes.

| Característica | Decisão |
|---|---|
| Arquitetura em camadas | Mantida e reorganizada nos pontos identificados. |
| PostgreSQL | Mantido como banco de dados da aplicação. |
| H2 | Utilizado exclusivamente no ambiente de testes. |
| Dependências do ServicoService | Mantida a injeção explícita das dependências necessárias. |
| Estrutura do ServicoDTO | Preservada para manter a representação dos dados. |
| Nomenclatura da entidade Mensagem | Mantida para preservar os contratos existentes. |
| Métodos de consulta dos repositories | Mantidas as convenções do Spring Data JPA. |
| Autenticação e autorização | Reestruturação completa fora do escopo. |
| Resposta do cadastro | Alterada intencionalmente para remover a senha. |

As características relacionadas às 13 violações remanescentes do Checkstyle receberam supressões justificadas no PR #16.

Na validação final, foram registradas zero violações não suprimidas, com o Checkstyle configurado em modo bloqueante.

As supressões não representam alterações estruturais na arquitetura nem a eliminação dos respectivos problemas.

As limitações funcionais e de segurança permanecem registradas no [Diagnóstico](../DIAGNOSTICO.md) e no [Changelog](../CHANGELOG.md).

## Evidências

### Código-fonte

- [Versão original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Versão refatorada](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)
- [Controllers](../src/main/java/com/example/backend_piscina/controllers/)
- [Services](../src/main/java/com/example/backend_piscina/services/)
- [Repositories](../src/main/java/com/example/backend_piscina/repositories/)
- [Mappers](../src/main/java/com/example/backend_piscina/mappers/)
- [Entities](../src/main/java/com/example/backend_piscina/entities/)
- [DTOs](../src/main/java/com/example/backend_piscina/dtos/)

### Componentes relacionados às refatorações

| Componente | Código-fonte |
|---|---|
| ClienteController | [ClienteController.java](../src/main/java/com/example/backend_piscina/controllers/ClienteController.java) |
| ClienteService | [ClienteService.java](../src/main/java/com/example/backend_piscina/services/ClienteService.java) |
| ClienteMapper | [ClienteMapper.java](../src/main/java/com/example/backend_piscina/mappers/ClienteMapper.java) |
| ConversaService | [ConversaService.java](../src/main/java/com/example/backend_piscina/services/ConversaService.java) |
| MensagemService | [MensagemService.java](../src/main/java/com/example/backend_piscina/services/MensagemService.java) |
| ServicoService | [ServicoService.java](../src/main/java/com/example/backend_piscina/services/ServicoService.java) |
| Conversa | [Conversa.java](../src/main/java/com/example/backend_piscina/entities/Conversa.java) |
| Role | [Role.java](../src/main/java/com/example/backend_piscina/entities/enums/Role.java) |
| MensagemInput | [MensagemInput.java](../src/main/java/com/example/backend_piscina/dtos/MensagemInput.java) |
| ClienteCadastroDTO | [ClienteCadastroDTO.java](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroDTO.java) |
| ClienteCadastroOutputDTO | [ClienteCadastroOutputDTO.java](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroOutputDTO.java) |
| ClienteLoginRequestDTO | [ClienteLoginRequestDTO.java](../src/main/java/com/example/backend_piscina/dtos/ClienteLoginRequestDTO.java) |

### Pull Requests

| PR | Alteração |
|---|---|
| [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Remoção de código morto e dependências sem utilização. |
| [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Centralização das conversões nos mappers. |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação dos serviços de mensagens. |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Extração de responsabilidades e encapsulamento. |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Desacoplamento do controller, enum Role e separação dos DTOs. |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Configuração da integração contínua. |
| [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Supressões justificadas do Checkstyle. |

### Testes automatizados

- [ClienteControllerTest](../src/test/java/com/example/backend_piscina/controllers/ClienteControllerTest.java)
- [ClienteServiceTest](../src/test/java/com/example/backend_piscina/services/ClienteServiceTest.java)
- [ServicoServiceTest](../src/test/java/com/example/backend_piscina/services/ServicoServiceTest.java)
- [ConversaServiceTest](../src/test/java/com/example/backend_piscina/services/ConversaServiceTest.java)
- [MensagemServiceTest](../src/test/java/com/example/backend_piscina/services/MensagemServiceTest.java)
- [Testes dos mappers](../src/test/java/com/example/backend_piscina/mappers/)
- [Teste de contexto](../src/test/java/com/example/backend_piscina/BackendPiscinaApplicationTests.java)

### Relatórios finais

- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do build e dos testes](evidencias/07-validacao-final/checkstyle-terminal2.png)
- [Evidências das refatorações](evidencias/)

### Comandos de validação

Executar os testes:

```powershell
.\mvnw.cmd clean test
```

Verificar o carregamento do contexto:

```powershell
.\mvnw.cmd test "-Dtest=BackendPiscinaApplicationTests"
```

Consultar as dependências Maven:

```powershell
.\mvnw.cmd dependency:tree
```

Executar a validação completa:

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

### Documentação complementar

- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Organização do Repositório](05-repositorio.md)
- [Changelog](../CHANGELOG.md)

## Roteiro de 1 minuto

O backend do Pisciclean já possuía uma arquitetura em camadas, porém algumas responsabilidades estavam distribuídas de maneira inadequada.

Durante as refatorações, centralizamos as conversões nos mappers, unificamos as operações de mensagens e extraímos a geração de resumos para um componente específico.

Também eliminamos o acesso direto do ClienteController ao repository, reduzindo suas dependências injetadas de duas para uma.

Além disso, separamos os DTOs de entrada e saída do cadastro, corrigindo a exposição da senha na resposta da API.

Essas alterações melhoraram a separação de responsabilidades e facilitaram o isolamento dos componentes durante os testes.

Na validação final, a camada de serviços atingiu 99,3% de cobertura de linhas, enquanto os mappers atingiram 100%.

As refatorações preservaram a arquitetura original, buscando melhorar sua organização, coesão e manutenibilidade.