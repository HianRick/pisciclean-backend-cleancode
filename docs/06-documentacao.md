# 06 — Documentação do Projeto

## 1. Objetivo

A documentação do backend do Pisciclean foi organizada para facilitar a compreensão, instalação, execução e manutenção do projeto.

Foram registrados os code smells identificados, as refatorações realizadas, as decisões arquiteturais, os testes automatizados, os resultados das ferramentas de qualidade e as limitações conhecidas.

A documentação utiliza Markdown, permitindo seu versionamento juntamente com o código-fonte e sua visualização diretamente no GitHub.

## 2. Organização da documentação

| Documento | Finalidade |
|---|---|
| [README.md](../README.md) | Apresentação do projeto, tecnologias, instalação e execução. |
| [CHANGELOG.md](../CHANGELOG.md) | Histórico das alterações relevantes do projeto. |
| [DIAGNOSTICO.md](../DIAGNOSTICO.md) | Diagnóstico inicial, catálogo de smells e planejamento. |
| [LICENSE](../LICENSE) | Termos de utilização e distribuição do código-fonte. |
| [docs/README.md](README.md) | Índice dos seis blocos da documentação. |
| [01 — Análise de Code Smells](01-analise-de-smells.md) | Identificação dos smells e técnicas de refatoração aplicadas. |
| [02 — Cobertura de Testes](02-cobertura-de-testes.md) | Estratégia de testes, cobertura e resultados. |
| [03 — Ferramentas de Qualidade](03-ferramentas.md) | Ferramentas, configurações e utilização de IA. |
| [04 — Arquitetura e Dependências](04-arquitetura-e-dependencias.md) | Diagramas, responsabilidades e alterações estruturais. |
| [05 — Organização do Repositório](05-repositorio.md) | Branches, commits, Pull Requests e revisões. |
| [06 — Documentação do Projeto](06-documentacao.md) | Instalação, execução, licença e decisões arquiteturais. |

A estrutura contempla os seis blocos de documentação exigidos pela disciplina, acompanhados de um arquivo de índice.

### 2.1 Organização das evidências

| Diretório | Conteúdo |
|---|---|
| [00 — Baseline original](evidencias/00-baseline-original/) | Relatório inicial do Checkstyle. |
| [01 — Antes das refatorações](evidencias/01-antes-das-refatoracoes/) | Indicadores iniciais de qualidade e cobertura. |
| [02 — Dead Code e Comments](evidencias/02-dead-code-comments/) | Evidências da primeira refatoração. |
| [03 — Centralização dos mappers](evidencias/03-centralizacao-mappers/) | Evidências da reorganização das conversões. |
| [04 — Unificação dos serviços](evidencias/04-unificacao-servicos/) | Evidências da centralização das operações de mensagens. |
| [05 — Large Class e Message Chains](evidencias/05-large-class-message-chains/) | Evidências da extração de responsabilidades e encapsulamento. |
| [06 — Controller e Primitive Obsession](evidencias/06-controller-primitive-obsession/) | Evidências do desacoplamento do controller e introdução do enum Role. |
| [07 — Validação final](evidencias/07-validacao-final/) | Resultados finais dos testes, JaCoCo, Checkstyle e build. |

As medições intermediárias foram preservadas como registros históricos, permitindo distinguir os resultados das refatorações estruturais dos ajustes finais das ferramentas de qualidade.

## 3. README.md

O README principal funciona como ponto de entrada para a documentação do projeto.

Seu conteúdo contempla:

- Descrição, objetivos, funcionalidades e integrantes.
- Tecnologias utilizadas e estrutura arquitetural.
- Instruções de instalação, configuração e execução.
- Configuração do banco de dados e principais endpoints.
- Execução dos testes e ferramentas de qualidade.
- Code smells identificados e refatorações realizadas.
- Indicadores de qualidade antes e depois das alterações.
- Organização do repositório e utilização de inteligência artificial.
- Limitações conhecidas, licença e documentação complementar.

A atualização do README e a criação do índice foram realizadas por meio do PR #12. As referências aos seis documentos foram restauradas durante a integração definitiva da documentação pelo PR #17.

**Evidências:**

