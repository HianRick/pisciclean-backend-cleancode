# 03 — Ferramentas de Qualidade

## 1. Estratégia de utilização das ferramentas

Durante as refatorações do backend do Pisciclean, foram utilizadas ferramentas de análise estática, testes automatizados, cobertura de código e validação de commits.

O objetivo foi acompanhar a evolução da qualidade do código, identificar problemas, prevenir regressões e padronizar o desenvolvimento, integrando verificações locais e automatizadas.

## 2. Ferramentas utilizadas

| Ferramenta | Versão | Finalidade | Configuração | Evidência |
|---|---|---|---|---|
| Checkstyle | 9.3 | Verificação de padrões e qualidade do código. | [checkstyle.xml](../checkstyle.xml) | [Relatório final](evidencias/07-validacao-final/checkstyle-summary.png) |
| Maven Checkstyle Plugin | 3.6.0 | Integração do Checkstyle ao Maven. | [pom.xml](../pom.xml) | [Resultado final](evidencias/07-validacao-final/checkstyle-terminal1.png) |
| JaCoCo | 0.8.12 | Medição da cobertura de código. | [pom.xml](../pom.xml) | [Cobertura final](evidencias/07-validacao-final/jacoco.png) |
| JUnit | 5 | Implementação e execução dos testes automatizados. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| Mockito | Gerenciada pelo Spring Boot | Simulação de dependências nos testes unitários. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| AssertJ | Gerenciada pelo Spring Boot | Validação dos resultados dos testes. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| H2 | 2.3.232 | Banco de dados em memória para testes. | [application-test.properties](../src/test/resources/application-test.properties) | BackendPiscinaApplicationTests |
| Jackson | Gerenciada pelo Spring Boot | Serialização e verificação de dados JSON. | [pom.xml](../pom.xml) | ClienteControllerTest |
| Husky | 9.1.7 | Gerenciamento dos hooks do Git. | [.husky/](../.husky/) | Hooks pre-commit e commit-msg |
| Commitlint | 19.8.1 | Validação das mensagens de commit. | [commitlint.config.js](../commitlint.config.js) | [PR #2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2) |
| Maven | 3.9.11 | Gerenciamento de dependências e execução do build. | [Maven Wrapper](../.mvn/wrapper/maven-wrapper.properties) | [Build final](evidencias/07-validacao-final/checkstyle-terminal2.png) |
| SonarQube Cloud | Serviço em nuvem | Análise estática complementar nas PRs. | Integração com GitHub | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| GitHub Actions | Serviço em nuvem | Automatização das verificações de qualidade. | [ci.yml](../.github/workflows/ci.yml) | [Execuções do CI](https://github.com/HianRick/pisciclean-backend-cleancode/actions) |
| OWASP Dependency Check | 8.4.0 | Identificação de vulnerabilidades em dependências. | [pom.xml](../pom.xml) | Configurado, mas sem resultados de execução registrados |
| Formatador da IDE | Não registrada | Formatação dos arquivos durante o desenvolvimento. | Configuração local da IDE | Alterações de formatação no histórico |

As versões declaradas diretamente estão disponíveis no `pom.xml` e no `package-lock.json`. As demais dependências utilizam o gerenciamento de versões do Spring Boot 3.5.6.

## 3. Análise estática — Checkstyle

O Checkstyle foi utilizado como linter para identificar violações relacionadas à nomenclatura, estrutura dos métodos, organização e legibilidade do código.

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
| MethodLength | Limitar o tamanho dos métodos a 30 linhas. |

**Configuração:** [checkstyle.xml](../checkstyle.xml).

### 3.2 Integração com Maven

Durante as refatorações, o Checkstyle foi mantido em modo não bloqueante para permitir o tratamento gradual das violações existentes.

Configuração inicial:

```xml
<checkstyle.fail>false</checkstyle.fail>
```

Após as refatorações e a configuração das supressões justificadas, o modo bloqueante foi ativado.

Configuração final:

```xml
<checkstyle.fail>true</checkstyle.fail>
```

O plugin utiliza as seguintes configurações:

```xml
<configuration>
    <configLocation>checkstyle.xml</configLocation>
    <suppressionsLocation>checkstyle-suppressions.xml</suppressionsLocation>
    <includeTestSourceDirectory>false</includeTestSourceDirectory>
    <consoleOutput>true</consoleOutput>
    <violationSeverity>error</violationSeverity>
    <failOnViolation>${checkstyle.fail}</failOnViolation>
</configuration>
```

O Checkstyle também está integrado à fase `verify` do Maven.

Dessa forma, violações não suprimidas podem provocar falhas nas verificações locais e no build do GitHub Actions.

A ativação do bloqueio atende ao encaminhamento registrado durante o [code review do PR #2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2#discussion_r4732012986).

### 3.3 Evolução dos resultados

| Etapa | Violações |
|---|---:|
| Baseline inicial | 34 |
| Dead Code e Comments | 22 |
| Centralização dos mappers | 22 |
| Unificação dos serviços | 20 |
| Large Class e Message Chains | 15 |
| Primitive Obsession e Inappropriate Intimacy | 13 |
| Validação final com supressões | 0 não suprimidas |

As refatorações reduziram a quantidade de violações de 34 para 13, representando uma redução de aproximadamente 61,8%.

As ocorrências remanescentes receberam supressões justificadas.

### 3.4 Violações remanescentes e supressões

As supressões foram introduzidas no [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16).

| Arquivo | Regra | Violações anteriores | Justificativa |
|---|---|---:|---|
| `Mensagem.java` | MemberName, MethodName e ParameterName | 8 | Preservação dos contratos de persistência e comunicação da API. |
| `ConversaRepository.java` | MethodName | 1 | Convenções de consultas derivadas do Spring Data JPA. |
| `MensagemRepository.java` | MethodName | 1 | Convenções de consultas derivadas do Spring Data JPA. |
| `ServicoRepository.java` | MethodName | 1 | Convenções de consultas derivadas do Spring Data JPA. |
| `ServicoDTO.java` | ParameterNumber | 1 | Preservação da estrutura de representação dos dados. |
| `ServicoService.java` | ParameterNumber | 1 | Manutenção da injeção explícita das dependências necessárias. |
| **Total** | | **13** | |

As supressões estão configuradas no arquivo [checkstyle-suppressions.xml](../checkstyle-suppressions.xml).

As exceções foram delimitadas por arquivos ou grupos de arquivos e regras específicas. Entretanto, algumas podem abranger futuras ocorrências das mesmas regras nesses componentes, exigindo atenção durante a manutenção.

As supressões não representam a eliminação estrutural das violações ou dos code smells, mas exceções justificadas às regras adotadas.

### 3.5 Validação final

A validação foi realizada em 01/12/2026.

| Indicador | Resultado |
|---|---|
| Violações iniciais | 34 |
| Violações após as refatorações | 13 |
| Redução obtida pelas refatorações | 61,8% |
| Arquivos contabilizados no relatório HTML | 42 |
| Violações não suprimidas | 0 |
| Avisos no relatório HTML | 0 |
| Checkstyle bloqueante | Ativado |
| Resultado do build | BUILD SUCCESS |

Resultado apresentado pelo Maven:

```text
[INFO] You have 0 Checkstyle violations.
[INFO] BUILD SUCCESS
```

Durante a coleta das evidências, foi necessário remover o cache do Checkstyle antes de gerar novamente o relatório HTML, pois a execução anterior apresentou um relatório sem arquivos contabilizados.

Após a remoção do cache, a análise apresentou os arquivos e confirmou a ausência de violações não suprimidas.

### 3.6 Comandos de execução

Executar a verificação:

```powershell
.\mvnw.cmd checkstyle:check
```

Gerar o relatório HTML sem reutilizar o cache anterior:

```powershell
Remove-Item target/checkstyle-cachefile -ErrorAction SilentlyContinue
.\mvnw.cmd checkstyle:checkstyle
start target/reports/checkstyle.html
```

**Evidências:**

- [Baseline inicial](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado da execução no terminal](evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Configuração das supressões](../checkstyle-suppressions.xml)
- [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)

## 4. Formatação do código

O Spotless, utilizando o google-java-format, foi previsto no diagnóstico inicial, mas não foi adotado.

Aplicá-lo ao fim do projeto reformataria os arquivos Java, gerando um diff amplo sem relação direta com as refatorações estruturais e dificultando a revisão das alterações.

A consistência de estilo ficou a cargo do Checkstyle, responsável pela verificação de nomenclatura, imports, chaves e demais regras configuradas, e do formatador da IDE.

| Ferramenta | Responsabilidade | Situação |
|---|---|---|
| Checkstyle | Verificar a conformidade com os padrões de código. | Implementado e bloqueante |
| Formatador da IDE | Ajustar a apresentação e formatação do código durante o desenvolvimento. | Utilizado |
| Spotless / google-java-format | Automatizar a formatação padronizada dos arquivos Java. | Não adotado |

O projeto não possui uma etapa de formatação automática padronizada integrada ao Maven ou ao CI.

Essa decisão representa uma alteração em relação ao planejamento inicial, registrada para manter a transparência sobre as ferramentas efetivamente utilizadas.

## 5. Testes automatizados e cobertura

Foram utilizados JUnit, Mockito e AssertJ para implementar os testes de caracterização e validar as alterações estruturais.

O H2 foi configurado para permitir a execução do teste de contexto do Spring Boot sem depender de uma instância externa do PostgreSQL.

A biblioteca Jackson foi utilizada para verificar a ausência do campo `senha` na resposta do cadastro, após a correção identificada durante o code review do PR #11.

O JaCoCo foi integrado ao Maven para acompanhar a cobertura de instruções, linhas e branches.

### 5.1 Resultados finais

| Indicador | Baseline | Final |
|---|---:|---:|
| Quantidade de testes | 63 | 80 |
| Cobertura de instruções | 89% | 91% |
| Cobertura de branches | 80% | 86% |
| Cobertura de linhas | Não registrada | 91,0% |

Na execução final, os 80 testes foram concluídos sem falhas, erros ou testes ignorados.

```text
Tests run: 80, Failures: 0, Errors: 0, Skipped: 0
```

A cobertura final superou a meta inicial de aproximadamente 50%.

### 5.2 Execução

Executar os testes e gerar o relatório de cobertura:

```powershell
.\mvnw.cmd clean test jacoco:report
```

Executar a validação completa:

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

Abrir o relatório:

```powershell
start target/site/jacoco/index.html
```

Os detalhes da suíte, da cobertura por pacote, dos testes relacionados às refatorações e das limitações estão disponíveis em [Cobertura de Testes](02-cobertura-de-testes.md).

**Evidências:**

- [Código-fonte dos testes](../src/test/java/)
- [Configuração do H2](../src/test/resources/application-test.properties)
- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Resultado final dos testes](evidencias/07-validacao-final/checkstyle-terminal2.png)
- [PR #11 — Correção da exposição da senha](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

## 6. Hooks do Git e validação de commits

O Husky foi utilizado para integrar verificações de qualidade ao fluxo local de desenvolvimento.

As dependências são gerenciadas pelo npm e instaladas utilizando:

```bash
npm ci
```

O script `prepare` do `package.json` inicializa o Husky.

```json
"scripts": {
    "prepare": "husky"
}
```

### 6.1 Hooks configurados

| Hook | Ferramenta | Finalidade |
|---|---|---|
| `pre-commit` | Checkstyle | Verificar os padrões de código antes do commit. |
| `commit-msg` | Commitlint | Validar a mensagem do commit. |

**Hook pre-commit:**

```bash
./mvnw -q -B checkstyle:check
```

Com a propriedade `checkstyle.fail=true`, violações não suprimidas podem impedir a criação do commit quando o hook estiver instalado e ativo.

**Hook commit-msg:**

```bash
npx --no -- commitlint --edit "$1"
```

O Commitlint utiliza a configuração Conventional Commits:

```javascript
module.exports = {
    extends: ['@commitlint/config-conventional']
};
```

Exemplos de mensagens registradas no projeto:

```text
refactor: extrai constantes textuais do ResumoChatGenerator
fix: remove exposicao da senha na resposta do cadastro
ci: adiciona timeout aos jobs do workflow
docs: corrige referencias e inconsistencias do diagnostico
```

### 6.2 Verificações locais e remotas

| Verificação | Ambiente local | Integração contínua |
|---|---|---|
| Linter | Hook pre-commit | Job build do GitHub Actions |
| Mensagens de commit | Hook commit-msg | Job commitlint do GitHub Actions |

Dessa forma, o linter e a validação de mensagens de commit estão configurados em duas etapas do fluxo de desenvolvimento.

A execução do Checkstyle em modo bloqueante foi validada pelo Maven. A comprovação de rejeição de um commit inválido diretamente pelos hooks pode ser realizada como evidência complementar.

**Configurações e evidências:**

- [package.json](../package.json)
- [package-lock.json](../package-lock.json)
- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração do Commitlint](../commitlint.config.js)
- [Workflow de CI](../.github/workflows/ci.yml)
- [PR #2 — Configuração inicial](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2)

## 7. Integração contínua — GitHub Actions

A integração contínua foi implementada por meio do [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15).

O workflow executa verificações nas Pull Requests direcionadas à main e nos pushes realizados nessa branch.

### 7.1 Ambiente de execução

| Recurso | Configuração |
|---|---|
| Sistema operacional | Ubuntu Latest |
| Java | Java 17 — Eclipse Temurin |
| Node.js | Versão 20 |
| Gerenciamento do build | Maven Wrapper |
| Dependências do Commitlint | npm |
| Banco de dados de testes | H2 |
| Cache de dependências | Maven e npm |

### 7.2 Jobs configurados

| Job | Responsabilidade | Timeout |
|---|---|---:|
| build | Compilação, testes, Checkstyle e geração da cobertura. | 15 minutos |
| commitlint | Validação das mensagens dos commits das Pull Requests. | 5 minutos |

Os limites de duração foram adicionados após uma sugestão não bloqueante durante o code review do PR #15.

O job de build utiliza:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O job commitlint é executado nas Pull Requests e verifica os commits entre a base e o estado atual da branch.

```yaml
- name: Valida mensagens dos commits do PR
  run: npx commitlint --from ${{ github.event.pull_request.base.sha }} --to ${{ github.event.pull_request.head.sha }} --verbose
```

### 7.3 Publicação dos relatórios

O relatório do JaCoCo é disponibilizado como artefato do workflow.

```yaml
- name: Publica relatório de cobertura
  if: always()
  uses: actions/upload-artifact@v4
  with:
    name: jacoco-report
    path: target/site/jacoco/
```

Essa configuração permite disponibilizar o relatório quando ele estiver presente, inclusive após falhas em etapas anteriores.

### 7.4 Fluxo das verificações

```mermaid
flowchart TD
    A[Alteracao no codigo] --> B[Checkstyle no pre-commit]
    B --> C[Commitlint no commit-msg]
    C --> D[Commit e push]
    D --> E[Pull Request]
    E --> F[GitHub Actions]
    F --> G[Build e testes]
    F --> H[Commitlint]
    G --> I[Checkstyle]
    G --> J[Relatorio JaCoCo]
    I --> K[Resultado dos checks]
    J --> K
    H --> K
    K --> L[Code review e aprovacao]
    L --> M[Merge na main]
```

O merge na `main` exige que os checks **Build, testes e Checkstyle** e **Commitlint** estejam aprovados, conforme a regra de proteção da branch ([print da configuração](evidencias/08-configuracoes-repositorio/protecao-main-2.png)).

**Evidências:**

- [PR #15 — Integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Comentário sobre os timeouts](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747814312)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/84cf89f)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Lista de execuções do CI](evidencias/08-configuracoes-repositorio/actions-lista.png)
- [Execução em Pull Request com os dois jobs](evidencias/08-configuracoes-repositorio/actions-pr.png)
- [Execução na main com avisos e artefato](evidencias/08-configuracoes-repositorio/actions-main-avisos.png)

### 7.5 Avisos de descontinuação

As execuções do workflow registram dois avisos, sem impacto no resultado:

| Aviso | Origem | Situação |
|---|---|---|
| Node.js 20 is deprecated | `actions/checkout@v4`, `actions/setup-java@v4`, `actions/upload-artifact@v4` | O GitHub executa as actions em Node.js 24 automaticamente. |
| setup-java v4 is deprecated | `actions/setup-java@v4` | Migração para `actions/setup-java@v5` registrada como melhoria futura. |

A atualização não foi realizada para não alterar o workflow após a validação final.

**Evidência:** [Annotations da execução na main](evidencias/08-configuracoes-repositorio/actions-main-avisos.png)

## 8. Análise complementar — SonarQube Cloud

O SonarQube Cloud foi utilizado como ferramenta complementar de análise estática durante as Pull Requests, auxiliando na identificação de problemas de manutenibilidade, confiabilidade, duplicação e segurança.

Enquanto o Checkstyle verifica as regras configuradas no projeto, o SonarQube fornece análises complementares relacionadas à qualidade do código.

### 8.1 Exemplo de utilização

Durante a unificação dos serviços de mensagens, o SonarQube apresentou apontamentos relacionados ao record `MensagemInput`, que possui um atributo do tipo `byte[]`.

Foram realizadas adaptações nos métodos `equals()`, `hashCode()` e `toString()`, acompanhadas pela inclusão de testes específicos.

| Evidência | Alteração |
|---|---|
| [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação dos serviços de mensagens. |
| [Commit a79c174](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a79c174) | Correção dos apontamentos do SonarQube. |
| [Commit 7522f26](https://github.com/HianRick/pisciclean-backend-cleancode/commit/7522f26) | Inclusão dos testes de MensagemInput. |
| [Commit a29c08d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a29c08d) | Atualização das evidências. |

Os resultados dos Quality Gates são publicados como comentário nas Pull Requests. Nas PRs finais ([#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) a [#21](https://github.com/HianRick/pisciclean-backend-cleancode/pull/21)), todas registraram **Quality Gate passed**. Na PR #21: 0 novos issues e 0 security hotspots.

**Evidência:** [Quality Gate da PR #21](evidencias/08-configuracoes-repositorio/sonar-quality-gate.png)

## 9. Análise de dependências — OWASP Dependency Check

O OWASP Dependency Check está configurado no `pom.xml` por meio do plugin `dependency-check-maven`, na versão 8.4.0.

Sua finalidade é identificar vulnerabilidades conhecidas nas dependências utilizadas pelo projeto.

Entretanto, sua execução foi desabilitada no CI e na validação final por meio do parâmetro:

```text
-Ddependency-check.skip=true
```

**Situação:** ferramenta configurada, mas sem resultados de execução registrados nesta documentação.

Portanto, o sucesso do build não comprova a ausência de vulnerabilidades nas dependências.

## 10. Utilização de inteligência artificial

Ferramentas de inteligência artificial foram utilizadas como apoio à análise, planejamento, refatoração, implementação de testes e elaboração da documentação.

### 10.1 Ferramentas e modelos

| Ferramenta | Desenvolvedor | Modelo | Finalidade |
|---|---|---|---|
| ChatGPT | OpenAI | Modelo padrão da interface web (nov/2026) | Apoio na análise de smells, refatorações, testes, interpretação de erros e documentação. |
| Claude | Anthropic |  Claude Opus 5.5 (via Claude Code) | Apoio no planejamento, configuração das ferramentas, elaboração do CI e conferência final da documentação. |


### 10.2 Atividades realizadas com apoio de IA

| Atividade | Aplicação |
|---|---|
| Diagnóstico | Identificação e classificação de code smells. |
| Planejamento | Seleção das técnicas de refatoração e organização das etapas. |
| Refatoração | Sugestões de alterações estruturais nas classes e métodos. |
| Testes | Elaboração e adaptação dos testes de caracterização. |
| Análise de erros | Interpretação de falhas de compilação e execução. |
| Configuração de ferramentas | Apoio na configuração do H2, Checkstyle, JaCoCo e CI. |
| Code review | Interpretação dos comentários e elaboração das correções. |
| Controle de versão | Apoio na organização das branches e resolução de conflitos. |
| Documentação | Organização das informações, indicadores e evidências. |

### 10.3 Revisão e validação das sugestões

Conforme as orientações do Tópico 15, as sugestões produzidas pelas ferramentas de IA não foram consideradas automaticamente corretas.

O processo de validação envolveu:

1. Conferência das sugestões em relação ao código existente.
2. Avaliação dos impactos nas funcionalidades e dependências.
3. Adaptação das sugestões ao contexto do projeto.
4. Implementação em branches específicas.
5. Execução dos testes automatizados e das ferramentas de qualidade.
6. Revisão por outros integrantes e correção dos apontamentos.
7. Submissão às verificações da integração contínua.

A responsabilidade pela aceitação e integração das alterações permaneceu com os integrantes da equipe.

### 10.4 Limitações e tratamento

| Limitação | Impacto | Tratamento |
|---|---|---|
| Sugestões incompatíveis com o código existente | Possibilidade de erros de compilação. | Conferência das assinaturas e adaptação das sugestões. |
| Alterações nas regras de negócio | Possibilidade de regressões ou ampliação do escopo. | Testes de caracterização e revisão humana. |
| Desconhecimento do ambiente local | Sugestões incompatíveis com as dependências disponíveis. | Análise dos erros reais e arquivos de configuração. |
| Código sujeito a violações de qualidade | Soluções funcionais podem apresentar problemas de manutenibilidade. | Execução do Checkstyle e SonarQube. |
| Refatorações desnecessárias | Aumento da complexidade ou do escopo. | Avaliação dos benefícios antes da implementação. |
| Informações incorretas sobre arquivos e branches | Possibilidade de referências inválidas ou alterações inadequadas. | Conferência da estrutura e do histórico do Git. |

### 10.5 Exemplos práticos de validação

| Caso | Problema identificado | Tratamento | Evidência |
|---|---|---|---|
| MensagemInput | Necessidade de tratamento específico do atributo `byte[]` no record. | Adaptação dos métodos equals, hashCode e toString e inclusão de testes. | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| Ambiente de testes | Dependência do PostgreSQL para carregar o contexto. | Configuração do H2 com perfil específico de testes. | [Configuração do H2](../src/test/resources/application-test.properties) |
| Cadastro de clientes | Exposição da senha no DTO de resposta. | Criação de DTO de saída sem senha e adaptação dos testes. | [Code review do PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882) |
| Relatório do Checkstyle | Relatório inicialmente apresentado sem arquivos contabilizados. | Conferência do XML, remoção do cache e nova geração do relatório. | [Relatório final](evidencias/07-validacao-final/checkstyle-summary.png) |

Esses exemplos demonstram a necessidade de complementar o uso de IA com inspeção do código, testes, ferramentas de qualidade e revisão humana.

## 11. Ferramentas previstas e não adotadas

| Ferramenta | Finalidade prevista | Justificativa para não adoção |
|---|---|---|
| PMD | Análise estática complementar e medição de complexidade ciclomática. | O Checkstyle e o SonarQube Cloud atenderam às necessidades de análise do escopo, evitando a inclusão de outra ferramenta sem necessidade comprovada. |
| Spotless / google-java-format | Formatação automática e padronização dos arquivos Java. | A reformatação global ao final do projeto produziria um diff amplo, dificultando a identificação e revisão das refatorações. |

A complexidade ciclomática foi contemplada pelas regras do Checkstyle, enquanto o JaCoCo disponibilizou indicadores adicionais relacionados à complexidade e à cobertura.

Não foi realizada uma medição independente de complexidade utilizando o PMD.

## 12. Resumo da validação final

A validação final foi realizada em 01/12/2026.

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

| Indicador | Resultado |
|---|---|
| Testes executados | 80 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Cobertura de instruções | 91% |
| Cobertura de linhas | 91,0% |
| Cobertura de branches | 86% |
| Violações do Checkstyle antes das refatorações | 34 |
| Violações após as refatorações | 13 |
| Violações não suprimidas na validação final | 0 |
| Checkstyle bloqueante | Ativado |
| Tempo total do build local | 13,339 segundos |
| Resultado do build | BUILD SUCCESS |

Os resultados demonstram a evolução dos indicadores de qualidade dentro do escopo das refatorações e das verificações realizadas.

Os checks obrigatórios, os Quality Gates do SonarQube Cloud e os modelos de IA utilizados foram conferidos em 01/12/2026 (seções 7.4, 8 e 10.1).

## Evidências

### Arquivos de configuração

- [Configuração Maven](../pom.xml)
- [Checkstyle](../checkstyle.xml)
- [Supressões do Checkstyle](../checkstyle-suppressions.xml)
- [Dependências npm](../package.json)
- [Package lock](../package-lock.json)
- [Commitlint](../commitlint.config.js)
- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração do H2](../src/test/resources/application-test.properties)
- [Maven Wrapper](../.mvn/wrapper/maven-wrapper.properties)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Template de Pull Request](../.github/pull_request_template.md)

### Relatórios das refatorações

| Etapa | Evidência |
|---|---|
| Baseline original | [Relatório inicial do Checkstyle](evidencias/00-baseline-original/baseline-checkstyle.txt) |
| Baseline dos testes | [Medições iniciais](evidencias/01-antes-das-refatoracoes/) |
| Dead Code e Comments | [Relatórios](evidencias/02-dead-code-comments/) |
| Centralização dos mappers | [Relatórios](evidencias/03-centralizacao-mappers/) |
| Unificação dos serviços | [Relatórios](evidencias/04-unificacao-servicos/) |
| Large Class e Message Chains | [Relatórios](evidencias/05-large-class-message-chains/) |
| Primitive Obsession e Inappropriate Intimacy | [Relatórios](evidencias/06-controller-primitive-obsession/) |
| Validação final | [Relatórios finais](evidencias/07-validacao-final/) |

### Evidências finais

- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Resultado do build e dos testes](evidencias/07-validacao-final/checkstyle-terminal2.png)

### Configurações do repositório

- [Proteção da main: PR, aprovações](evidencias/08-configuracoes-repositorio/protecao-main-1.png)
- [Proteção da main: checks obrigatórios e conversas](evidencias/08-configuracoes-repositorio/protecao-main-2.png)
- [Proteção da original: Lock branch](evidencias/08-configuracoes-repositorio/protecao-original.png)
- [Quality Gate do SonarQube Cloud](evidencias/08-configuracoes-repositorio/sonar-quality-gate.png)

### Pull Requests relacionadas às ferramentas

| PR | Alteração |
|---|---|
| [#2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2) | Configuração inicial do Checkstyle, JaCoCo, Commitlint e hooks. |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Correção dos apontamentos do SonarQube e testes de MensagemInput. |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Reorganização dos serviços e extração de constantes. |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Correção da exposição da senha e adaptação dos testes. |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Configuração do CI e inclusão dos timeouts. |
| [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Supressões justificadas do Checkstyle. |
| [#19](https://github.com/HianRick/pisciclean-backend-cleancode/pull/19) | Ativação do Checkstyle bloqueante. |


### Repositório e integração contínua

- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Código-fonte dos testes](../src/test/java/)

### Localização dos relatórios gerados

| Relatório | Localização |
|---|---|
| Checkstyle HTML | `target/reports/checkstyle.html` |
| Checkstyle XML | `target/checkstyle-result.xml` |
| JaCoCo HTML | `target/site/jacoco/index.html` |
| JaCoCo CSV | `target/site/jacoco/jacoco.csv` |
| Testes automatizados | `target/surefire-reports/` |
| Artefato de cobertura do CI | `jacoco-report` |

## Roteiro de 1 minuto

Durante o desenvolvimento, utilizamos ferramentas para acompanhar a qualidade do código e validar as refatorações.

O Checkstyle foi utilizado como linter, permitindo reduzir as violações de 34 para 13. As ocorrências remanescentes receberam supressões justificadas, permitindo ativar o modo bloqueante e obter zero violações não suprimidas.

Utilizamos JUnit, Mockito e AssertJ para os testes, JaCoCo para medir a cobertura e H2 para executar os testes sem depender do PostgreSQL.

Também configuramos o Husky e o Commitlint, integrando as verificações ao fluxo local e ao GitHub Actions.

Na validação final, executamos 80 testes com sucesso e alcançamos 91,0% de cobertura de linhas.

Além disso, utilizamos inteligência artificial como apoio às refatorações, validando suas sugestões por meio da inspeção do código, dos testes, das ferramentas de qualidade e dos code reviews.