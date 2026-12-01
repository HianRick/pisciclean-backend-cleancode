# 06 — Documentação do Projeto

## 1. Objetivo da documentação

A documentação do backend do Pisciclean foi organizada
com o objetivo de facilitar a compreensão, instalação,
execução e manutenção do projeto.

Além da apresentação das funcionalidades e tecnologias
utilizadas, foram documentadas as etapas de refatoração,
as decisões arquiteturais, os testes automatizados
e os resultados das ferramentas de qualidade.

A documentação foi elaborada utilizando Markdown,
permitindo seu versionamento juntamente com o código-fonte
e sua visualização diretamente no GitHub.

## 2. Organização da documentação

| Documento | Finalidade |
|---|---|
| [README.md](../README.md) | Apresentação do projeto, tecnologias, arquitetura, instalação e execução. |
| [CHANGELOG.md](../CHANGELOG.md) | Histórico das alterações realizadas no projeto. |
| [DIAGNOSTICO.md](../DIAGNOSTICO.md) | Diagnóstico inicial, catálogo de smells e planejamento das refatorações. |
| [LICENSE](../LICENSE) | Termos de utilização e distribuição do código-fonte. |
| [docs/README.md](README.md) | Índice dos seis blocos da documentação. |
| [01 — Análise de Smells](01-analise-de-smells.md) | Identificação dos smells e técnicas de refatoração aplicadas. |
| [02 — Cobertura de Testes](02-cobertura-de-testes.md) | Estratégia de testes, cobertura e resultados. |
| [03 — Ferramentas](03-ferramentas.md) | Ferramentas de qualidade, configurações e utilização de IA. |
| [04 — Arquitetura e Dependências](04-arquitetura-e-dependencias.md) | Diagramas, responsabilidades e mudanças estruturais. |
| [05 — Repositório](05-repositorio.md) | Organização das branches, commits, PRs e revisões. |
| [06 — Documentação](06-documentacao.md) | Instalação, execução, licença e decisões arquiteturais. |
| [Evidências](evidencias/) | Registros das medições e validações realizadas. |

## 3. README.md

O README principal foi atualizado para apresentar
as informações necessárias à compreensão e execução
do projeto.

Seu conteúdo contempla:

- Descrição e objetivos do software.
- Identificação dos integrantes.
- Principais funcionalidades.
- Tecnologias utilizadas.
- Arquitetura e estrutura de diretórios.
- Instruções de instalação e execução.
- Configuração do banco de dados.
- Principais endpoints da API.
- Execução dos testes automatizados.
- Utilização das ferramentas de qualidade.
- Code smells identificados.
- Refatorações realizadas.
- Comparação dos indicadores de qualidade.
- Organização do repositório.
- Utilização de inteligência artificial.
- Limitações e escopo do projeto.
- Links para a documentação complementar.
- Informações sobre a licença.

A atualização permite que novos desenvolvedores
compreendam o propósito do sistema e encontrem
as orientações necessárias para sua utilização.

[Consultar README principal](../README.md)

## 4. CHANGELOG.md

O CHANGELOG foi organizado seguindo as orientações
do padrão Keep a Changelog.

Seu objetivo é registrar as alterações relevantes
do projeto, permitindo acompanhar sua evolução
sem depender exclusivamente da leitura do histórico
de commits.

As alterações são agrupadas nas seguintes categorias:

| Categoria | Finalidade |
|---|---|
| Added | Novos componentes, testes, ferramentas ou documentos. |
| Changed | Alterações em estruturas e componentes existentes. |
| Deprecated | Recursos que serão removidos futuramente. |
| Removed | Remoção de código ou recursos sem utilização. |
| Fixed | Correções de problemas identificados. |
| Security | Alterações relacionadas à segurança. |

A seção `Unreleased` reúne as alterações realizadas
durante o desenvolvimento que ainda não foram
associadas a uma versão publicada.

As refatorações foram registradas com informações
sobre os componentes modificados, os smells tratados
e os impactos relevantes.

