# 02 — Cobertura de Testes

## 1. Estratégia de testes

Antes das refatorações estruturais, foram implementados testes de caracterização para registrar o comportamento existente do backend do Pisciclean e identificar possíveis regressões durante as alterações.

Os testes foram adaptados conforme as refatorações, e novos cenários foram adicionados para validar os componentes criados e as correções realizadas durante os code reviews.

A meta inicial foi atingir aproximadamente 50% de cobertura, priorizando a camada de serviços, responsável pelas regras de negócio da aplicação.

## 2. Frameworks e ferramentas

| Ferramenta | Finalidade |
|---|---|
| JUnit 5 | Implementação e execução dos testes automatizados. |
| Mockito | Simulação das dependências das classes testadas. |
| AssertJ | Verificação dos resultados por meio de assertions. |
| JaCoCo 0.8.12 | Medição da cobertura de instruções, linhas e branches. |
| H2 | Banco de dados em memória utilizado nos testes de contexto. |
| Maven | Gerenciamento de dependências e execução dos testes. |
| Jackson | Serialização e verificação dos dados retornados em JSON. |
| GitHub Actions | Automatização dos testes e das verificações de qualidade. |

As dependências e os plugins estão configurados no [pom.xml](../pom.xml).

## 3. Organização dos testes

Os testes estão localizados no diretório:

`src/test/java/com/example/backend_piscina/`

A suíte final está organizada em dez classes de teste.

| Pacote | Classe de teste | Testes | Finalidade |
|---|---|---:|---|
| `services` | `ClienteServiceTest` | 14 | Validar as operações relacionadas aos clientes. |
| `services` | `ServicoServiceTest` | 16 | Validar solicitações, alterações de status e geração de resumos. |
| `services` | `ConversaServiceTest` | 5 | Validar as operações relacionadas às conversas. |
| `services` | `MensagemServiceTest` | 12 | Validar o registro e a consulta de mensagens. |
| `mappers` | `ClienteMapperTest` | 5 | Validar as conversões de entidades e DTOs de clientes. |
| `mappers` | `ConversaMapperTest` | 2 | Validar as conversões relacionadas às conversas. |
| `mappers` | `MensagemMapperTest` | 4 | Validar as conversões de mensagens, incluindo imagens. |
| `controllers` | `ClienteControllerTest` | 10 | Validar retornos HTTP, dados da resposta e delegação ao serviço. |
| `dtos` | `MensagemInputTest` | 11 | Validar o objeto utilizado na entrada de mensagens. |
| Pacote principal | `BackendPiscinaApplicationTests` | 1 | Verificar o carregamento do contexto do Spring Boot. |
| **Total** | **10 classes** | **80** | — |

[Código-fonte dos testes](../src/test/java/com/example/backend_piscina/)

## 4. Isolamento das dependências

### 4.1 Mockito

Os testes unitários utilizam Mockito para simular dependências, principalmente os repositories, permitindo testar as regras de negócio sem acessar uma instância real do PostgreSQL.

Exemplo de configuração do `ClienteServiceTest`:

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

O repository e o PasswordEncoder são simulados, enquanto o ClienteMapper utiliza sua implementação real.

### 4.2 H2

Na versão original, o teste `contextLoads()` dependia da disponibilidade do PostgreSQL.

Para eliminar essa dependência durante a execução dos testes, foi configurado o H2 com um perfil específico.

```java
@SpringBootTest
@ActiveProfiles("test")
class BackendPiscinaApplicationTests {

    @Test
    void contextLoads() {
    }
}
```

| Ambiente | Banco de dados ou estratégia |
|---|---|
| Execução da aplicação | PostgreSQL |
| Testes de contexto | H2 em memória |
| Testes unitários | Dependências simuladas com Mockito |

O H2 é utilizado exclusivamente no ambiente de testes, permitindo também a execução da suíte no GitHub Actions sem necessidade de configurar uma instância externa do PostgreSQL.

**Configuração:** [application-test.properties](../src/test/resources/application-test.properties).

## 5. Execução dos testes

### 5.1 Comandos

| Finalidade | Comando no Windows |
|---|---|
| Executar todos os testes | `.\mvnw.cmd clean test` |
| Executar uma classe específica | `.\mvnw.cmd test "-Dtest=ClienteServiceTest"` |
| Gerar cobertura | `.\mvnw.cmd clean test jacoco:report` |
| Executar a validação completa | `.\mvnw.cmd clean verify "-Ddependency-check.skip=true"` |

No Linux ou macOS, utiliza-se o Maven Wrapper:

