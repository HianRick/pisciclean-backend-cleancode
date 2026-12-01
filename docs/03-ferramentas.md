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

## 2. Ferramentas utilizadas

| Ferramenta | Versão | Finalidade | Arquivo de configuração | Evidência |
|---|---|---|---|---|
| Checkstyle | 9.3 | Análise estática e verificação de padrões de código. | [checkstyle.xml](../checkstyle.xml) | [Baseline](../baseline-checkstyle.txt) |
| Maven Checkstyle Plugin | 3.6.0 | Integração do Checkstyle ao Maven. | [pom.xml](../pom.xml) | [Relatórios](evidencias/) |
| JaCoCo | 0.8.12 | Medição da cobertura de código. | [pom.xml](../pom.xml) | [Relatórios de cobertura](evidencias/) |
| JUnit | 5 | Criação e execução de testes automatizados. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| Mockito | Gerenciada pelo Spring Boot | Simulação de dependências nos testes unitários. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| AssertJ | Gerenciada pelo Spring Boot | Validação dos resultados dos testes. | [pom.xml](../pom.xml) | [Testes](../src/test/java/) |
| H2 | Gerenciada pelo Spring Boot | Banco de dados em memória para testes. | [application-test.properties](../src/test/resources/application-test.properties) | BackendPiscinaApplicationTests |
| Husky | 9.1.7 | Gerenciamento dos hooks do Git. | [.husky/](../.husky/) | Hooks pre-commit e commit-msg |
| Commitlint | 19.8.1 | Validação das mensagens de commit. | [commitlint.config.js](../commitlint.config.js) | Histórico de commits |
| Maven | 3.9.11 | Gerenciamento de dependências e execução do build. | [pom.xml](../pom.xml) | Maven Wrapper |
| SonarQube Cloud | Serviço em nuvem | Análise estática e verificação de qualidade nas PRs. | Integração com GitHub | Checks das Pull Requests |
| OWASP Dependency Check | 8.4.0 | Identificação de vulnerabilidades em dependências. | [pom.xml](../pom.xml) | Plugin configurado |
| GitHub Actions | Pendente | Automatização das verificações de qualidade. | A definir | Pendente |
| Spotless | Pendente | Padronização automática da formatação do código. | A definir | Pendente |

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

Na etapa de finalização, serão avaliadas supressões específicas
e justificadas para as violações remanescentes, permitindo
ativar a falha obrigatória em caso de violações não suprimidas.

**Situação:** fechamento do Checkstyle pendente.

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

A decisão sobre as supressões será documentada após
a revisão final das regras de qualidade.

As supressões não representam a correção das violações,
mas exceções justificadas ao conjunto de regras adotado.

[Evidências do Checkstyle](evidencias/)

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

**Situação:** configuração pendente.

Após a implementação, serão registrados nesta seção:

- Versão da ferramenta.
- Arquivo de configuração.
- Comandos de formatação e verificação.
- Integração com os mecanismos de qualidade.
- Evidências de execução.

## 5. Testes automatizados

Foram utilizadas as ferramentas JUnit 5, Mockito e AssertJ
para implementar a suíte de testes automatizados.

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

### 5.5 Execução dos testes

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

[Relatórios do JaCoCo](evidencias/)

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

Após o fechamento do Checkstyle, o hook deverá impedir
commits que apresentem violações não suprimidas.

### 7.3 Hook commit-msg

O hook `commit-msg` verifica se a mensagem do commit
segue o padrão Conventional Commits.

Arquivo: [.husky/commit-msg](../.husky/commit-msg).

```bash
npx --no -- commitlint --edit "$1"
```

