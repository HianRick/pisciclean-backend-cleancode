# 02 — Cobertura de Testes

## 1. Estratégia de testes

Antes da realização das refatorações estruturais, foram
implementados testes de caracterização com o objetivo de
registrar o comportamento existente do backend do Pisciclean.

Esses testes foram utilizados como uma rede de segurança
durante as alterações, permitindo verificar se as
funcionalidades existentes continuavam apresentando
o comportamento esperado.

Durante as refatorações, os testes foram adaptados de acordo
com as mudanças estruturais e novos cenários foram adicionados
para validar os componentes criados.

A meta inicial estabelecida foi atingir aproximadamente 50%
de cobertura, priorizando as classes da camada de serviços,
responsáveis pelas regras de negócio da aplicação.

## 2. Frameworks e ferramentas

| Ferramenta | Finalidade |
|---|---|
| JUnit 5 | Criação e execução dos testes automatizados. |
| Mockito | Simulação das dependências das classes testadas, como os repositories. |
| AssertJ | Verificação dos resultados por meio de assertions. |
| JaCoCo | Medição da cobertura de instruções, linhas e branches. |
| H2 | Banco de dados em memória utilizado durante os testes de contexto. |
| Maven | Gerenciamento das dependências e execução dos testes. |

As dependências e os plugins utilizados estão configurados
no arquivo [pom.xml](../pom.xml).

## 3. Organização dos testes

Os testes estão localizados no diretório:

`src/test/java/com/example/backend_piscina/`

A suíte foi organizada de acordo com os pacotes e as
responsabilidades das classes testadas.

| Pacote | Classes de teste | Finalidade |
|---|---|---|
| `services` | `ClienteServiceTest` | Validar as operações relacionadas aos clientes. |
| `services` | `ServicoServiceTest` | Validar a criação, consulta e atualização das solicitações de serviços. |
| `services` | `ConversaServiceTest` | Validar as operações relacionadas às conversas. |
| `services` | `MensagemServiceTest` | Validar o registro e a consulta de mensagens. |
| `mappers` | `ClienteMapperTest` | Validar as conversões entre entidades e DTOs de clientes. |
| `mappers` | `ServicoMapperTest` | Validar as conversões relacionadas aos serviços. |
| `mappers` | `ConversaMapperTest` | Validar as conversões relacionadas às conversas. |
| `mappers` | `MensagemMapperTest` | Validar as conversões de mensagens, incluindo imagens. |
| `controllers` | `ClienteControllerTest` | Validar os retornos HTTP e a delegação das operações ao serviço. |
| `dtos` | `MensagemInputTest` | Validar o comportamento do objeto utilizado na entrada de mensagens. |
| Pacote principal | `BackendPiscinaApplicationTests` | Verificar o carregamento do contexto do Spring Boot. |

[Código-fonte dos testes](../src/test/java/com/example/backend_piscina/)

## 4. Isolamento das dependências

### 4.1 Utilização do Mockito

Os testes unitários utilizam Mockito para simular as
dependências externas das classes testadas, principalmente
os repositories responsáveis pela comunicação com o banco
de dados.

Dessa forma, é possível testar as regras de negócio sem
depender de uma instância real do PostgreSQL.

Exemplo de configuração utilizada no `ClienteServiceTest`:

```java
@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private ClienteService service;

    @BeforeEach
    void setUp() {
        service = new ClienteService(
                new ClienteMapper(),
                clienteRepository,
                passwordEncoder);
    }
}
```

O repository e o PasswordEncoder são simulados, enquanto
o ClienteMapper é utilizado com sua implementação real.

Essa abordagem permite verificar o comportamento do serviço
e das conversões realizadas sem acessar o banco de dados.

### 4.2 Utilização do H2

Na versão original, o teste `contextLoads()` dependia da
configuração e da disponibilidade de uma instância
do PostgreSQL.

Essa dependência dificultava a execução da suíte em
ambientes nos quais o banco não estava configurado
ou em funcionamento.