```bash
./mvnw clean test
```

Para executar a validação equivalente à utilizada no CI:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O parâmetro `dependency-check.skip=true` desabilita a execução do OWASP Dependency Check nessa validação.

### 5.2 Relatórios gerados

| Relatório | Localização |
|---|---|
| Resultados dos testes | `target/surefire-reports/` |
| Cobertura HTML do JaCoCo | `target/site/jacoco/index.html` |
| Cobertura CSV do JaCoCo | `target/site/jacoco/jacoco.csv` |
| Resultado do Checkstyle | `target/checkstyle-result.xml` |

Para abrir o relatório de cobertura no Windows:

```powershell
start target/site/jacoco/index.html
```

## 6. Evolução da cobertura

As medições iniciais foram realizadas após a implementação dos testes de caracterização e antes das refatorações estruturais.

| Etapa | Testes | Cobertura de instruções | Cobertura de branches |
|---|---:|---:|---:|
| Baseline anterior às refatorações | 63 | 89% | 80% |
| Dead Code e Comments | 59 | 90% | 82% |
| Centralização dos mappers | 59 | 89% | 83% |
| Unificação dos serviços | 70 | 90% | 86% |
| Large Class e Message Chains | 70 | 90% | 86% |
| Primitive Obsession e Inappropriate Intimacy | 80* | 91% | 86% |
| Validação final | 80 | 91% | 86% |

\* Quantidade inicialmente prevista para a quinta refatoração e posteriormente confirmada na execução final.

A redução inicial na quantidade de testes ocorreu devido à remoção dos testes associados a métodos identificados como código morto.

Posteriormente, foram adicionados testes para validar os componentes criados e as responsabilidades transferidas.

### 6.1 Comparação com o baseline

| Indicador | Baseline | Final | Evolução |
|---|---:|---:|---:|
| Quantidade de testes | 63 | 80 | +17 |
| Cobertura de instruções | 89% | 91% | +2 p.p. |
| Cobertura de branches | 80% | 86% | +6 p.p. |

A cobertura aumentou mesmo com a remoção dos testes relacionados às funcionalidades sem utilização.

## 7. Resultados finais

### 7.1 Execução da suíte

A validação final foi realizada em 01/12/2026, utilizando o comando:

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

O Maven apresentou o seguinte resultado:

```text
[INFO] Results:
[INFO]
[INFO] Tests run: 80, Failures: 0, Errors: 0, Skipped: 0
```