- [README principal](../README.md)
- [Índice da documentação](README.md)
- [PR #12 — Atualização do README](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12)
- [PR #17 — Integração da documentação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17)

## 4. CHANGELOG.md

O CHANGELOG foi organizado seguindo o padrão Keep a Changelog, permitindo acompanhar as alterações relevantes sem depender exclusivamente do histórico de commits.

| Categoria | Finalidade |
|---|---|
| Added | Inclusão de componentes, testes, ferramentas ou documentos. |
| Changed | Alterações em estruturas e componentes existentes. |
| Deprecated | Recursos cuja remoção está prevista. |
| Removed | Remoção de código ou recursos sem utilização. |
| Fixed | Correções de problemas identificados. |
| Security | Alterações relacionadas à segurança. |

A seção `Unreleased` reúne as alterações ainda não associadas a uma versão publicada.

Foram registradas as refatorações estruturais, os testes automatizados, as configurações das ferramentas, a integração contínua e as correções realizadas durante os code reviews.

Entre as alterações de segurança está a criação do ClienteCadastroOutputDTO, que removeu a senha da resposta da operação de cadastro.

As demais limitações conhecidas não foram apresentadas como problemas corrigidos.

O CHANGELOG resume as alterações relevantes, enquanto o histórico do Git e das Pull Requests apresenta os registros detalhados de implementação, revisão e integração.

**Evidências:**

- [CHANGELOG do projeto](../CHANGELOG.md)
- [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

## 5. Instalação e execução

### 5.1 Pré-requisitos

| Requisito | Finalidade |
|---|---|
| Java JDK 17 | Compilação e execução do backend. |
| Git | Clonagem e controle de versão. |
| PostgreSQL | Banco de dados da aplicação. |
| Node.js e npm | Instalação das ferramentas de desenvolvimento e hooks. |
| Maven Wrapper | Execução do build e gerenciamento das dependências Java. |

O Maven Wrapper está incluído no repositório, dispensando a instalação separada do Maven.

O PostgreSQL é necessário para a execução normal da aplicação, mas não precisa estar ativo durante a execução da suíte de testes da versão refatorada.

### 5.2 Clonagem e seleção da versão

```bash
git clone https://github.com/HianRick/pisciclean-backend-cleancode.git
cd pisciclean-backend-cleancode
```

Para consultar ou executar a versão original:

```bash
git switch original
```

Para utilizar a versão refatorada:

```bash
git switch main
git pull --ff-only origin main
```

A branch original deve ser preservada para fins de comparação, enquanto a main concentra as alterações integradas durante o projeto.

### 5.3 Configuração do banco de dados

Com o PostgreSQL instalado e em execução, crie o banco de dados:

```sql
CREATE DATABASE piscina;
```

Configure as propriedades de conexão no arquivo:

`src/main/resources/application.properties`

Exemplo de configuração local:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/piscina
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

As credenciais devem corresponder ao ambiente local e não devem ser publicadas no repositório.

Essa configuração é destinada ao desenvolvimento local, não representando uma configuração recomendada para produção.

### 5.4 Instalação das ferramentas de qualidade

Na versão refatorada, execute:

```bash
npm ci
```

O comando instala as dependências do Husky e Commitlint e prepara os hooks do Git por meio do script `prepare`.

Os plugins Java utilizados para análise estática e cobertura são gerenciados pelo Maven.

**Configurações:**

- [package.json](../package.json)
- [package-lock.json](../package-lock.json)
- [commitlint.config.js](../commitlint.config.js)
- [Hooks do Git](../.husky/)
- [pom.xml](../pom.xml)

### 5.5 Execução da aplicação

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação também pode ser executada pela classe `BackendPiscinaApplication.java` em uma IDE.

A API estará disponível em:

`http://localhost:8080`

### 5.6 Execução dos testes e ferramentas de qualidade

Na versão refatorada, os testes utilizam Mockito para simular dependências e H2 como banco de dados em memória para o carregamento do contexto Spring.

| Finalidade | Comando no Windows |
|---|---|
| Executar todos os testes | `.\mvnw.cmd clean test` |
| Executar uma classe específica | `.\mvnw.cmd test "-Dtest=ClienteServiceTest"` |
| Gerar cobertura | `.\mvnw.cmd clean test jacoco:report` |
| Executar o Checkstyle | `.\mvnw.cmd checkstyle:check` |
| Gerar relatório HTML do Checkstyle | `.\mvnw.cmd checkstyle:checkstyle` |
| Executar validação completa | `.\mvnw.cmd clean verify "-Ddependency-check.skip=true"` |

No Linux ou macOS, substitua `.\mvnw.cmd` por `./mvnw`.

O Checkstyle está configurado em modo bloqueante, permitindo que violações não suprimidas provoquem falhas nas verificações.

Caso o relatório HTML do Checkstyle seja apresentado sem arquivos contabilizados devido ao reaproveitamento do cache, execute:

```powershell
Remove-Item target/checkstyle-cachefile -ErrorAction SilentlyContinue
.\mvnw.cmd checkstyle:checkstyle
```

### 5.7 Localização dos relatórios

| Relatório | Localização |
|---|---|
| JaCoCo HTML | `target/site/jacoco/index.html` |
| JaCoCo CSV | `target/site/jacoco/jacoco.csv` |
| Checkstyle HTML | `target/reports/checkstyle.html` |
| Checkstyle XML | `target/checkstyle-result.xml` |
| Resultados dos testes | `target/surefire-reports/` |

Para abrir os relatórios no Windows:

```powershell
start target/site/jacoco/index.html
start target/reports/checkstyle.html
```

Os detalhes da configuração e dos resultados estão disponíveis em:

- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)

### 5.8 Execução do aplicativo mobile

O frontend do Pisciclean está disponível em um repositório separado.

[Repositório do frontend](https://github.com/patriciamrs/projeto-psciclean)

Para executar o aplicativo:

```bash
git clone https://github.com/patriciamrs/projeto-psciclean.git
cd projeto-psciclean
npm install
npx expo start
```

A URL utilizada pelo aplicativo para acessar a API deve ser configurada conforme o ambiente.

| Ambiente | Endereço da API |
|---|---|
| Emulador Android | `http://10.0.2.2:8080` |
| Dispositivo físico | `http://IP_DO_COMPUTADOR:8080` |

Para utilizar um dispositivo físico, é necessário configurar o endereço IP da máquina que executa o backend e garantir a comunicação pela rede utilizada.

O backend e o PostgreSQL devem estar em funcionamento para utilizar as funcionalidades que dependem da API.

O frontend não foi contemplado pelas refatorações realizadas neste repositório.

### 5.9 Integração contínua

O GitHub Actions automatiza a compilação, os testes, o Checkstyle, a geração dos relatórios de cobertura e a validação das mensagens de commit.

O comando utilizado no job de build pode ser reproduzido localmente:

Windows:

```powershell
.\mvnw.cmd -B verify "-Ddependency-check.skip=true"
```

Linux ou macOS:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O parâmetro `dependency-check.skip=true` desabilita o OWASP Dependency Check nessa execução.

Portanto, a aprovação do build não comprova a ausência de vulnerabilidades nas dependências.

Os resultados podem ser consultados na aba Actions do GitHub. O relatório JaCoCo é configurado para publicação como artefato `jacoco-report`.

**Evidências:**

- [Workflow de CI](../.github/workflows/ci.yml)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [PR #15 — Integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)

### 5.10 Problemas comuns de execução

| Problema | Orientação |
|---|---|
| Falha de conexão com PostgreSQL | Verificar o serviço, a porta e as credenciais configuradas. |
| Falha no Maven Wrapper | Conferir a instalação e configuração do Java. |
| Hooks do Git não executados | Executar `npm ci` e conferir a inicialização do Husky. |
| Mensagem de commit rejeitada | Ajustar a mensagem conforme Conventional Commits. |
| Falha no Checkstyle | Consultar o relatório e corrigir as violações não suprimidas. |
| Relatório Checkstyle sem arquivos | Remover o cache e gerar novamente o relatório. |
| Aplicativo mobile não acessa a API | Conferir a URL, a rede e a execução do backend. |
| Relatório JaCoCo indisponível | Executar os testes e gerar novamente o relatório. |

Para conferir as versões das ferramentas:

```powershell
java -version
git --version
node --version
npm --version
.\mvnw.cmd --version
```

## 6. Licença do projeto

O Pisciclean utiliza a licença MIT, disponibilizada no arquivo LICENSE presente na raiz do repositório.

Essa licença permissiva permite utilizar, estudar, modificar, reutilizar e distribuir o código-fonte, desde que sejam preservados os avisos de direitos autorais e os termos da licença.

### 6.1 Justificativa da escolha

A licença MIT foi escolhida por ser adequada ao caráter acadêmico do projeto, permitindo que outros estudantes e desenvolvedores consultem, estudem e reutilizem o código com poucas restrições.

Sua adoção favorece a colaboração e a continuidade do desenvolvimento, preservando os avisos de autoria.

A licença não oferece garantias sobre o funcionamento do software nem elimina a necessidade de avaliar suas limitações técnicas e de segurança.

**Evidência:** [Licença MIT do projeto](../LICENSE).

## 7. Registros de decisões arquiteturais — ADRs

Os Architecture Decision Records (ADRs) registram decisões técnicas relevantes, seus contextos, justificativas, benefícios e consequências.

Os registros foram incorporados a este documento para preservar a estrutura dos seis blocos exigidos pela disciplina.

### 7.1 ADR-001 — Utilização do H2 nos testes

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O teste de carregamento do contexto Spring dependia de uma instância ativa do PostgreSQL. |
| Decisão | Adicionar H2 como dependência de teste e configurar um perfil específico. |
| Justificativa | Permitir a execução da suíte sem depender de um banco externo. |
| Benefícios | Independência do ambiente, facilidade de execução e preparação para o CI. |
| Consequências e limitações | O H2 não reproduz integralmente o comportamento do PostgreSQL. Seu uso é restrito aos testes. |

**Evidências:**

- [Configuração Maven](../pom.xml)
- [Configuração do H2](../src/test/resources/application-test.properties)
- [Teste de contexto](../src/test/java/com/example/backend_piscina/BackendPiscinaApplicationTests.java)

### 7.2 ADR-002 — Centralização das conversões nos mappers

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | As conversões dos dados dos clientes eram realizadas manualmente em diferentes classes. |
| Decisão | Centralizar as conversões no ClienteMapper e reutilizá-lo nos demais componentes. |
| Justificativa | Reduzir a duplicação e a quantidade de arquivos afetados por alterações nos DTOs. |
| Benefícios | Consistência, reutilização e facilidade de manutenção. |
| Consequências e limitações | Os mappers passam a possuir dependências explícitas entre componentes, sem ciclos identificados nos relacionamentos analisados. |
| Smells relacionados | CS-04 e CS-05. |

**Evidências:**

- [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8)
- [Código-fonte dos mappers](../src/main/java/com/example/backend_piscina/mappers/)
- [Relatórios](evidencias/03-centralizacao-mappers/)

### 7.3 ADR-003 — Centralização das operações de mensagens

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | ConversaService e MensagemService possuíam operações semelhantes de criação e listagem de mensagens. |
| Decisão | Concentrar essas operações no MensagemService e introduzir o record MensagemInput. |
| Justificativa | Reduzir a duplicação de responsabilidades e organizar os dados de entrada. |
| Benefícios | Maior coesão e centralização das operações de mensagens. |
| Consequências e limitações | Necessidade de adaptar as chamadas e os testes. As diferenças de comportamento entre os endpoints foram preservadas. |
| Smells relacionados | CS-03 e CS-05. |

**Evidências:**

- [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9)
- [MensagemService](../src/main/java/com/example/backend_piscina/services/MensagemService.java)
- [MensagemInput](../src/main/java/com/example/backend_piscina/dtos/MensagemInput.java)
- [Relatórios](evidencias/04-unificacao-servicos/)

### 7.4 ADR-004 — Extração da geração de resumos

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O ServicoService concentrava operações de solicitações, validações e geração de resumos. |
| Decisão | Extrair a geração de resumos para o componente ResumoChatGenerator. |
| Justificativa | Separar uma responsabilidade específica do serviço de solicitações. |
| Benefícios | Maior coesão, legibilidade e possibilidade de testar a geração de resumos isoladamente. |
| Consequências e limitações | Inclusão de uma nova dependência no ServicoService, que passou de cinco para seis dependências injetadas. |
| Smell relacionado | CS-01. |

A alteração melhorou a separação de responsabilidades, mas não eliminou completamente o smell Large Class.

**Evidências:**

- [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)
- [ServicoService](../src/main/java/com/example/backend_piscina/services/ServicoService.java)
- [ServicoServiceTest](../src/test/java/com/example/backend_piscina/services/ServicoServiceTest.java)
- [Relatórios](evidencias/05-large-class-message-chains/)

### 7.5 ADR-005 — Utilização de DTOs e enum Role

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O ClienteController acessava diretamente o repository e utilizava a entidade Cliente nas requisições e respostas. Os papéis eram representados por strings. |
| Decisão | Transferir cadastro e login para o ClienteService, introduzir DTOs específicos e utilizar o enum Role. |
| Justificativa | Reduzir o acoplamento entre a camada web e a persistência e restringir os valores possíveis dos papéis. |
| Benefícios | Separação de responsabilidades, representação explícita dos dados e melhoria da testabilidade. |
| Consequências e limitações | Restrição dos papéis aos valores USER e ADMIN, com USER como padrão quando o papel recebido é nulo. A reestruturação da autenticação e autorização permaneceu fora do escopo. |
| Smells relacionados | CS-02 e CS-08. |

A representação textual dos papéis foi preservada na persistência por meio de `@Enumerated(EnumType.STRING)`.

A possibilidade de informar ADMIN no cadastro permaneceu como limitação conhecida.

**Evidências:**

- [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)
- [ClienteController](../src/main/java/com/example/backend_piscina/controllers/ClienteController.java)
- [ClienteService](../src/main/java/com/example/backend_piscina/services/ClienteService.java)
- [Role](../src/main/java/com/example/backend_piscina/entities/enums/Role.java)

### 7.6 ADR-006 — Separação dos DTOs de entrada e saída do cadastro

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | Durante o code review do PR #11, foi identificado que o DTO retornado no cadastro continha a senha do cliente. |
| Decisão | Criar ClienteCadastroOutputDTO para representar exclusivamente os dados de saída. |
| Justificativa | Evitar a exposição da senha e separar os dados recebidos daqueles retornados pela API. |
| Benefícios | Maior controle sobre os dados retornados e melhor organização dos contratos da API. |
| Consequências e limitações | Alteração intencional da resposta do cadastro e adaptação dos testes. A forma de armazenamento das senhas não foi modificada. |
| Smell relacionado | CS-08. |

A correção foi validada por testes que verificam a ausência do campo senha na representação JSON retornada.

**Evidências:**

- [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)
- [Comentário bloqueante](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4)
- [ClienteCadastroOutputDTO](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroOutputDTO.java)
- [ClienteControllerTest](../src/test/java/com/example/backend_piscina/controllers/ClienteControllerTest.java)

### 7.7 ADR-007 — Encapsulamento da validação de propriedade das conversas

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | Os serviços navegavam pela estrutura interna da entidade Conversa para validar sua propriedade. |
| Decisão | Introduzir o método `pertenceAo` na entidade Conversa. |
| Justificativa | Encapsular os relacionamentos e reduzir o conhecimento dos serviços sobre a estrutura interna das entidades. |
| Benefícios | Melhor encapsulamento, legibilidade e reutilização da lógica de validação. |
| Consequências e limitações | A entidade passa a disponibilizar uma operação específica de verificação. A alteração não substitui uma reestruturação completa da autorização. |
| Smells relacionados | CS-05 e CS-09. |

**Evidências:**

- [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)
- [Conversa](../src/main/java/com/example/backend_piscina/entities/Conversa.java)
- [MensagemService](../src/main/java/com/example/backend_piscina/services/MensagemService.java)
- [ServicoService](../src/main/java/com/example/backend_piscina/services/ServicoService.java)

### 7.8 ADR-008 — Implementação da integração contínua

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | As verificações de qualidade eram executadas principalmente no ambiente local. |
| Decisão | Configurar um workflow de integração contínua com GitHub Actions. |
| Justificativa | Automatizar as verificações das alterações enviadas ao repositório. |
| Benefícios | Consistência das verificações, identificação de regressões e disponibilidade dos relatórios de cobertura. |
| Consequências e limitações | Inclusão dos jobs build e commitlint. A obrigatoriedade dos checks depende das regras de proteção da main. |

Durante o code review, foram configurados limites de duração de 15 minutos para o build e cinco minutos para o commitlint.

**Evidências:**

- [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

### 7.9 ADR-009 — Supressões justificadas e Checkstyle bloqueante

| Campo | Descrição |
|---|---|
| Status | Implementado e validado localmente |
| Contexto | Após as refatorações, permaneceram 13 violações relacionadas à nomenclatura e à quantidade de parâmetros. |
| Decisão | Configurar supressões justificadas por arquivos e regras e ativar o Checkstyle bloqueante. |
| Justificativa | Preservar contratos existentes, convenções do Spring Data JPA e dependências necessárias aos componentes. |
| Benefícios | Possibilidade de bloquear violações não contempladas pelas exceções justificadas. |
| Consequências e limitações | Necessidade de revisar as supressões durante a manutenção, pois algumas abrangem futuras ocorrências das mesmas regras. As supressões não representam correções estruturais. |

As exceções foram configuradas para:

- Nomenclatura da entidade Mensagem.
- Métodos de consulta dos repositories.
- Quantidade de parâmetros do ServicoDTO.
- Quantidade de dependências do ServicoService.

A redução de 34 para 13 violações corresponde às refatorações estruturais.

Após a configuração das supressões, o Checkstyle foi ativado em modo bloqueante, apresentando zero violações não suprimidas na validação final.

**Evidências:**

- [PR #16 — Supressões justificadas](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)
- [Configuração do Checkstyle](../checkstyle.xml)
- [Arquivo de supressões](../checkstyle-suppressions.xml)
- [Configuração Maven](../pom.xml)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)

### 7.10 ADR-010 — Não adoção do Spotless

| Campo | Descrição |
|---|---|
| Status | Decisão adotada |
| Contexto | O Spotless, utilizando google-java-format, havia sido previsto no diagnóstico inicial. |
| Decisão | Não integrar o Spotless ao projeto nesta etapa. |
| Justificativa | A reformatação global ao final do projeto produziria um diff amplo sem relação direta com as refatorações, dificultando a revisão das alterações. |
| Benefícios | Preservação do foco das Pull Requests e da rastreabilidade das modificações estruturais. |
| Consequências e limitações | A consistência de estilo ficou a cargo do Checkstyle e do formatador da IDE. Não foi implementada uma etapa automatizada de formatação integrada ao Maven ou ao CI. |

A decisão representa uma alteração em relação ao planejamento inicial e foi registrada para manter a transparência sobre as ferramentas efetivamente utilizadas.

**Evidências:**

- [Ferramentas de Qualidade](03-ferramentas.md)
- [Configuração Maven](../pom.xml)
- [Configuração do Checkstyle](../checkstyle.xml)
- [Diagnóstico](../DIAGNOSTICO.md)

## 8. Manutenção e integração da documentação

A documentação foi versionada juntamente com o código-fonte, permitindo que suas alterações fossem submetidas à revisão por Pull Requests.

A elaboração inicial dos seis documentos ocorreu na branch `docs/012-documentacao-final`.

O PR #14 foi direcionado à branch de refatoração do ClienteController, em vez da main. Para corrigir a situação, os documentos foram recuperados na branch `docs/014-integra-documentacao-final` e integrados corretamente por meio do PR #17.

Posteriormente, foram realizadas atualizações complementares para consolidar as evidências do repositório e os resultados finais de qualidade.

Os detalhes desse processo estão disponíveis em [Organização do Repositório](05-repositorio.md).

### 8.1 Critérios de manutenção

| Alteração realizada | Documento a atualizar |
|---|---|
| Instalação e execução | README e documentação do projeto. |
| Inclusão de refatorações | Análise de Code Smells, Arquitetura e Changelog. |
| Alterações nos testes | Cobertura de Testes e Changelog. |
| Configuração de ferramentas | Ferramentas de Qualidade e documentação do projeto. |
| Decisão arquitetural | Arquitetura e Dependências e ADR correspondente. |
| Alteração nas regras do repositório | Organização do Repositório. |
| Correção de segurança | Changelog, diagnóstico e documentos relacionados. |

### 8.2 Validação das referências

Durante as atualizações, devem ser conferidos os caminhos dos documentos, arquivos de configuração, código-fonte, evidências, Pull Requests e comentários de code review.

Para identificar problemas de formatação nas alterações:

```powershell
git diff --check
```

Para verificar o estado dos arquivos:

```powershell
git status
```

Para consultar a documentação integrada à main:

```powershell
git ls-tree -r --name-only origin/main -- docs
```

Esses comandos complementam a revisão manual das referências e dos arquivos Markdown.

## 9. Indicadores finais de qualidade

A validação final foi realizada em 01/12/2026 utilizando:

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

| Indicador | Baseline | Final |
|---|---:|---:|
| Quantidade de testes | 63 | 80 |
| Cobertura de instruções | 89% | 91% |
| Cobertura de linhas | Não registrada | 91,0% |
| Cobertura de branches | 80% | 86% |
| Violações do Checkstyle antes das supressões | 34 | 13 |

### 9.1 Resultados da validação definitiva

| Indicador | Resultado |
|---|---|
| Testes executados | 80 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Cobertura de instruções | 91% |
| Cobertura de linhas | 91,0% |
| Cobertura de branches | 86% |
| Redução de violações pelas refatorações | 61,8% |
| Violações não suprimidas do Checkstyle | 0 |
| Checkstyle bloqueante | Ativado |
| Spotless | Não adotado |
| Tempo do build local | 13,339 segundos |
| Resultado | BUILD SUCCESS |

As 13 violações remanescentes receberam supressões justificadas. Portanto, o resultado final de zero violações não suprimidas não representa a eliminação estrutural de todas as violações inicialmente identificadas.

O OWASP Dependency Check foi ignorado durante essa execução.

Os resultados históricos das refatorações foram preservados nos respectivos diretórios de evidências.

**Evidências:**

- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado final dos testes e build](evidencias/07-validacao-final/checkstyle-terminal2.png)

## 10. Limitações conhecidas

O trabalho foi direcionado à identificação e ao tratamento de code smells e à melhoria dos mecanismos de qualidade do backend.

Algumas limitações funcionais e de segurança permaneceram fora do escopo.

| Característica | Situação |
|---|---|
| Armazenamento da senha em texto puro durante o cadastro | Fora do escopo das refatorações. |
| Exposição da senha na resposta do cadastro | Corrigida durante o code review do PR #11. |
| Inconsistências na autenticação | Fora do escopo. |
| Inversão de informações na resposta de login | Comportamento existente preservado. |
| Possibilidade de informar ADMIN durante o cadastro | Limitação conhecida preservada. |
| Ausência de exclusão efetiva do cliente | Comportamento existente preservado. |
| Configuração de segurança com rotas liberadas | Reestruturação da autorização fora do escopo. |
| Diferenças de comportamento entre os endpoints de mensagens | Preservadas para evitar alterações funcionais não planejadas. |
| Ausência de testes específicos de integração com PostgreSQL | Priorização dos testes unitários e de contexto com H2. |
| Cobertura parcial dos controllers | Priorização das regras de negócio e dos componentes refatorados. |
| Large Class no ServicoService | Parcialmente tratado. |
| Formatação automática padronizada no CI | Spotless não adotado. |
| Análise de vulnerabilidades das dependências | Dependency Check configurado, mas sem execução comprovada. |
| Frontend mobile | Fora do escopo das refatorações. |

A correção da exposição da senha na resposta do cadastro não representa a solução de todos os problemas relacionados à segurança das credenciais.

Da mesma forma, a melhoria dos indicadores de qualidade e cobertura não garante a ausência de defeitos funcionais.

As limitações devem ser consideradas antes de uma eventual utilização da aplicação em produção.

**Documentação complementar:**

- [Diagnóstico](../DIAGNOSTICO.md)
- [Changelog](../CHANGELOG.md)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)

## 11. Atendimento aos requisitos de documentação

| Requisito | Situação |
|---|---|
| README com descrição do projeto e integrantes | Implementado |
| Instruções de instalação e execução | Documentadas |
| Tecnologias e arquitetura | Documentadas |
| Catálogo de code smells | Documentado no bloco 01 |
| Exemplos antes e depois | Documentados no bloco 01 |
| Técnicas de refatoração | Documentadas no bloco 01 |
| Estratégia de testes e cobertura | Documentada no bloco 02 |
| Ferramentas de qualidade | Documentadas no bloco 03 |
| Utilização de IA e limitações | Documentadas no bloco 03 |
| Arquitetura e dependências | Documentadas no bloco 04 |
| Organização do repositório e code reviews | Documentadas no bloco 05 |
| Histórico de alterações | Registrado no Git e Changelog |
| CHANGELOG seguindo Keep a Changelog | Elaborado |
| Licença e justificativa | MIT |
| Registros de decisões arquiteturais | Dez ADRs documentados |
| Seis documentos e índice | Implementados |
| Evidências das refatorações | Organizadas por etapa |
| Indicadores finais de qualidade | Validação local e CI registrado (413/454 linhas, 91,0%) |
| Checkstyle bloqueante | Ativado |
| Spotless | Não adotado, com justificativa |
| Integração dos seis documentos à main | Realizada pelo PR #17 |
| Conferência administrativa das proteções | Confirmada ([05 §8](05-repositorio.md#8-proteção-das-branches)) |
| Conferência formal das discussões | Confirmada |
| Consolidação das execuções do CI e Quality Gates | Confirmadas ([03 §7.4 e §8](03-ferramentas.md)) |
| Atualização das métricas de autoria e revisão | Levantamento histórico registrado; PRs posteriores a complementar |

A documentação reúne os registros técnicos e organizacionais do projeto, preservando os resultados efetivamente obtidos. A atualização das métricas de autoria e revisão após as últimas PRs está registrada no [bloco 05](05-repositorio.md).

## Evidências

### Documentação

- [README principal](../README.md)
- [CHANGELOG](../CHANGELOG.md)
- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Índice da documentação](README.md)
- [Licença MIT](../LICENSE)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Arquitetura e Dependências](04-arquitetura-e-dependencias.md)
- [Organização do Repositório](05-repositorio.md)

### Configurações e código-fonte

- [Configuração Maven](../pom.xml)
- [Checkstyle](../checkstyle.xml)
- [Supressões do Checkstyle](../checkstyle-suppressions.xml)
- [Configuração da aplicação](../src/main/resources/application.properties)
- [Configuração do H2](../src/test/resources/application-test.properties)
- [Dependências npm](../package.json)
- [Configuração do Commitlint](../commitlint.config.js)
- [Hooks do Git](../.husky/)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Template de Pull Request](../.github/pull_request_template.md)
- [Código-fonte](../src/main/java/)
- [Testes automatizados](../src/test/java/)

### Pull Requests

| PR | Alteração |
|---|---|
| [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Remoção de código morto e comentários. |
| [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Centralização dos mappers. |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação das operações de mensagens. |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Reorganização das responsabilidades dos serviços. |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Desacoplamento do controller, enum Role e separação dos DTOs. |
| [#12](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12) | Atualização do README e índice. |
| [#13](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13) | Atualização do diagnóstico. |
| [#14](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14) | Elaboração inicial dos seis documentos. |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Integração contínua. |
| [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Supressões justificadas do Checkstyle. |
| [#17](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17) | Integração definitiva da documentação. |

### Relatórios finais

- [Baseline original do Checkstyle](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Evidências das etapas de refatoração](evidencias/)
- [Evidências da validação final](evidencias/07-validacao-final/)
- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Resultado final dos testes e build](evidencias/07-validacao-final/checkstyle-terminal2.png)

### Histórico do desenvolvimento

- [Repositório do projeto](https://github.com/HianRick/pisciclean-backend-cleancode)
- [Versão original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Versão refatorada](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

### Referências

- [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)
- [Conventional Commits](https://www.conventionalcommits.org/pt-br/v1.0.0/)
- [Architecture Decision Records](https://adr.github.io/)
- [Licença MIT](../LICENSE)

## Roteiro de 1 minuto

A documentação do projeto foi organizada para facilitar a compreensão, instalação, execução e manutenção do backend do Pisciclean.

Atualizamos o README com informações sobre o sistema, suas funcionalidades, tecnologias e instruções de execução.

Também organizamos o CHANGELOG seguindo o padrão Keep a Changelog, registrando as alterações realizadas durante as refatorações.

A documentação foi dividida em seis arquivos, conforme os blocos exigidos pela disciplina, acompanhados de um índice e links para as evidências.

O projeto utiliza a licença MIT, que permite o estudo, a modificação e a reutilização do código.

Como complemento, registramos dez decisões técnicas por meio de ADRs, incluindo a utilização do H2, a centralização das responsabilidades, a integração contínua e as decisões relacionadas às ferramentas de qualidade.

Por fim, documentamos os resultados finais, as justificativas das alterações e as limitações que permaneceram fora do escopo.