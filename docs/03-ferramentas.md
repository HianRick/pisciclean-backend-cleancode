# 03 — Ferramentas de Qualidade

## 1. Estratégia de utilização das ferramentas

Durante o processo de refatoração do backend do Pisciclean,
foram utilizadas ferramentas de análise estática, testes
automatizados, cobertura de código e validação de commits.

O objetivo foi estabelecer mecanismos para acompanhar a
qualidade do código, identificar problemas, prevenir regressões
e padronizar o desenvolvimento realizado pelos integrantes
da equipe.

As ferramentas foram utilizadas desde a preparação do ambiente
até a validação das refatorações estruturais, permitindo
comparar os indicadores antes e depois das alterações.

Posteriormente, foram integradas verificações automatizadas
ao GitHub Actions, complementando os mecanismos de
qualidade utilizados no ambiente local.

## 2. Ferramentas utilizadas

| Ferramenta | Versão | Finalidade | Arquivo de configuração | Evidência |
|---|---|---|---|---|
| Checkstyle | 9.3 | Análise estática e verificação de padrões de código. | [checkstyle.xml](../checkstyle.xml) | [Baseline](evidencias/00-baseline-original/baseline-checkstyle.txt) |
| Maven Checkstyle Plugin | 3.6.0 | Integração do Checkstyle ao Maven. | [pom.xml](../pom.xml) | [Relatórios](evidencias/) |
| JaCoCo | 0.8.12 | Medição da cobertura de código. | [pom.xml](../pom.xml) | [Relatórios de cobertura](evidencias/) |
| JUnit | 5 | Criação e execução de testes automatizados. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| Mockito | Gerenciada pelo Spring Boot | Simulação de dependências nos testes unitários. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| AssertJ | Gerenciada pelo Spring Boot | Validação dos resultados dos testes. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| H2 | Gerenciada pelo Spring Boot | Banco de dados em memória para testes. | [application-test.properties](../src/test/resources/application-test.properties) | BackendPiscinaApplicationTests |
| Jackson | Gerenciada pelo Spring Boot | Serialização e verificação de dados JSON. | [pom.xml](../pom.xml) | ClienteControllerTest |
| Husky | 9.1.7 | Gerenciamento dos hooks do Git. | [.husky/](../.husky/) | Hooks pre-commit e commit-msg |
| Commitlint | 19.8.1 | Validação das mensagens de commit. | [commitlint.config.js](../commitlint.config.js) | Histórico de commits |
| Maven | 3.9.11 | Gerenciamento de dependências e execução do build. | [pom.xml](../pom.xml) | Maven Wrapper |
| SonarQube Cloud | Serviço em nuvem | Análise estática e verificação de qualidade nas PRs. | Integração com GitHub | Checks das Pull Requests |
| OWASP Dependency Check | 8.4.0 | Identificação de vulnerabilidades em dependências. | [pom.xml](../pom.xml) | Plugin configurado |
| GitHub Actions | Serviço em nuvem | Automatização das verificações de qualidade. | [ci.yml](../.github/workflows/ci.yml) | [Execuções do CI](https://github.com/HianRick/pisciclean-backend-cleancode/actions) |
| Spotless | A confirmar | Padronização automática da formatação do código. | Configuração a confirmar | Validação pendente |

As versões declaradas diretamente estão disponíveis no
`pom.xml` e no `package-lock.json`. As dependências gerenciadas
pelo Spring Boot utilizam o gerenciamento de versões fornecido
pelo Spring Boot 3.5.6.

## 3. Análise estática de código — Checkstyle

O Checkstyle foi utilizado como linter para identificar
violações relacionadas às convenções de nomenclatura,
estrutura dos métodos, organização e legibilidade do código.

As regras foram definidas no arquivo
[checkstyle.xml](../checkstyle.xml), considerando os problemas
identificados durante o diagnóstico inicial.

### 3.1 Regras configuradas

| Regra | Finalidade |
|---|---|
| UnusedImports | Identificar imports sem utilização. |
| AvoidStarImport | Evitar imports utilizando wildcard. |
| MethodName | Verificar a nomenclatura dos métodos. |
| MemberName | Verificar a nomenclatura dos atributos. |
| LocalVariableName | Verificar a nomenclatura das variáveis locais. |
| ParameterName | Verificar a nomenclatura dos parâmetros. |
| ConstantName | Verificar a nomenclatura das constantes. |
| NeedBraces | Exigir chaves nas estruturas condicionais. |
| EmptyBlock | Identificar blocos vazios. |
| MagicNumber | Identificar números mágicos. |
| ParameterNumber | Limitar a quantidade de parâmetros a quatro. |
| CyclomaticComplexity | Limitar a complexidade ciclomática a oito. |
| MethodLength | Limitar o tamanho dos métodos a 30 linhas, conforme a regra configurada. |

Essas regras auxiliam na identificação de características
relacionadas aos smells analisados, embora violações de
Checkstyle não correspondam necessariamente a code smells.

### 3.2 Integração com Maven

O Checkstyle foi integrado ao Maven por meio do plugin
`maven-checkstyle-plugin`, configurado no `pom.xml`.

Durante as etapas de diagnóstico e refatoração, a propriedade
`checkstyle.fail` foi mantida como `false`.

```xml
<checkstyle.fail>false</checkstyle.fail>
```

Essa configuração permitiu identificar e acompanhar as
violações existentes sem impedir a execução do build durante
o processo de refatoração.

Na etapa de finalização das ferramentas de qualidade,
foi aberto o PR #16 para configuração de supressões
específicas e justificadas das violações remanescentes.

O objetivo é permitir a utilização do Checkstyle como
mecanismo obrigatório de verificação, bloqueando
alterações que apresentem violações não contempladas
pelas exceções justificadas.

A configuração pretendida para essa etapa é:

```xml
<checkstyle.fail>true</checkstyle.fail>
```

A efetiva ativação dessa configuração e os resultados
obtidos após as supressões deverão ser confirmados
na validação final.

**Evidência:**

[PR #16 — Supressões justificadas do Checkstyle](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)

### 3.3 Comandos de execução

Executar a análise:

```powershell
.\mvnw.cmd checkstyle:check
```

Gerar o relatório HTML:

```powershell
.\mvnw.cmd checkstyle:checkstyle
```

Abrir o relatório:

```powershell
start target/reports/checkstyle.html
```

### 3.4 Evolução dos resultados

| Etapa | Violações |
|---|---:|
| Baseline inicial | 34 |
| Dead Code e Comments | 22 |
| Centralização dos mappers | 22 |
| Unificação dos serviços | 20 |
| Large Class e Message Chains | 15 |
| Primitive Obsession e Inappropriate Intimacy | 13 |

Após as cinco refatorações estruturais, a quantidade de
violações foi reduzida de 34 para 13, representando uma
redução de aproximadamente 61,8%.

Os valores correspondem às medições realizadas durante
as etapas de refatoração, antes dos ajustes finais
das ferramentas de qualidade e das supressões justificadas.

### 3.5 Violações remanescentes

| Arquivo | Regra | Quantidade |
|---|---|---:|
| `Mensagem.java` | MemberName, MethodName e ParameterName | 8 |
| `ConversaRepository.java` | MethodName | 1 |
| `MensagemRepository.java` | MethodName | 1 |
| `ServicoRepository.java` | MethodName | 1 |
| `ServicoDTO.java` | ParameterNumber | 1 |
| `ServicoService.java` | ParameterNumber | 1 |
| **Total** | | **13** |

As violações remanescentes estão relacionadas principalmente
à nomenclatura de atributos e métodos e à quantidade de
parâmetros dos construtores.

O tratamento dessas ocorrências foi encaminhado
por meio do PR #16, destinado à configuração de
supressões específicas e justificadas do Checkstyle.

### 3.6 Justificativas para as supressões

As características remanescentes foram analisadas
considerando o escopo do trabalho, a compatibilidade
da aplicação e as convenções dos frameworks utilizados.

| Arquivo ou componente | Característica | Justificativa |
|---|---|---|
| `Mensagem.java` | Nomes de atributos, métodos e parâmetros com underscores. | Preservação dos contratos de persistência e comunicação da aplicação. |
| Repositories | Underscores nos métodos de consulta. | Utilização das convenções de consultas derivadas do Spring Data JPA. |
| `ServicoDTO.java` | Construtor com quantidade de parâmetros superior ao limite. | Preservação da estrutura de representação dos dados. |
| `ServicoService.java` | Quantidade de parâmetros do construtor superior ao limite. | Manutenção da injeção explícita das dependências necessárias ao serviço. |

As supressões devem ser específicas para as ocorrências
justificadas, evitando desabilitar regras de qualidade
de forma indiscriminada.

As supressões não representam a correção das violações
ou a eliminação de code smells, mas exceções justificadas
ao conjunto de regras adotado.

Por esse motivo, os resultados obtidos após as supressões
devem ser diferenciados dos resultados das refatorações
estruturais.

### 3.7 Validação final do Checkstyle

| Indicador | Situação |
|---|---|
| Violações no baseline | 34 |
| Violações após as refatorações estruturais | 13 |
| Redução obtida pelas refatorações | Aproximadamente 61,8% |
| Supressões justificadas | PR #16 |
| Violações não suprimidas na versão final | A confirmar |
| Bloqueio obrigatório de violações | A confirmar na configuração final |

Os resultados definitivos deverão ser registrados após
a integração das supressões e a execução das verificações
na versão final do projeto.

**Evidências:**

- [Baseline do Checkstyle](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Evidências das refatorações](evidencias/)
- [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)

## 4. Formatador de código

O uso de um formatador foi previsto no diagnóstico inicial
para padronizar automaticamente a apresentação do código-fonte.

A ferramenta prevista é o Spotless, utilizando o
google-java-format para a formatação dos arquivos Java.

A utilização de um formatador busca garantir consistência
em aspectos como:

- Indentação.
- Espaçamento.
- Quebras de linha.
- Organização dos imports.
- Formatação das estruturas do código.

### 4.1 Diferença entre linter e formatador

| Ferramenta | Responsabilidade |
|---|---|
| Checkstyle | Identificar violações das regras e convenções de código configuradas. |
| Spotless | Padronizar automaticamente a formatação do código-fonte. |

As ferramentas possuem responsabilidades complementares,
permitindo verificar padrões de qualidade e manter
uma apresentação consistente do código.

### 4.2 Situação da configuração

A implementação e a validação do Spotless deverão
ser confirmadas na versão final do projeto.

Após essa confirmação, serão registrados:

- Versão da ferramenta.
- Arquivo de configuração.
- Comandos de formatação e verificação.
- Integração com os mecanismos de qualidade.
- Evidências de execução.

## 5. Testes automatizados

Foram utilizadas as ferramentas JUnit 5, Mockito e AssertJ
para implementar a suíte de testes automatizados.

Também foi utilizada a biblioteca Jackson para verificar
a representação JSON dos dados retornados no cadastro
de clientes.

### 5.1 JUnit 5

O JUnit foi utilizado para estruturar e executar os testes
de caracterização e os testes adicionados durante
as refatorações.

Exemplos de anotações utilizadas:

- `@Test`: identifica um método de teste.
- `@BeforeEach`: configura o ambiente antes de cada teste.
- `@DisplayName`: descreve o comportamento verificado.
- `@ExtendWith`: integra extensões ao ambiente de testes.

### 5.2 Mockito

O Mockito foi utilizado para simular dependências, permitindo
testar as classes de forma isolada.

Entre as dependências simuladas estão os repositories,
os services e o PasswordEncoder.

Essa abordagem reduz a necessidade de serviços externos
durante a execução dos testes unitários.

### 5.3 AssertJ

O AssertJ foi utilizado para verificar os resultados dos
testes por meio de assertions expressivas.

Exemplo:

```java
assertThat(resultado.role()).isEqualTo(Role.ADMIN);
```

Também foram utilizadas assertions para verificar exceções,
valores nulos, coleções e resultados retornados pelos serviços.

### 5.4 H2

O H2 foi configurado como banco de dados em memória para
permitir a execução do teste de carregamento do contexto
do Spring Boot sem depender de um PostgreSQL ativo.

A configuração é realizada por meio do perfil `test`,
ativado pela anotação:

```java
@ActiveProfiles("test")
```

O PostgreSQL permanece como banco de dados utilizado
na execução normal da aplicação.

A utilização do H2 também possibilita a execução
da suíte de testes no GitHub Actions sem necessidade
de configurar uma instância externa do PostgreSQL.

### 5.5 Jackson

Durante o code review do PR #11, foi identificada
a necessidade de corrigir a exposição da senha
na resposta do cadastro.

Após a criação do ClienteCadastroOutputDTO, o teste
do controller passou a utilizar ObjectMapper para
serializar o DTO retornado e verificar a ausência
do campo senha.

```java
ObjectMapper objectMapper = new ObjectMapper();

String json = objectMapper.writeValueAsString(
        resposta.getBody());

assertThat(objectMapper.readTree(json).has("senha"))
        .isFalse();
```

Essa verificação foi incorporada ao teste
`cadastrarValidoDevolve201`, complementando as
verificações de retorno HTTP e delegação ao serviço.

[PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

### 5.6 Execução dos testes

```powershell
.\mvnw.cmd clean test
```

Os detalhes da suíte, da relação dos testes com as
refatorações e das limitações da cobertura estão disponíveis
no documento [Cobertura de Testes](02-cobertura-de-testes.md).

## 6. Cobertura de código — JaCoCo

O JaCoCo foi integrado ao Maven para medir a proporção de
código executada durante os testes automatizados.

A ferramenta permite acompanhar diferentes indicadores,
incluindo:

- Cobertura de instruções.
- Cobertura de linhas.
- Cobertura de branches.
- Cobertura de métodos e classes.
- Indicadores de complexidade ciclomática.

### 6.1 Comando de execução

```powershell
.\mvnw.cmd clean test jacoco:report
```

O relatório HTML é gerado no diretório:

`target/site/jacoco/index.html`

No Windows, o relatório pode ser aberto com:

```powershell
start target/site/jacoco/index.html
```

### 6.2 Resultados obtidos

| Indicador | Baseline | Após as refatorações |
|---|---:|---:|
| Cobertura de instruções | 89% | 91% |
| Cobertura de branches | 80% | 86% |

Os resultados foram acompanhados durante as etapas de
refatoração, permitindo identificar alterações na cobertura
e orientar a implementação de novos testes.

A cobertura obtida supera a meta inicial de aproximadamente
50% estabelecida para o trabalho.

Esses indicadores correspondem às medições realizadas
durante as refatorações estruturais.

### 6.3 Integração com GitHub Actions

Com a implementação da integração contínua, a geração
dos relatórios de cobertura passou a fazer parte
das verificações automatizadas do repositório.

O relatório HTML do JaCoCo é disponibilizado como
artefato do workflow, permitindo sua consulta após
a execução do pipeline.

O diretório publicado é:

`target/site/jacoco/`

O artefato é identificado como:

`jacoco-report`

Essa configuração facilita o acompanhamento dos
resultados e a coleta de evidências das verificações.

**Evidências:**

- [Relatórios do JaCoCo](evidencias/)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

## 7. Hooks do Git — Husky

O Husky foi utilizado para integrar verificações de qualidade
ao fluxo local de desenvolvimento.

As configurações estão disponíveis no diretório
[.husky/](../.husky/).

### 7.1 Instalação

As dependências das ferramentas são gerenciadas por meio
do npm, utilizando os arquivos:

- [package.json](../package.json)
- [package-lock.json](../package-lock.json)

Para instalar as dependências e preparar os hooks:

```bash
npm ci
```

O script `prepare` do `package.json` inicializa o Husky.

```json
"scripts": {
    "prepare": "husky"
}
```

### 7.2 Hook pre-commit

O hook `pre-commit` executa a análise do Checkstyle
antes da criação do commit.

Arquivo: [.husky/pre-commit](../.husky/pre-commit).

```bash
./mvnw -q -B checkstyle:check
```

Durante a fase de refatoração, as violações foram registradas
sem bloquear o commit, pois a propriedade `checkstyle.fail`
estava configurada como `false`.

Após a finalização das supressões e a ativação da falha
obrigatória do Checkstyle, o hook deverá impedir
commits que apresentem violações não suprimidas.

A validação desse comportamento deverá ser realizada
na configuração final do projeto.

### 7.3 Hook commit-msg

O hook `commit-msg` verifica se a mensagem do commit
segue o padrão Conventional Commits.

Arquivo: [.husky/commit-msg](../.husky/commit-msg).

```bash
npx --no -- commitlint --edit "$1"
```

Esse hook permite validar a mensagem antes que o commit
seja efetivamente registrado.

### 7.4 Relação entre os hooks

| Hook | Ferramenta | Finalidade |
|---|---|---|
| pre-commit | Checkstyle | Verificar os padrões de código antes da criação do commit. |
| commit-msg | Commitlint | Verificar se a mensagem do commit segue a convenção adotada. |

Os hooks atuam no ambiente local de desenvolvimento.

As verificações realizadas na integração contínua
complementam esses mecanismos, permitindo validar
as alterações enviadas ao repositório.

## 8. Validação de commits — Commitlint

O Commitlint foi configurado para padronizar as mensagens
de commit de acordo com a convenção Conventional Commits.

Arquivo: [commitlint.config.js](../commitlint.config.js).

```javascript
module.exports = {
    extends: ['@commitlint/config-conventional']
};
```

### 8.1 Tipos de commits utilizados

| Prefixo | Finalidade |
|---|---|
| `feat` | Adição de funcionalidades. |
| `fix` | Correção de problemas. |
| `refactor` | Reorganização interna do código. |
| `test` | Inclusão ou alteração de testes. |
| `docs` | Alterações na documentação. |
| `chore` | Configurações e manutenção do projeto. |
| `ci` | Alterações relacionadas à integração contínua. |
| `style` | Alterações de formatação sem impacto funcional. |

Exemplos de mensagens utilizadas durante o projeto:

```text
refactor: reorganiza responsabilidades dos servicos
refactor: desacopla ClienteController e introduz enum Role
refactor: extrai constantes textuais do ResumoChatGenerator
fix: remove exposicao da senha na resposta do cadastro
docs: corrige estrutura do projeto e adiciona indice
docs: corrige referencias e inconsistencias do diagnostico
ci: adiciona timeout aos jobs do workflow
```

### 8.2 Validação local e remota

A validação local está configurada por meio do hook
`commit-msg` do Husky.

A validação das mensagens de commit também foi
integrada ao workflow do GitHub Actions por meio
do PR #15.

| Ambiente | Mecanismo | Situação |
|---|---|---|
| Desenvolvimento local | Husky e Commitlint | Implementado |
| Integração contínua | Job commitlint do GitHub Actions | Implementado |

Essa configuração contribui para a padronização
do histórico de desenvolvimento e facilita
a identificação da finalidade das alterações.

[Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

## 9. Integração contínua — GitHub Actions

A integração contínua foi implementada por meio do
PR #15, automatizando as verificações de qualidade
do código no repositório.

O workflow está configurado no arquivo:

[.github/workflows/ci.yml](../.github/workflows/ci.yml)

A execução ocorre em Pull Requests direcionadas à
branch main e em pushes realizados nessa branch.

### 9.1 Eventos de execução

```yaml
name: CI

on:
  pull_request:
    branches: [main]

  push:
    branches: [main]
```

Essa configuração permite executar as verificações
durante a revisão das Pull Requests e após a
integração das alterações na branch principal.

### 9.2 Organização do pipeline

O pipeline foi organizado em dois jobs:

| Job | Responsabilidade |
|---|---|
| build | Compilação, execução dos testes, Checkstyle e geração do relatório de cobertura. |
| commitlint | Validação das mensagens dos commits presentes na Pull Request. |

A separação permite identificar individualmente
falhas relacionadas ao build e falhas relacionadas
à padronização das mensagens de commit.

### 9.3 Ambiente de execução

| Recurso | Configuração |
|---|---|
| Sistema operacional | Ubuntu Latest |
| Java | Java 17 — Eclipse Temurin |
| Node.js | Versão 20 |
| Gerenciamento do build | Maven Wrapper |
| Gerenciamento das dependências do Commitlint | npm |
| Banco de dados nos testes de contexto | H2 |
| Cache de dependências | Maven e npm |

Também foi configurado o cache das dependências do
Maven e do npm para auxiliar na eficiência das
execuções do pipeline.

### 9.4 Verificações automatizadas

| Verificação | Finalidade |
|---|---|
| Build | Verificar a compilação da aplicação. |
| Testes automatizados | Identificar regressões nos comportamentos testados. |
| Checkstyle | Verificar as regras de qualidade do código. |
| JaCoCo | Gerar relatórios de cobertura. |
| Commitlint | Validar as mensagens de commit. |

O comando utilizado no job de build é:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

A utilização do H2 no ambiente de testes permite
executar a suíte sem depender de uma instância
externa do PostgreSQL.

A análise de dependências com OWASP Dependency Check
é ignorada nesse workflow, conforme o parâmetro
`dependency-check.skip`.

### 9.5 Publicação dos relatórios de cobertura

O relatório do JaCoCo é disponibilizado como
artefato do GitHub Actions, permitindo sua consulta
após a execução do pipeline.

Trecho da configuração:

```yaml
- name: Publica relatório de cobertura
  if: always()
  uses: actions/upload-artifact@v4
  with:
    name: jacoco-report
    path: target/site/jacoco/
```

A condição `always()` permite que a etapa de publicação
seja executada mesmo quando uma etapa anterior apresenta
falha, desde que o relatório esteja disponível.

### 9.6 Validação das mensagens de commit

O job de Commitlint é executado nas Pull Requests
e verifica as mensagens dos commits presentes entre
a base e o estado atual da branch.

A condição utilizada restringe a execução do job
aos eventos de Pull Request.

```yaml
if: github.event_name == 'pull_request'
```

O comando utilizado para validação é:

```yaml
- name: Valida mensagens dos commits do PR
  run: npx commitlint --from ${{ github.event.pull_request.base.sha }} --to ${{ github.event.pull_request.head.sha }} --verbose
```

Essa configuração complementa a validação local
realizada pelo hook commit-msg do Husky.

### 9.7 Integração do linter

| Etapa | Mecanismo | Situação |
|---|---|---|
| Desenvolvimento local | Hook pre-commit | Implementado |
| Integração contínua | GitHub Actions | Implementado |

### 9.8 Validação dos commits

| Etapa | Mecanismo | Situação |
|---|---|---|
| Desenvolvimento local | Hook commit-msg | Implementado |
| Integração contínua | GitHub Actions | Implementado |

### 9.9 Melhorias realizadas durante o code review

Durante o code review do PR #15, foi sugerida
a inclusão da configuração `timeout-minutes`
nos jobs do workflow.

A sugestão foi classificada como não bloqueante.

O objetivo da alteração foi estabelecer um limite
de duração para as execuções, evitando que jobs
travados consumam recursos desnecessariamente.

A sugestão foi aplicada e as alterações foram
novamente submetidas à revisão.

O PR #15 foi posteriormente integrado à branch main.

### 9.10 Fluxo de integração contínua

```mermaid
flowchart TD
    A[Alteração no código] --> B[Hooks locais]
    B --> C[Commit]
    C --> D[Push]
    D --> E[Pull Request para main]
    E --> F[GitHub Actions]
    F --> G[Build e testes]
    F --> H[Commitlint]
    G --> I[Checkstyle]
    G --> J[Relatório JaCoCo]
    I --> K[Resultado dos checks]
    J --> K
    H --> K
    K --> L[Code review e aprovação]
    L --> M[Merge na main]
    M --> N[Execução do CI na main]
```

A integração depende das verificações e aprovações
exigidas pelas regras de proteção do repositório.

### 9.11 Situação da integração contínua

O workflow foi integrado à branch main.

A obrigatoriedade dos checks nas regras de proteção
da branch deverá ser confirmada na validação final
do repositório.

**Evidências:**

- [PR #15 — Configuração da integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Arquivo de configuração do CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

## 10. Análise de qualidade — SonarQube Cloud

O SonarQube Cloud foi utilizado como ferramenta complementar
de análise estática durante as Pull Requests.

A ferramenta permite acompanhar indicadores relacionados
à qualidade do código, incluindo:

- Problemas de manutenibilidade.
- Code smells.
- Problemas de confiabilidade.
- Questões de segurança.
- Duplicação de código.
- Cobertura de testes, quando o relatório é disponibilizado
  para a análise.

Durante o desenvolvimento, foram analisados os apontamentos
apresentados pela ferramenta nas Pull Requests.

### 10.1 Exemplo de utilização

Na refatoração de unificação dos serviços de mensagens,
o SonarQube apontou problemas relacionados ao objeto
`MensagemInput`, implementado como um record que possui
um atributo do tipo `byte[]`.

Para atender aos apontamentos, foram implementados os métodos:

- `equals()`.
- `hashCode()`.
- `toString()`.

Também foram adicionados testes específicos no arquivo
`MensagemInputTest.java` para validar esses comportamentos.

Esse processo permitiu utilizar os resultados da análise
estática como apoio à revisão e à melhoria do código.

### 10.2 Tratamento dos apontamentos

Os apontamentos identificados durante as análises
foram avaliados considerando:

- O impacto sobre a qualidade do código.
- O comportamento existente da aplicação.
- A necessidade de preservar os contratos utilizados.
- A relação com as refatorações realizadas.
- A possibilidade de validar as alterações por testes.

As correções foram realizadas nas branches correspondentes
e submetidas novamente às verificações de qualidade.

### 10.3 Quality Gates

Os Quality Gates estabelecem condições utilizadas para
avaliar a qualidade do código analisado.

Os resultados podem ser consultados na aba Checks
das Pull Requests do GitHub.

Durante o processo de refatoração e revisão, foram
realizadas novas execuções das análises após as
correções dos apontamentos.

A confirmação dos resultados finais dos Quality Gates
de todas as Pull Requests deverá ser realizada antes
da entrega do projeto.

### 10.4 Relação entre Checkstyle e SonarQube Cloud

| Ferramenta | Utilização no projeto |
|---|---|
| Checkstyle | Verificação das regras e convenções de código configuradas localmente e na integração contínua. |
| SonarQube Cloud | Análise complementar de qualidade, manutenibilidade, confiabilidade e segurança nas Pull Requests. |

As duas ferramentas possuem responsabilidades
complementares e foram utilizadas para acompanhar
a qualidade das alterações realizadas.

**Evidências:**

- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [PR #9 — Unificação dos serviços](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9)
- [Evidências da unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Testes automatizados](../src/test/java/)

## 11. Análise de dependências — OWASP Dependency Check

O OWASP Dependency Check está configurado no `pom.xml`
por meio do plugin `dependency-check-maven`.

Sua finalidade é identificar vulnerabilidades conhecidas
nas dependências utilizadas pelo projeto.

A ferramenta complementa as verificações de qualidade
do código-fonte, direcionando a análise para as bibliotecas
e dependências externas.

No workflow de integração contínua, a execução desse
plugin é desabilitada por meio do parâmetro:

```text
-Ddependency-check.skip=true
```

Portanto, a aprovação do pipeline não representa
uma validação das vulnerabilidades das dependências.

**Situação:** plugin configurado, mas sem resultados
de execução registrados nesta documentação.

A presença do plugin não significa que todas as
dependências estejam livres de vulnerabilidades.

## 12. Utilização de inteligência artificial

Durante o desenvolvimento do trabalho, ferramentas de
inteligência artificial foram utilizadas como apoio
à análise, refatoração, implementação de testes
e elaboração da documentação.

### 12.1 Ferramentas e modelos utilizados

| Ferramenta | Desenvolvedor | Modelo | Finalidade |
|---|---|---|---|
| ChatGPT | OpenAI | Versão a confirmar | Apoio na análise de smells, refatorações, testes e documentação. |
| Claude | Anthropic | Versão a confirmar | Apoio no planejamento, configuração das ferramentas e elaboração do CI. |

As versões específicas dos modelos deverão ser confirmadas
pelos integrantes responsáveis pela utilização de cada
ferramenta.

### 12.2 Atividades realizadas com apoio de IA

| Atividade | Aplicação |
|---|---|
| Diagnóstico inicial | Apoio na identificação e classificação dos code smells. |
| Planejamento | Sugestão de técnicas de refatoração e organização das etapas. |
| Refatoração | Sugestão de alterações estruturais nas classes e métodos. |
| Testes automatizados | Apoio na elaboração e adaptação dos testes de caracterização. |
| Análise de erros | Interpretação de falhas de compilação, testes e ferramentas de qualidade. |
| Configuração de ferramentas | Apoio na configuração do H2, Checkstyle, JaCoCo e integração contínua. |
| Code review | Apoio na interpretação dos comentários e na elaboração das correções. |
| Controle de versão | Auxílio na resolução de conflitos e organização das branches. |
| Documentação | Organização das informações, indicadores e evidências das refatorações. |

### 12.3 Revisão e validação do código gerado

Considerando as orientações relacionadas ao uso de
inteligência artificial estudadas no Tópico 15, as sugestões
geradas pelas ferramentas não foram consideradas
automaticamente corretas.

O processo de validação envolveu:

1. Análise do código existente e de suas responsabilidades.
2. Avaliação das sugestões apresentadas pela ferramenta.
3. Adequação das sugestões ao contexto do projeto.
4. Verificação das dependências e dos contratos existentes.
5. Implementação das alterações em branches específicas.
6. Execução dos testes automatizados.
7. Análise dos relatórios do Checkstyle e JaCoCo.
8. Verificação dos apontamentos do SonarQube.
9. Revisão das alterações por meio de Pull Requests.
10. Correção dos apontamentos identificados pelos integrantes.
11. Execução das verificações automatizadas no GitHub Actions.

A responsabilidade pela aceitação das alterações permanece
com os integrantes da equipe.

### 12.4 Exemplos de limitações encontradas

| Limitação | Impacto | Tratamento |
|---|---|---|
| Sugestões incompatíveis com o código existente | Possibilidade de erros de compilação e incompatibilidade entre classes. | Conferência das assinaturas dos métodos e adaptação ao projeto. |
| Alterações que poderiam modificar regras de negócio | Risco de introduzir mudanças funcionais fora do escopo. | Utilização dos testes de caracterização e revisão das sugestões. |
| Dependência de informações sobre o ambiente | Sugestões podem não considerar configurações locais e dependências disponíveis. | Análise dos erros reais de execução e dos arquivos de configuração. |
| Código sujeito a apontamentos de análise estática | Uma solução funcional pode não atender a todas as regras de qualidade. | Revisão dos resultados do SonarQube e Checkstyle. |
| Sugestões de refatorações desnecessárias | Possibilidade de aumentar a complexidade ou ampliar o escopo. | Avaliação dos benefícios e dos riscos antes da implementação. |
| Informações desatualizadas sobre branches e arquivos | Possibilidade de alterar arquivos incorretos ou gerar links inválidos. | Conferência do estado do Git e da estrutura real do repositório. |

### 12.5 Exemplos práticos de revisão das sugestões

Um exemplo ocorreu durante a implementação do objeto
`MensagemInput`, em que a utilização de um array dentro
de um record exigiu ajustes adicionais após a análise
do SonarQube.

Outro exemplo foi a necessidade de configurar o H2 após
identificar que o teste de carregamento do contexto
dependia de uma instância ativa do PostgreSQL.

Durante o code review do PR #11, também foi identificada
a exposição da senha no DTO inicialmente utilizado
como resposta do cadastro.

Após a análise do apontamento, foi criado um DTO
específico de saída, acompanhado pela adaptação
dos testes automatizados.

Esses casos demonstram que as sugestões produzidas
com apoio de IA precisam ser verificadas por meio
do código-fonte, dos testes, das ferramentas de
qualidade e da revisão realizada pelos integrantes.

## 13. Ferramentas previstas e não utilizadas

O PMD foi considerado durante o planejamento inicial
como ferramenta complementar de análise estática
e medição de complexidade ciclomática.

Entretanto, não foi integrado às etapas de refatoração
realizadas até o momento.

O Checkstyle e o SonarQube Cloud foram utilizados
como ferramentas de análise estática, enquanto o JaCoCo
forneceu os indicadores de cobertura.

A decisão de não adicionar o PMD evitou a inclusão
de uma ferramenta adicional sem necessidade comprovada
para o escopo atual do projeto.

A utilização do Spotless permanece sujeita à confirmação
da configuração final.

## 14. Resumo da utilização das ferramentas

| Recurso | Ferramenta | Situação |
|---|---|---|
| Análise estática local | Checkstyle | Implementado |
| Supressões justificadas | Checkstyle | PR #16; validação final a confirmar |
| Formatação automática | Spotless | A confirmar |
| Testes automatizados | JUnit, Mockito e AssertJ | Implementado |
| Banco de dados de testes | H2 | Implementado |
| Verificação da representação JSON | Jackson | Utilizado |
| Cobertura de código | JaCoCo | Implementado |
| Hooks do Git | Husky | Implementado |
| Validação local de commits | Commitlint | Implementado |
| Validação de commits no CI | Commitlint e GitHub Actions | Implementado |
| Testes e linter no CI | GitHub Actions | Implementado |
| Publicação de relatórios de cobertura | GitHub Actions | Implementado no workflow |
| Análise complementar de qualidade | SonarQube Cloud | Utilizado |
| Análise de dependências | OWASP Dependency Check | Configurado; execução não comprovada |
| Apoio de inteligência artificial | ChatGPT e Claude | Utilizados |

Os resultados definitivos das ferramentas deverão
ser registrados após a conclusão das configurações
e a execução da validação final do projeto.

## Evidências

### Arquivos de configuração

- [pom.xml](../pom.xml)
- [checkstyle.xml](../checkstyle.xml)
- [package.json](../package.json)
- [package-lock.json](../package-lock.json)
- [commitlint.config.js](../commitlint.config.js)
- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração do H2](../src/test/resources/application-test.properties)
- [Configuração do Maven Wrapper](../.mvn/wrapper/maven-wrapper.properties)
- [Template de Pull Request](../.github/pull_request_template.md)
- [Workflow de integração contínua](../.github/workflows/ci.yml)

### Relatórios

- [Baseline do Checkstyle](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Medições iniciais](evidencias/01-antes-das-refatoracoes/)
- [Dead Code e Comments](evidencias/02-dead-code-comments/)
- [Centralização dos mappers](evidencias/03-centralizacao-mappers/)
- [Unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Large Class e Message Chains](evidencias/05-large-class-message-chains/)
- [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/)

### Pull Requests

| Pull Request | Evidência |
|---|---|
| [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Correções relacionadas ao SonarQube e inclusão de testes do MensagemInput. |
| [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Extração de constantes e reorganização das responsabilidades dos serviços. |
| [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Correção da exposição da senha e atualização dos testes. |
| [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Configuração do GitHub Actions e inclusão de timeout nos jobs. |
| [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Configuração de supressões justificadas do Checkstyle. |

### Repositório

- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Código-fonte dos testes](../src/test/java/)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

### Comandos de validação

Instalar as dependências das ferramentas locais:

```powershell
npm ci
```

Executar os testes e verificações de qualidade:

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

Gerar o relatório HTML do Checkstyle:

```powershell
.\mvnw.cmd checkstyle:checkstyle
```

Executar a validação utilizada no CI:

```powershell
.\mvnw.cmd -B verify "-Ddependency-check.skip=true"
```

### Relatórios gerados

| Relatório | Localização |
|---|---|
| Checkstyle | `target/reports/checkstyle.html` |
| JaCoCo | `target/site/jacoco/index.html` |
| Testes automatizados | `target/surefire-reports/` |
| Artefato de cobertura do CI | `jacoco-report` |

## Roteiro de 1 minuto

Durante o desenvolvimento do projeto, utilizamos diferentes
ferramentas para acompanhar e melhorar a qualidade do código.

O Checkstyle foi utilizado como linter, permitindo identificar
violações de nomenclatura, organização e estrutura do código.
Após as refatorações estruturais, reduzimos essas violações
de 34 para 13.

Utilizamos JUnit, Mockito e AssertJ para os testes automatizados,
JaCoCo para acompanhar a cobertura e H2 para eliminar
a dependência do PostgreSQL durante os testes.

Também configuramos o Husky e o Commitlint para integrar
verificações ao fluxo de commits.

Implementamos um pipeline de integração contínua com
GitHub Actions, automatizando os testes, o Checkstyle,
a geração dos relatórios de cobertura e a validação
das mensagens de commit.

O SonarQube Cloud foi utilizado como ferramenta complementar
de análise das Pull Requests.

Além disso, utilizamos inteligência artificial como apoio
às refatorações, revisando as sugestões por meio da análise
do código, execução dos testes e ferramentas de qualidade.

Durante a apresentação, serão demonstrados os arquivos de
configuração, os relatórios de qualidade e os mecanismos
de verificação do repositório.