A execução também incluiu a análise do Checkstyle e a geração do relatório do JaCoCo.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Analyzed bundle 'backend-piscina' with 38 classes
[INFO] BUILD SUCCESS
[INFO] Total time: 13.339 s
```

| Indicador | Resultado |
|---|---:|
| Testes executados | 80 |
| Testes bem-sucedidos | 80 |
| Classes de teste | 10 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Arquivos Java compilados | 41 |
| Classes analisadas pelo JaCoCo | 38 |
| Violações não suprimidas do Checkstyle | 0 |
| Tempo total do build | 13,339 segundos |
| Resultado | BUILD SUCCESS |

O teste de carregamento do contexto foi executado com o perfil `test`, utilizando o banco H2.

A execução local utilizou Java 21.0.11, com compilação direcionada ao Java 17, conforme a configuração do projeto.

### 7.2 Cobertura geral

| Indicador | Resultado |
|---|---:|
| Meta inicial | Aproximadamente 50% |
| Cobertura de instruções | 91% |
| Cobertura de linhas | 91,0% |
| Cobertura de branches | 86% |

A cobertura de linhas é calculada pela proporção entre as linhas cobertas e o total de linhas analisadas.

```text
Cobertura de linhas = (linhas cobertas / total de linhas) × 100
```

Na validação final (CI da main, commit ad30f7c, artefato jacoco-report), foram registradas 413 linhas cobertas de um total de 454:

```text
Cobertura de linhas = (413 / 454) × 100
Cobertura de linhas ≈ 91,0%
```

A cobertura final superou a meta inicial estabelecida para o projeto.

### 7.3 Cobertura por pacote

| Pacote | Instruções | Linhas | Branches |
|---|---:|---:|---:|
| `controllers` | 45% | 59,2% | 0% |
| `dtos` | 90% | 80,3% | 100% |
| `entities` | 95% | 95,5% | 50% |
| `services` | 99% | 99,3% | 94% |
| `mappers` | 100% | 100% | 100% |
| `entities.enums` | 100% | 100% | N/A |
| Pacote principal | 92% | 83,8% | N/A |
| **Total** | **91%** | **91,0%** | **86%** |

N/A indica ausência de branches aplicáveis no relatório. Os percentuais de linhas foram calculados a partir das quantidades apresentadas no JaCoCo.

A camada de serviços foi priorizada por concentrar as regras de negócio, atingindo 99% de cobertura de instruções, 99,3% de linhas e 94% de branches.

Os mappers atingiram 100% nos três indicadores.

Não existe uma classe exclusiva de testes para o ServicoMapper na suíte final. A cobertura do componente é registrada pelo JaCoCo durante a execução dos testes que o exercitam.

**Evidências:**

- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Resultado do build e dos testes](evidencias/07-validacao-final/checkstyle-terminal2.png)

## 8. Relação entre testes e refatorações

| Smell | Refatoração | Testes relacionados | Comportamento protegido |
|---|---|---|---|
| CS-01 — Large Class | Extração do ResumoChatGenerator e métodos auxiliares. | `ServicoServiceTest` | Criação de solicitações, validação de conversas e geração de resumos. |
| CS-02 — Primitive Obsession | Substituição da String pelo enum Role. | `ClienteServiceTest`, `ClienteMapperTest` | Conversão e utilização dos papéis USER e ADMIN. |
| CS-03 — Alternative Classes with Different Interfaces | Centralização das operações de mensagens. | `MensagemServiceTest`, `ConversaServiceTest`, `MensagemInputTest` | Criação, consulta e tratamento dos dados das mensagens. |
| CS-04 — Shotgun Surgery | Centralização das conversões nos mappers. | `ClienteMapperTest`, `ConversaMapperTest`, `ConversaServiceTest`, `ServicoServiceTest` | Preservação das conversões e dos dados retornados. |
| CS-05 — Duplicate Code | Reutilização dos mappers e centralização das validações. | `MensagemMapperTest`, `MensagemServiceTest`, `ServicoServiceTest` | Conversões, imagens e propriedade das conversas. |
| CS-06 — Dead Code | Remoção de métodos e dependências sem utilização. | Suíte de caracterização | Preservação das operações utilizadas pela aplicação. |
| CS-07 — Comments | Remoção de comentários obsoletos. | Suíte completa | Verificação de regressões após a limpeza. |
| CS-08 — Inappropriate Intimacy | Desacoplamento do controller e separação dos DTOs. | `ClienteControllerTest`, `ClienteServiceTest`, `ClienteMapperTest` | Validações, retornos HTTP, delegação e ausência da senha na resposta do cadastro. |
| CS-09 — Message Chains | Encapsulamento da validação de propriedade na entidade Conversa. | `MensagemServiceTest`, `ServicoServiceTest` | Verificação de que a conversa pertence ao cliente informado. |

Os detalhes das refatorações estão disponíveis em [Análise de Code Smells](01-analise-de-smells.md).

## 9. Exemplos de testes

### 9.1 Primitive Obsession

Após a introdução do enum Role, foram adicionados testes para verificar o papel padrão e a conversão dos dados.

| Método de teste | Comportamento verificado |
|---|---|
| `cadastrarClienteComRolePadrao` | Utilização de USER como papel padrão. |
| `cadastrarClienteComRoleAdmin` | Manutenção do papel ADMIN informado. |
| `toEntityConverteCadastro` | Conversão do papel do DTO para a entidade. |
| `toCadastroDtoCopiaCampos` | Representação do papel no DTO de saída. |

A possibilidade de informar ADMIN durante o cadastro é um comportamento preexistente caracterizado pelos testes, permanecendo como uma limitação de segurança.

### 9.2 Inappropriate Intimacy

Após o desacoplamento do ClienteController, seus testes passaram a utilizar o ClienteService como dependência simulada, sem acesso direto ao repository.

Exemplo:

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

O teste verifica o retorno HTTP e a delegação da operação ao serviço, demonstrando a melhoria da testabilidade do controller.

### 9.3 Alternative Classes with Different Interfaces

A centralização das operações de mensagens envolveu a transferência de testes do ConversaServiceTest para o MensagemServiceTest.

Também foram implementados 11 testes para o record MensagemInput, incluindo verificações dos métodos `equals`, `hashCode` e `toString`.

Esses testes consideram o tratamento específico necessário ao atributo `byte[]`, permitindo validar a comparação pelo conteúdo do array.

### 9.4 Correção da exposição da senha no cadastro

Durante o code review do PR #11, foi identificado que o DTO inicialmente utilizado na resposta do cadastro ainda continha o campo de senha.

O apontamento foi classificado como bloqueante e corrigido mediante a criação do ClienteCadastroOutputDTO.

Os testes do controller, serviço e mapper foram adaptados para utilizar o novo DTO.

O teste `cadastrarValidoDevolve201` verifica:

- A delegação da operação ao ClienteService.
- O retorno do código HTTP 201.
- A utilização do DTO de saída.
- A ausência do campo senha no JSON serializado.

Trecho relevante do teste:

```java
assertThat(resposta.getStatusCode().value())
        .isEqualTo(201);