As limitações conhecidas que permaneceram fora do
escopo não foram apresentadas como defeitos corrigidos.

Referências:

- [CHANGELOG do projeto](../CHANGELOG.md)
- [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)

## 5. Instruções de instalação e execução

### 5.1 Pré-requisitos

Para executar a aplicação localmente, são necessários:

| Requisito | Finalidade |
|---|---|
| Java JDK 17 | Compilação e execução do backend. |
| Git | Clonagem e controle de versão. |
| PostgreSQL | Banco de dados da aplicação. |
| Node.js e npm | Instalação das ferramentas de desenvolvimento e hooks. |
| Maven Wrapper | Execução do build e gerenciamento das dependências Java. |

O Maven Wrapper está incluído no repositório,
dispensando a instalação separada do Maven.

### 5.2 Clonagem do repositório

```bash
git clone https://github.com/HianRick/pisciclean-backend-cleancode.git
cd pisciclean-backend-cleancode
```

### 5.3 Seleção da versão

Para utilizar a versão original:

```bash
git switch original
```

Para utilizar a versão refatorada, após a integração
das alterações:

```bash
git switch main
```

### 5.4 Configuração do banco de dados

Com o PostgreSQL instalado e em execução,
crie o banco de dados utilizado pela aplicação.

```sql
CREATE DATABASE piscina;
```

Configure as propriedades de conexão no arquivo:

`src/main/resources/application.properties`

Exemplo de configuração:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/piscina
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

As credenciais devem corresponder à configuração
do PostgreSQL no ambiente local.

Credenciais pessoais não devem ser publicadas
no repositório.

### 5.5 Instalação das ferramentas de qualidade

Na versão refatorada, execute:

```bash
npm ci
```

Esse comando instala as dependências utilizadas
pelo Husky e pelo Commitlint, além de preparar
os hooks do Git.

### 5.6 Execução da aplicação

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação também pode ser executada diretamente
pela classe `BackendPiscinaApplication.java`
em uma IDE.

A API estará disponível em:

http://localhost:8080

### 5.7 Execução dos testes automatizados

Na versão refatorada, os testes utilizam Mockito
para simular dependências e H2 como banco de dados
em memória para o carregamento do contexto Spring.

Dessa forma, não é necessário manter o PostgreSQL
ativo durante a execução da suíte atual de testes.

No Windows:

```powershell
.\mvnw.cmd clean test
```

No Linux ou macOS:

```bash
./mvnw clean test
```

### 5.8 Execução das verificações de qualidade

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

Para gerar o relatório HTML do Checkstyle:

```powershell
.\mvnw.cmd checkstyle:checkstyle
```

Os relatórios podem ser consultados nos seguintes
diretórios:

| Relatório | Localização |
|---|---|
| JaCoCo | `target/site/jacoco/index.html` |
| Checkstyle | `target/reports/checkstyle.html` |
| Resultados dos testes | `target/surefire-reports/` |

### 5.9 Execução do aplicativo mobile

O frontend do Pisciclean está disponível em um
repositório separado.