Para solucionar esse problema, foi adicionada a dependência
H2 ao projeto e configurado um perfil específico de testes.

Arquivo de configuração:

[`application-test.properties`](../src/test/resources/application-test.properties)

O perfil é ativado por meio da anotação
`@ActiveProfiles("test")` na classe de teste do contexto
do Spring Boot.

```java
@SpringBootTest
@ActiveProfiles("test")
class BackendPiscinaApplicationTests {

    @Test
    void contextLoads() {
    }
}
```

Com essa configuração, o teste de carregamento do contexto
utiliza um banco de dados em memória.

O PostgreSQL permanece como banco de dados da aplicação,
sendo o H2 utilizado exclusivamente no ambiente de testes.

| Ambiente | Banco de dados | Configuração |
|---|---|---|
| Execução da aplicação | PostgreSQL | `application.properties` |
| Execução dos testes de contexto | H2 | `application-test.properties` |
| Testes unitários | Dependências simuladas com Mockito | Classes de teste |

## 5. Execução dos testes

### 5.1 Executar a suíte completa

No Windows:

```powershell
.\mvnw.cmd clean test
```

No Linux ou macOS:

```bash
./mvnw clean test
```

### 5.2 Executar uma classe de teste específica

```powershell
.\mvnw.cmd test "-Dtest=ClienteServiceTest"
```

### 5.3 Gerar relatório de cobertura

```powershell
.\mvnw.cmd clean test jacoco:report
```

O relatório HTML é gerado no seguinte diretório:

`target/site/jacoco/index.html`

No Windows, o relatório pode ser aberto com o comando:

```powershell
start target/site/jacoco/index.html
```

### 5.4 Executar a validação completa

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

Esse comando permite executar os testes, gerar o relatório
de cobertura e verificar os padrões de código definidos
pelo Checkstyle.

Os resultados individuais dos testes também são
disponibilizados no diretório:

`target/surefire-reports/`

## 6. Evolução da cobertura de testes

As medições iniciais foram realizadas após a implementação
dos testes de caracterização e antes das refatorações
estruturais.

A cada etapa, os testes foram executados novamente e os
relatórios do JaCoCo foram utilizados para acompanhar
a evolução da cobertura.

| Etapa | Quantidade de testes | Cobertura de instruções | Cobertura de branches |
|---|---:|---:|---:|
| Baseline anterior às refatorações | 63 | 89% | 80% |
| Dead Code e Comments | 59 | 90% | 82% |
| Centralização dos mappers | 59 | 89% | 83% |
| Unificação dos serviços | 70 | 90% | 86% |
| Large Class e Message Chains | 70 | 90% | 86% |
| Primitive Obsession e Inappropriate Intimacy | 80* | 91% | 86% |

\* Quantidade prevista após a inclusão dos novos testes,
a confirmar na execução final da suíte.

A redução inicial na quantidade de testes ocorreu devido
à remoção de testes associados a métodos identificados
como código morto.

Posteriormente, novos testes foram adicionados para
validar os componentes criados e as responsabilidades
transferidas durante as refatorações.

A cobertura de instruções aumentou dois pontos percentuais,
enquanto a cobertura de branches aumentou seis pontos
percentuais em relação ao baseline.

## 7. Cobertura após as refatorações estruturais

### 7.1 Cobertura geral

| Indicador | Resultado |
|---|---:|
| Meta inicial de cobertura | 50% |
| Cobertura de instruções | 91% |
| Cobertura de branches | 86% |
| Cobertura de linhas | Aproximadamente 90,9% |
| Quantidade de linhas | 452 |
| Linhas não cobertas | 41 |
| Linhas cobertas | 411 |

A cobertura de linhas foi calculada considerando a
quantidade de linhas cobertas em relação ao total de
linhas analisadas pelo JaCoCo.

```text
Cobertura de linhas = (411 / 452) × 100
Cobertura de linhas ≈ 90,9%
```

A cobertura obtida supera a meta inicial de aproximadamente
50% estabelecida para o projeto.