assertThat(resposta.getBody()).isSameAs(saida);

ObjectMapper objectMapper = new ObjectMapper();

String json = objectMapper.writeValueAsString(
        resposta.getBody());

assertThat(objectMapper.readTree(json).has("senha"))
        .isFalse();

verify(clienteService).cadastrarCliente(entrada);
```

A correção foi validada pela suíte de testes e aprovada durante o code review.

**Evidências:**

- [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)
- [Comentário bloqueante](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882)
- [Commit da correção — 140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4)

### 9.5 Melhorias realizadas durante os code reviews

| PR | Melhoria nos testes | Evidência |
|---|---|---|
| #3 | Encadeamento de assertions nos testes de geração de resumo. | [f0e0b06](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f0e0b06) |
| #4 | Validação do timestamp dentro do intervalo de execução da conversão. | [f8db8b0](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f8db8b0) |
| #5 | Verificação de que as mensagens não são consultadas quando a conversa não existe. | [736ec77](https://github.com/HianRick/pisciclean-backend-cleancode/commit/736ec77) |
| #6 | Verificação da delegação da atualização ao ClienteService. | [9e92ea0](https://github.com/HianRick/pisciclean-backend-cleancode/commit/9e92ea0) |
| #11 | Verificação da ausência da senha na resposta do cadastro. | [140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4) |

## 10. Comportamentos caracterizados e limitações funcionais

Os testes de caracterização registram o comportamento existente da aplicação, inclusive quando apresentam limitações funcionais ou de segurança.

| Comportamento preservado | Teste relacionado |
|---|---|
| Armazenamento da senha em texto puro durante o cadastro. | `cadastrarClienteComRolePadrao` |
| Campos login e role invertidos na resposta da autenticação. | `loginValidoDevolveDto`, `toLoginDtoCopiaCampos` |
| Exclusão de cliente sem remoção efetiva do registro. | `deleteClienteNaoApagaNada` |
| Possibilidade de informar ADMIN durante o cadastro. | `cadastrarClienteComRoleAdmin` |
| Diferenças no tratamento de imagens e validações entre os endpoints de mensagens. | `MensagemServiceTest` |

A aprovação desses testes não significa que os comportamentos registrados estejam corretos do ponto de vista funcional ou de segurança.

### 10.1 Alterações intencionais de comportamento

| Alteração | Justificativa | Validação |
|---|---|---|
| Introdução do enum Role | Restringir os papéis aos valores USER e ADMIN. | Testes do ClienteService e ClienteMapper. |
| Utilização de USER quando o papel é nulo | Estabelecer o comportamento padrão do cadastro. | `cadastrarClienteComRolePadrao` |
| Remoção da senha da resposta do cadastro | Corrigir a exposição de informações sensíveis. | `cadastrarValidoDevolve201` e testes do serviço e mapper. |

Essas alterações foram documentadas no [Diagnóstico](../DIAGNOSTICO.md) e no [Changelog](../CHANGELOG.md).

## 11. Áreas não cobertas e justificativas

Apesar de superar a meta inicial, a suíte não contempla integralmente todas as áreas do sistema.

| Área | Limitação | Justificativa |
|---|---|---|
| Controllers | Cobertura parcial da camada web e ausência de cobertura dos branches contabilizados. | Priorização das regras de negócio e do ClienteController, diretamente envolvido nas refatorações. |
| DTOs | Alguns métodos e linhas não foram exercitados. | Priorização dos objetos relacionados às alterações estruturais. |
| Entities | Cobertura parcial dos caminhos condicionais. | Priorização dos comportamentos relevantes ao domínio. |
| Services | Alguns caminhos condicionais permanecem sem cobertura. | Os testes foram direcionados aos comportamentos identificados no diagnóstico. |
| Pacote principal | Parte das linhas não foi exercitada. | O teste prioriza o carregamento do contexto da aplicação. |
| Repositories | Ausência de suíte específica de integração com PostgreSQL. | Utilização de Mockito nos testes unitários e H2 no teste de contexto. |
| API REST | Ausência de testes HTTP completos para todos os endpoints. | Foco na caracterização das classes e regras de negócio. |
| Frontend | Não contemplado pela suíte. | Aplicativo mobile fora do escopo deste repositório. |
| Segurança | Ausência de suíte completa de testes de segurança. | A reestruturação da autenticação e autorização permaneceu fora do escopo. |

A verificação da ausência da senha na resposta do cadastro foi realizada por meio de um teste unitário do controller com serialização do DTO utilizando Jackson.

Essa verificação não substitui testes HTTP completos ou testes específicos de segurança.

A cobertura mede a proporção do código executado durante os testes, mas não garante a ausência de defeitos ou a validação de todos os comportamentos possíveis.

## 12. Integração contínua

A execução dos testes foi integrada ao GitHub Actions por meio do [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15).

O workflow executa verificações nas Pull Requests direcionadas à main e nos pushes realizados nessa branch.

O job de build utiliza:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

Essa execução contempla:

- Compilação da aplicação.
- Execução dos testes automatizados.
- Verificação das regras do Checkstyle.
- Geração do relatório de cobertura do JaCoCo.

O relatório de cobertura é disponibilizado como artefato da execução do workflow.

O Checkstyle foi configurado em modo bloqueante, permitindo que violações não suprimidas provoquem falhas no build.

O Dependency Check é ignorado nesse fluxo, portanto a aprovação do build não comprova a ausência de vulnerabilidades nas dependências.

**Evidências:**

- [Workflow de CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

## Evidências

### Configurações e código-fonte

- [Configuração Maven](../pom.xml)
- [Configuração do ambiente de testes](../src/test/resources/application-test.properties)
- [Código-fonte dos testes](../src/test/java/com/example/backend_piscina/)
- [Workflow de integração contínua](../.github/workflows/ci.yml)
- [Diagnóstico inicial](../DIAGNOSTICO.md)

### Relatórios de cobertura

| Etapa | Evidência |
|---|---|
| Baseline inicial | [Relatórios iniciais](evidencias/01-antes-das-refatoracoes/) |
| Dead Code e Comments | [Relatórios](evidencias/02-dead-code-comments/) |
| Centralização dos mappers | [Relatórios](evidencias/03-centralizacao-mappers/) |
| Unificação dos serviços | [Relatórios](evidencias/04-unificacao-servicos/) |
| Large Class e Message Chains | [Relatórios](evidencias/05-large-class-message-chains/) |
| Primitive Obsession e Inappropriate Intimacy | [Relatórios](evidencias/06-controller-primitive-obsession/) |
| Validação final | [Relatórios finais](evidencias/07-validacao-final/) |

### Pull Requests relacionadas aos testes

| PR | Alteração |
|---|---|
| [#3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3) | Testes de caracterização do ServicoService. |
| [#4](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4) | Testes do ClienteService e mappers. |
| [#5](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5) | Testes dos serviços de conversas e mensagens. |
| [#6](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6) | Testes do ClienteController. |
| [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Remoção dos testes associados ao código morto. |
| [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Adaptação das conversões dos mappers. |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Transferência dos testes de mensagens e inclusão dos testes de MensagemInput. |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Validação após a extração do ResumoChatGenerator. |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Testes de cadastro, login, enum Role e ausência da senha na resposta. |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Automatização dos testes no GitHub Actions. |

### Evidências finais

- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Resultado do build e dos testes](evidencias/07-validacao-final/checkstyle-terminal2.png)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](evidencias/07-validacao-final/checkstyle-terminal1.png)

### Reprodução dos resultados

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

```powershell
start target/site/jacoco/index.html
```

## Roteiro de 1 minuto

Antes das refatorações, implementamos testes de caracterização utilizando JUnit, Mockito e AssertJ, com o objetivo de registrar o comportamento existente da aplicação e identificar possíveis regressões.

Também configuramos o H2 como banco de dados em memória, eliminando a necessidade de manter o PostgreSQL ativo durante os testes.

A cobertura foi acompanhada pelo JaCoCo. Inicialmente, obtivemos 89% de cobertura de instruções e 80% de branches.

Na validação final, executamos 80 testes, sem falhas, erros ou testes ignorados, alcançando 91% de cobertura de instruções, 91,0% de linhas e 86% de branches.

Dessa forma, superamos a meta inicial de aproximadamente 50%, com destaque para a camada de serviços.

Também integramos a execução dos testes ao GitHub Actions, automatizando as verificações de qualidade do projeto.