[Repositório do frontend](https://github.com/patriciamrs/projeto-psciclean)

Para executar o aplicativo:

```bash
git clone https://github.com/patriciamrs/projeto-psciclean.git
cd projeto-psciclean
npm install
npx expo start
```

A URL utilizada pelo aplicativo para acessar a API
deve ser configurada conforme o ambiente de execução.

O backend e o PostgreSQL devem estar em funcionamento
para utilizar as funcionalidades que dependem da API.

## 6. Licença do projeto

O Pisciclean utiliza a licença MIT, disponibilizada
no arquivo LICENSE presente na raiz do repositório.

A licença MIT é uma licença permissiva que permite:

- Utilizar o código-fonte.
- Estudar seu funcionamento.
- Realizar modificações.
- Distribuir cópias.
- Utilizar o código em outros projetos.

A utilização e distribuição devem preservar os
avisos de direitos autorais e os termos da licença.

### 6.1 Justificativa da escolha

A licença MIT é adequada ao caráter acadêmico
do projeto por permitir que outros estudantes
e desenvolvedores consultem, estudem e reutilizem
o código com poucas restrições.

Sua adoção também favorece a colaboração e a
continuidade do desenvolvimento, preservando
os avisos de autoria presentes no projeto.

A licença não oferece garantias sobre o funcionamento
do software nem elimina a necessidade de avaliar
suas limitações técnicas e de segurança.

[Consultar licença MIT do projeto](../LICENSE)

## 7. Registros de decisões arquiteturais — ADRs

Os Architecture Decision Records (ADRs) registram
decisões técnicas relevantes, seus contextos,
justificativas e consequências.

Para preservar a estrutura de documentação exigida
pela disciplina, os registros foram incorporados
a este documento.

### 7.1 ADR-001 — Utilização do H2 nos testes

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O teste de carregamento do contexto Spring dependia de uma instância ativa do PostgreSQL. |
| Decisão | Adicionar H2 como dependência de teste e configurar um perfil específico para sua utilização. |
| Justificativa | Permitir a execução dos testes sem depender da instalação e configuração de um banco externo. |
| Benefícios | Maior independência do ambiente, facilidade de execução e preparação para o CI. |
| Limitações | O H2 não reproduz integralmente o comportamento do PostgreSQL. |

**Evidências:**

- [Dependências Maven](../pom.xml)
- [Configuração do ambiente de testes](../src/test/resources/application-test.properties)
- [Teste de contexto](../src/test/java/com/example/backend_piscina/BackendPiscinaApplicationTests.java)

### 7.2 ADR-002 — Centralização das conversões nos mappers

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | A conversão das informações dos clientes era realizada manualmente em diferentes classes. |
| Decisão | Centralizar as conversões no ClienteMapper e reutilizá-lo nos demais componentes. |
| Justificativa | Reduzir a duplicação e a quantidade de arquivos afetados por alterações nos DTOs. |
| Benefícios | Maior consistência, facilidade de manutenção e reutilização de código. |
| Consequências | Os mappers passam a possuir dependências explícitas entre componentes responsáveis pelas conversões. |

**Smells relacionados:** CS-04 e CS-05.

**Evidências:**

- [ClienteMapper](../src/main/java/com/example/backend_piscina/mappers/ClienteMapper.java)
- [ConversaMapper](../src/main/java/com/example/backend_piscina/mappers/ConversaMapper.java)
- [ServicoMapper](../src/main/java/com/example/backend_piscina/mappers/ServicoMapper.java)
- [Evidências da refatoração](evidencias/03-centralizacao-mappers/)

### 7.3 ADR-003 — Centralização das operações de mensagens

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | ConversaService e MensagemService possuíam operações semelhantes de criação e listagem de mensagens. |
| Decisão | Concentrar essas operações no MensagemService e introduzir o objeto MensagemInput. |
| Justificativa | Reduzir a duplicação de responsabilidades e organizar as diferentes formas de entrada das mensagens. |
| Benefícios | Maior coesão dos serviços e centralização das operações relacionadas às mensagens. |
| Limitações | As diferenças de comportamento entre os endpoints foram preservadas para evitar alterações funcionais fora do escopo. |

**Smell relacionado:** CS-03.

**Evidências:**

- [MensagemService](../src/main/java/com/example/backend_piscina/services/MensagemService.java)
- [ConversaService](../src/main/java/com/example/backend_piscina/services/ConversaService.java)
- [MensagemInput](../src/main/java/com/example/backend_piscina/dtos/MensagemInput.java)
- [Evidências da refatoração](evidencias/04-unificacao-servicos/)

### 7.4 ADR-004 — Extração da geração de resumos

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O ServicoService concentrava operações de solicitações, validações e geração de resumos das conversas. |
| Decisão | Extrair a geração de resumos para o componente ResumoChatGenerator. |
| Justificativa | Separar uma responsabilidade específica da classe responsável pelas solicitações. |
| Benefícios | Maior coesão e possibilidade de testar a geração de resumos isoladamente. |
| Consequências | Inclusão de uma nova dependência no ServicoService e criação de um componente especializado. |

**Smell relacionado:** CS-01.

**Evidências:**

- [ServicoService](../src/main/java/com/example/backend_piscina/services/ServicoService.java)
- [ServicoServiceTest](../src/test/java/com/example/backend_piscina/services/ServicoServiceTest.java)
- [Evidências da refatoração](evidencias/05-large-class-message-chains/)

### 7.5 ADR-005 — Utilização de DTOs e enum Role

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O ClienteController acessava diretamente o repository e utilizava a entidade Cliente nas requisições e respostas. Os papéis eram representados por strings. |
| Decisão | Transferir cadastro e login para o ClienteService, introduzir DTOs específicos e utilizar o enum Role. |
| Justificativa | Reduzir o acoplamento entre a camada web e a persistência e restringir os valores possíveis dos papéis. |
| Benefícios | Separação de responsabilidades, representação explícita dos dados e maior testabilidade. |
| Consequências | Papéis inválidos deixam de ser aceitos, e o papel nulo no DTO de cadastro passa a assumir USER. |
| Limitações | Os defeitos de autenticação e autorização existentes permanecem fora do escopo. |

**Smells relacionados:** CS-02 e CS-08.

**Evidências:**

- [ClienteController](../src/main/java/com/example/backend_piscina/controllers/ClienteController.java)
- [ClienteService](../src/main/java/com/example/backend_piscina/services/ClienteService.java)
- [ClienteCadastroDTO](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroDTO.java)
- [Role](../src/main/java/com/example/backend_piscina/entities/enums/Role.java)
- [Evidências da refatoração](evidencias/06-controller-primitive-obsession/)

## 8. Manutenção da documentação

A documentação deve acompanhar a evolução do projeto,
sendo atualizada quando ocorrerem alterações relevantes
no código, nas ferramentas ou na estrutura do sistema.

Os documentos foram organizados em Markdown para
permitir que suas alterações sejam versionadas
e revisadas por meio de Pull Requests.

As informações sobre testes, cobertura e qualidade
devem corresponder aos resultados efetivamente obtidos,
evitando a apresentação de indicadores sem evidências.

Os registros da integração contínua e das ferramentas
de qualidade serão complementados após sua validação
final no repositório.

## Evidências

### Documentação

- [README principal](../README.md)
- [CHANGELOG](../CHANGELOG.md)
- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Índice da documentação](README.md)
- [Licença](../LICENSE)