### 7.2 Cobertura por pacote

| Pacote | Cobertura de instruções | Cobertura de branches |
|---|---:|---:|
| `controllers` | 45% | 0% |
| `dtos` | 89% | 100% |
| `entities` | 95% | 50% |
| `services` | 99% | 94% |
| `mappers` | 100% | 100% |
| `entities.enums` | 100% | N/A |
| Pacote principal | 92% | N/A |
| **Total** | **91%** | **86%** |

N/A indica que o JaCoCo não apresenta branches aplicáveis
ao respectivo pacote.

A camada de serviços foi priorizada por concentrar as
regras de negócio da aplicação, atingindo 99% de cobertura
de instruções e 94% de cobertura de branches.

Os mappers atingiram 100% de cobertura de instruções
e de branches, conforme o relatório obtido após a quinta
refatoração estrutural.

[Relatório após as refatorações](evidencias/06-controller-primitive-obsession/)

## 8. Relação entre testes e refatorações

Os testes de caracterização foram utilizados para proteger
o comportamento existente durante as alterações.

Além disso, novos testes foram adicionados para validar
as responsabilidades dos componentes introduzidos.

| Smell | Refatoração | Testes relacionados | Comportamento protegido |
|---|---|---|---|
| CS-01 — Large Class | Extração do ResumoChatGenerator e de métodos auxiliares. | `ServicoServiceTest` | Criação de solicitações, validação de conversas e geração do resumo. |
| CS-02 — Primitive Obsession | Substituição da String pelo enum Role. | `ClienteServiceTest`, `ClienteMapperTest` | Conversão e utilização dos papéis USER e ADMIN. |
| CS-03 — Alternative Classes with Different Interfaces | Centralização das operações de mensagens no MensagemService. | `MensagemServiceTest`, `ConversaServiceTest`, `MensagemInputTest` | Criação, consulta e tratamento dos dados das mensagens. |
| CS-04 — Shotgun Surgery | Centralização das conversões nos mappers. | `ClienteMapperTest`, `ConversaMapperTest`, `ServicoMapperTest` | Preservação dos dados retornados nos DTOs. |
| CS-05 — Duplicate Code | Reutilização dos mappers e centralização das validações. | `MensagemMapperTest`, `MensagemServiceTest`, `ServicoServiceTest` | Conversões, tratamento de imagens e validação da propriedade das conversas. |
| CS-06 — Dead Code | Remoção de métodos e dependências sem utilização. | Suíte de caracterização | Preservação das operações utilizadas pela aplicação. |
| CS-07 — Comments | Remoção de comentários obsoletos. | Suíte de testes completa | Verificação de que a limpeza não introduziu regressões detectáveis pelos testes. |
| CS-08 — Inappropriate Intimacy | Transferência do login e cadastro para o ClienteService. | `ClienteControllerTest`, `ClienteServiceTest`, `ClienteMapperTest` | Validação, persistência, retornos HTTP e conversões. |
| CS-09 — Message Chains | Encapsulamento da validação de propriedade na entidade Conversa. | `MensagemServiceTest`, `ServicoServiceTest` | Verificação de que a conversa pertence ao cliente informado. |

## 9. Exemplos de testes relacionados às refatorações

### 9.1 CS-02 — Primitive Obsession

Após a criação do enum Role, foram adicionados testes para
verificar a utilização do papel padrão USER e a manutenção
do papel ADMIN quando informado no cadastro.

| Método de teste | Finalidade |
|---|---|
| `cadastrarClienteComRolePadrao` | Verificar a utilização de USER como papel padrão. |
| `cadastrarClienteComRoleAdmin` | Verificar a manutenção do papel ADMIN informado. |
| `toEntityConverteCadastro` | Verificar a conversão do papel presente no DTO para a entidade. |
| `toCadastroDtoCopiaCampos` | Verificar a representação do papel no DTO de saída. |

Exemplo:

```java
@Test
@DisplayName("cadastrarCliente mantém o papel ADMIN informado")
void cadastrarClienteComRoleAdmin() {
    ClienteCadastroDTO dto = new ClienteCadastroDTO(
            null, "admin@email.com", "123456",
            "Admin", "11", Role.ADMIN);

    when(clienteRepository.save(any(Cliente.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

    ClienteCadastroDTO resultado = service.cadastrarCliente(dto);

    assertThat(resultado.role()).isEqualTo(Role.ADMIN);
}
```

Esse teste registra o comportamento existente do cadastro.
A possibilidade de informar ADMIN permanece como uma
limitação de segurança documentada, e não como uma
recomendação para sistemas de produção.

### 9.2 CS-08 — Inappropriate Intimacy

Os testes do ClienteController foram adaptados após a
transferência das operações de cadastro e login para
o ClienteService.

O controller passou a ser testado utilizando somente
o serviço como dependência simulada.

| Método de teste | Comportamento verificado |
|---|---|
| `loginValidoDevolve200` | Retorno HTTP 200 para autenticação válida. |
| `loginInvalidoDevolve401` | Retorno HTTP 401 para credenciais inválidas. |
| `cadastrarSemLoginDevolve400` | Retorno HTTP 400 quando o login não é informado. |
| `cadastrarSemSenhaDevolve400` | Retorno HTTP 400 quando a senha não é informada. |
| `cadastrarValidoDevolve201` | Retorno HTTP 201 para cadastro realizado. |
| `loginValidoDevolveDto` | Conversão dos dados retornados pelo serviço. |
| `loginInvalidoDevolveVazio` | Ausência de resultado quando as credenciais são inválidas. |
| `cadastrarSemLogin` | Validação da obrigatoriedade do login no serviço. |
| `cadastrarSemSenha` | Validação da obrigatoriedade da senha no serviço. |

Exemplo de teste do controller refatorado:

```java
@Test
@DisplayName("login com credenciais inválidas devolve 401 sem corpo")
void loginInvalidoDevolve401() {
    ClienteLoginRequestDTO entrada =
            new ClienteLoginRequestDTO(
                    "ana@email.com", "errada");

    when(clienteService.login(entrada))
            .thenReturn(Optional.empty());

    ResponseEntity<ClienteLoginDTO> resposta =
            controller.login(entrada);

    assertThat(resposta.getStatusCode().value())
            .isEqualTo(401);
    assertThat(resposta.getBody()).isNull();

    verify(clienteService).login(entrada);
}
```

O teste verifica o retorno HTTP e a delegação da operação
ao serviço, sem necessidade de simular diretamente
o repository no controller.

### 9.3 CS-03 — Alternative Classes with Different Interfaces

A centralização das operações relacionadas às mensagens
envolveu a transferência de testes anteriormente
localizados no ConversaServiceTest para o MensagemServiceTest.

Também foram adicionados testes específicos para
MensagemInput, incluindo a verificação dos métodos
equals, hashCode e toString.

Esses testes foram necessários devido à utilização de
um atributo do tipo byte[] no record, cuja comparação
exige tratamento específico para considerar o conteúdo
do array.

## 10. Testes de caracterização e defeitos conhecidos

Os testes de caracterização registram o comportamento
existente da aplicação, inclusive quando esse comportamento
apresenta defeitos funcionais ou limitações de segurança.

Como o objetivo principal do trabalho é a refatoração,
esses defeitos não foram corrigidos de forma indiscriminada.

| Comportamento existente | Teste ou classe relacionada |
|---|---|
| Armazenamento da senha em texto puro durante o cadastro | `cadastrarClienteComRolePadrao` |
| Retorno da senha nos dados do cadastro | `cadastrarClienteComRolePadrao`, `ClienteMapperTest` |
| Campos login e role invertidos na resposta da autenticação | `loginValidoDevolveDto`, `toLoginDtoCopiaCampos` |
| Exclusão de cliente sem remoção efetiva do registro | `deleteClienteNaoApagaNada` |
| Possibilidade de informar ADMIN durante o cadastro | `cadastrarClienteComRoleAdmin` |
| Diferenças no tratamento de imagens e nas validações dos endpoints de mensagens | `MensagemServiceTest` |