Esse hook permite validar a mensagem antes que o commit
seja efetivamente registrado.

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
docs: atualiza diagnostico e registra baseline de qualidade
docs: documenta analise e refatoracao dos code smells
docs: documenta testes automatizados e cobertura de codigo
```

A validação local já está configurada por meio do hook
`commit-msg`. A validação no CI será integrada ao workflow
do GitHub Actions.

[Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

## 9. Integração contínua — GitHub Actions

A integração contínua foi prevista para automatizar as
verificações de qualidade do código no repositório.

O workflow deverá executar:

| Verificação | Finalidade |
|---|---|
| Build | Verificar a compilação da aplicação. |
| Testes automatizados | Identificar regressões nos comportamentos testados. |
| Checkstyle | Verificar as regras de qualidade do código. |
| JaCoCo | Gerar relatórios de cobertura. |
| Commitlint | Validar as mensagens de commit. |

A utilização do H2 no ambiente de testes permite executar
a suíte atual sem depender de uma instância externa
do PostgreSQL.

Após a integração do workflow à branch `main`, será
configurada a obrigatoriedade do check de qualidade
nas regras de proteção da branch.

### 9.1 Etapas de integração do linter

| Etapa | Mecanismo | Situação |
|---|---|---|
| Desenvolvimento local | Hook pre-commit | Configurado |
| Integração contínua | GitHub Actions | Pendente |

### 9.2 Etapas de validação dos commits

| Etapa | Mecanismo | Situação |
|---|---|---|
| Desenvolvimento local | Hook commit-msg | Configurado |
| Integração contínua | GitHub Actions | Pendente |

**Situação:** implementação e validação do CI pendentes.

Após sua configuração, serão adicionados o link para
o arquivo do workflow, as evidências das execuções
e a configuração do check obrigatório.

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

### 10.2 Quality Gates

Os Quality Gates estabelecem condições utilizadas para
avaliar a qualidade do código analisado.

Os resultados podem ser consultados na aba Checks
das Pull Requests do GitHub.

A confirmação dos resultados finais dos Quality Gates
de todas as Pull Requests será realizada antes
da entrega do projeto.

**Evidências:**

- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Testes automatizados](../src/test/java/)

## 11. Análise de dependências — OWASP Dependency Check

O OWASP Dependency Check está configurado no `pom.xml`
por meio do plugin `dependency-check-maven`.

Sua finalidade é identificar vulnerabilidades conhecidas
nas dependências utilizadas pelo projeto.

A ferramenta complementa as verificações de qualidade
do código-fonte, direcionando a análise para as bibliotecas
e dependências externas.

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
| Configuração de ferramentas | Apoio na configuração do H2, Checkstyle, JaCoCo e planejamento do CI. |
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

Um exemplo ocorreu durante a implementação do objeto
`MensagemInput`, em que a utilização de um array dentro
de um record exigiu ajustes adicionais após a análise
do SonarQube.

Outro exemplo foi a necessidade de configurar o H2 após
identificar que o teste de carregamento do contexto
dependia de uma instância ativa do PostgreSQL.

Esses casos demonstram a necessidade de verificar
as sugestões de IA por meio do código-fonte, dos testes
e das ferramentas de qualidade.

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

### Relatórios

- [Baseline do Checkstyle](../baseline-checkstyle.txt)
- [Medições iniciais](evidencias/01-antes-das-refatoracoes/)
- [Dead Code e Comments](evidencias/02-dead-code-comments/)
- [Centralização dos mappers](evidencias/03-centralizacao-mappers/)
- [Unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Large Class e Message Chains](evidencias/05-large-class-message-chains/)
- [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/)

### Repositório

- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Código-fonte dos testes](../src/test/java/)

### Comandos de validação

```powershell
npm ci
.\mvnw.cmd clean test jacoco:report checkstyle:check
.\mvnw.cmd checkstyle:checkstyle
```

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

O SonarQube Cloud foi utilizado como ferramenta complementar
de análise das Pull Requests.

Além disso, utilizamos inteligência artificial como apoio
às refatorações, revisando as sugestões por meio da análise
do código, execução dos testes e ferramentas de qualidade.

Durante a apresentação, serão demonstrados os arquivos de
configuração, os relatórios de qualidade e os mecanismos
de verificação do repositório.