### Configurações e código-fonte

- [Configuração Maven](../pom.xml)
- [Configuração do PostgreSQL](../src/main/resources/application.properties)
- [Configuração do H2](../src/test/resources/application-test.properties)
- [Dependências npm](../package.json)
- [Código-fonte](../src/main/java/)
- [Testes automatizados](../src/test/java/)

### Histórico de desenvolvimento

- [Repositório do projeto](https://github.com/HianRick/pisciclean-backend-cleancode)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Evidências das refatorações](evidencias/)

### Referências

- [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)
- [Conventional Commits](https://www.conventionalcommits.org/pt-br/v1.0.0/)

## Roteiro de 1 minuto

A documentação do projeto foi organizada para facilitar
a compreensão, instalação, execução e manutenção
do backend do Pisciclean.

Atualizamos o README principal com informações sobre
o sistema, suas tecnologias, funcionalidades e
instruções de execução.

Também organizamos o CHANGELOG seguindo o padrão
Keep a Changelog, registrando as alterações realizadas
durante as refatorações.

A documentação foi dividida em seis arquivos,
conforme os blocos exigidos para a apresentação,
incluindo um índice e links para as evidências.

O projeto utiliza a licença MIT, que permite
o estudo, a modificação e a reutilização do código.

Também registramos as principais decisões arquiteturais
por meio de ADRs, contemplando a utilização do H2,
a centralização dos mappers e serviços e a separação
das responsabilidades.

Durante a apresentação, serão demonstrados o README,
o CHANGELOG, o índice da documentação e um exemplo
de decisão arquitetural registrada.