A aprovação desses testes não significa que os comportamentos
registrados sejam corretos do ponto de vista funcional
ou de segurança.

Eles permitem verificar se as refatorações preservaram
os comportamentos caracterizados, mantendo as correções
funcionais fora do escopo definido.

Os detalhes dessas limitações estão disponíveis no
[diagnóstico do projeto](../DIAGNOSTICO.md).

## 11. Limitações da cobertura

Embora a cobertura obtida tenha superado a meta inicial,
algumas partes do sistema não foram completamente testadas.

| Área | Limitação | Justificativa |
|---|---|---|
| Controllers | Cobertura parcial das operações da camada web. | Priorização das regras de negócio e dos controllers diretamente envolvidos nas refatorações. |
| Entities | Nem todos os métodos e caminhos foram exercitados. | Priorização dos comportamentos relevantes ao domínio e às refatorações. |
| Services | Alguns caminhos condicionais permanecem sem cobertura. | A suíte foi direcionada aos comportamentos identificados no diagnóstico. |
| Repositories | Ausência de uma suíte específica de testes de integração com PostgreSQL. | Utilização de Mockito nos testes unitários e H2 no carregamento do contexto. |
| API REST | Ausência de testes HTTP completos para todos os endpoints. | O foco foi a caracterização das classes e das regras de negócio. |
| Frontend | Não contemplado pela suíte de testes deste repositório. | O aplicativo mobile está fora do escopo das refatorações. |
| Segurança | Ausência de uma suíte completa de testes de segurança. | A reestruturação da autenticação e autorização ficou fora do escopo. |

A cobertura mede a proporção de código executado durante
os testes, mas não garante, isoladamente, a ausência
de defeitos ou a validação de todos os comportamentos
possíveis da aplicação.

## Evidências

### Arquivos de configuração

- [pom.xml](../pom.xml)
- [Configuração do ambiente de testes](../src/test/resources/application-test.properties)
- [Código-fonte dos testes](../src/test/java/com/example/backend_piscina/)
- [Diagnóstico inicial](../DIAGNOSTICO.md)

### Relatórios de cobertura

| Etapa | Evidência |
|---|---|
| Baseline inicial | [Relatórios iniciais](evidencias/01-antes-das-refatoracoes/) |
| Refatoração 01 | [Dead Code e Comments](evidencias/02-dead-code-comments/) |
| Refatoração 02 | [Centralização dos mappers](evidencias/03-centralizacao-mappers/) |
| Refatoração 03 | [Unificação dos serviços](evidencias/04-unificacao-servicos/) |
| Refatoração 04 | [Large Class e Message Chains](evidencias/05-large-class-message-chains/) |
| Refatoração 05 | [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/) |

### Pull Requests

- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

### Comando de reprodução dos resultados

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

Relatório gerado:

`target/site/jacoco/index.html`

## Roteiro de 1 minuto

Antes de iniciar as refatorações, implementamos testes
de caracterização utilizando JUnit, Mockito e AssertJ,
com o objetivo de registrar o comportamento existente
da aplicação e evitar regressões durante as alterações.

Também configuramos o H2 como banco de dados em memória,
eliminando a necessidade de manter o PostgreSQL ativo
durante a execução dos testes.

A cobertura foi acompanhada por meio do JaCoCo.
Inicialmente, obtivemos 89% de cobertura de instruções
e 80% de branches.

Após as refatorações estruturais, esses resultados passaram
para 91% de instruções e 86% de branches, com destaque
para a camada de serviços, que atingiu 99% de cobertura
de instruções.

Dessa forma, superamos a meta inicial de aproximadamente
50% de cobertura estabelecida para o projeto.

Durante a apresentação, será demonstrado o relatório
do JaCoCo e um exemplo de teste relacionado ao
desacoplamento do ClienteController.