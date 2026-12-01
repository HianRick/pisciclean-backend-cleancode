# 06 — Documentação do Projeto

## 1. Objetivo da documentação

A documentação do backend do Pisciclean foi organizada
com o objetivo de facilitar a compreensão, instalação,
execução e manutenção do projeto.

Além da apresentação das funcionalidades e tecnologias
utilizadas, foram documentadas as etapas de refatoração,
as decisões arquiteturais, os testes automatizados
e os resultados das ferramentas de qualidade.

Também foram registrados os ajustes complementares
realizados durante os code reviews, as configurações
da integração contínua e as limitações conhecidas
do sistema.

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

### 2.1 Organização das evidências

As evidências das refatorações foram organizadas
em diretórios específicos, permitindo relacionar
os resultados das ferramentas de qualidade às
respectivas etapas do desenvolvimento.

| Diretório | Conteúdo |
|---|---|
| [00 — Baseline original](evidencias/00-baseline-original/) | Relatório inicial das violações identificadas pelo Checkstyle. |
| [01 — Antes das refatorações](evidencias/01-antes-das-refatoracoes/) | Indicadores iniciais de qualidade e cobertura. |
| [02 — Dead Code e Comments](evidencias/02-dead-code-comments/) | Evidências da primeira refatoração estrutural. |
| [03 — Centralização dos mappers](evidencias/03-centralizacao-mappers/) | Evidências da reorganização das conversões. |
| [04 — Unificação dos serviços](evidencias/04-unificacao-servicos/) | Evidências da centralização das operações de mensagens. |
| [05 — Large Class e Message Chains](evidencias/05-large-class-message-chains/) | Evidências da extração de responsabilidades e do encapsulamento das validações. |
| [06 — Controller e Primitive Obsession](evidencias/06-controller-primitive-obsession/) | Evidências do desacoplamento do controller e da introdução do enum Role. |

Os relatórios foram preservados como registros históricos
das etapas de refatoração.

As medições realizadas posteriormente devem ser registradas
separadamente, permitindo distinguir os resultados das
refatorações estruturais dos ajustes finais das ferramentas.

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

### 3.1 Atualização do README

A atualização do README principal e a criação
do índice da documentação foram realizadas
por meio do PR #12.

Posteriormente, os links dos seis documentos
complementares foram restaurados durante a
integração definitiva da documentação.

O README principal funciona como ponto de entrada
para as informações gerais do projeto, enquanto
os documentos presentes no diretório docs apresentam
os detalhes das refatorações e das decisões técnicas.

**Referências:**

- [README principal](../README.md)
- [Índice da documentação](README.md)
- [PR #12 — Atualização do README](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12)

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

Também foram registradas as alterações complementares
realizadas durante os code reviews e a configuração
da integração contínua.

### 4.1 Registro das alterações de segurança

Durante o code review do PR #11, foi identificada
a exposição da senha na resposta da operação
de cadastro.

A correção foi realizada mediante a criação do
ClienteCadastroOutputDTO, separando os dados de
entrada e saída da operação.

Essa alteração foi registrada como uma correção
de segurança, pois modificou intencionalmente
o contrato original da API.

As demais limitações conhecidas que permaneceram
fora do escopo não foram apresentadas como defeitos
corrigidos.

### 4.2 Relação entre CHANGELOG e histórico do Git

O CHANGELOG apresenta um resumo organizado das
alterações relevantes do projeto.

O histórico do Git, por sua vez, registra as
modificações incrementais realizadas por meio
dos commits.

As Pull Requests complementam essas informações
com os registros de revisão, aprovação, resolução
de apontamentos e verificações automatizadas.

Esses mecanismos permitem acompanhar a evolução
do projeto em diferentes níveis de detalhamento.

**Referências:**

- [CHANGELOG do projeto](../CHANGELOG.md)
- [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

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

O PostgreSQL é necessário para a execução normal
da aplicação, mas não precisa estar ativo durante
a execução da suíte atual de testes da versão
refatorada.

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

Para utilizar a versão refatorada:

```bash
git switch main
git pull origin main
```

A branch original deve ser preservada para fins
de comparação entre as versões.

A branch main concentra as alterações integradas
durante o processo de refatoração.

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

O exemplo apresentado possui finalidade de configuração
local e não representa uma configuração recomendada
para ambientes de produção.

### 5.5 Instalação das ferramentas de qualidade

Na versão refatorada, execute:

```bash
npm ci
```

Esse comando instala as dependências utilizadas
pelo Husky e pelo Commitlint, além de preparar
os hooks do Git.

Os principais arquivos relacionados à configuração são:

- [package.json](../package.json)
- [package-lock.json](../package-lock.json)
- [commitlint.config.js](../commitlint.config.js)
- [Diretório dos hooks](../.husky/)

Os plugins Java utilizados para análise estática
e cobertura de código são gerenciados pelo Maven,
conforme as configurações presentes no pom.xml.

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

Para executar uma classe de teste específica:

```powershell
.\mvnw.cmd test "-Dtest=ClienteServiceTest"
```

A configuração do banco de dados de testes está
disponível em:

[application-test.properties](../src/test/resources/application-test.properties)

Os detalhes sobre a estratégia de testes e os
resultados obtidos estão disponíveis em
[Cobertura de Testes](02-cobertura-de-testes.md).

### 5.8 Execução das verificações de qualidade

Para executar os testes, gerar o relatório de
cobertura e verificar os padrões de código:

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

Para executar somente a verificação do Checkstyle:

```powershell
.\mvnw.cmd checkstyle:check
```

Para gerar o relatório HTML do Checkstyle:

```powershell
.\mvnw.cmd checkstyle:checkstyle
```

Para gerar o relatório de cobertura:

```powershell
.\mvnw.cmd clean test jacoco:report
```

Os relatórios podem ser consultados nos seguintes
diretórios:

| Relatório | Localização |
|---|---|
| JaCoCo | `target/site/jacoco/index.html` |
| Checkstyle | `target/reports/checkstyle.html` |
| Resultados dos testes | `target/surefire-reports/` |

Para abrir os relatórios no Windows:

```powershell
start target/site/jacoco/index.html
start target/reports/checkstyle.html
```

Os detalhes das configurações estão disponíveis
em [Ferramentas de Qualidade](03-ferramentas.md).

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

| Ambiente | Exemplo de endereço |
|---|---|
| Emulador Android | `http://10.0.2.2:8080` |
| Dispositivo físico | `http://IP_DO_COMPUTADOR:8080` |

Para utilizar um dispositivo físico, é necessário
configurar o endereço IP da máquina que executa
o backend e garantir que a conexão esteja disponível
pela rede utilizada.

O backend e o PostgreSQL devem estar em funcionamento
para utilizar as funcionalidades que dependem da API.

O frontend não foi contemplado pelas refatorações
realizadas neste repositório.

### 5.10 Execução da validação utilizada na integração contínua

O GitHub Actions foi configurado para automatizar
a execução das verificações de qualidade do projeto.

O comando utilizado no job de build pode ser
reproduzido localmente.

No Windows:

```powershell
.\mvnw.cmd -B verify "-Ddependency-check.skip=true"
```

No Linux ou macOS:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O parâmetro dependency-check.skip desabilita
a execução do OWASP Dependency Check nessa
validação.

Portanto, a aprovação do build não representa
uma análise completa das vulnerabilidades das
dependências.

A configuração do pipeline está disponível em:

[.github/workflows/ci.yml](../.github/workflows/ci.yml)

### 5.11 Consulta dos resultados da integração contínua

Os resultados das verificações automatizadas
podem ser consultados na aba Actions do GitHub.

O workflow foi configurado para executar o build,
os testes, o Checkstyle e a geração do relatório
de cobertura.

Também foi configurado um job específico para
a validação das mensagens de commit presentes
nas Pull Requests.

Os relatórios do JaCoCo são disponibilizados
como artefatos das execuções do workflow.

**Referências:**

- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [PR #15 — Configuração da integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Ferramentas de Qualidade](03-ferramentas.md)

### 5.12 Problemas comuns de execução

| Problema | Possível causa | Orientação |
|---|---|---|
| Falha de conexão com PostgreSQL | Banco de dados indisponível ou credenciais incorretas. | Verificar o serviço do PostgreSQL, a porta e as propriedades de conexão. |
| Falha na execução do Maven Wrapper | Java não instalado ou configurado incorretamente. | Verificar a versão do Java e a configuração do ambiente. |
| Hooks do Git não executados | Dependências npm não instaladas ou Husky não inicializado. | Executar npm ci e conferir os arquivos do diretório .husky. |
| Mensagem de commit rejeitada | Mensagem incompatível com Conventional Commits. | Ajustar a mensagem conforme a configuração do Commitlint. |
| Falha no Checkstyle | Existência de violações das regras configuradas. | Consultar o relatório e corrigir as ocorrências não contempladas pelas supressões justificadas. |
| Aplicativo mobile não acessa o backend | Endereço da API incorreto ou indisponibilidade da conexão. | Conferir a URL, a rede utilizada e a execução do backend. |
| Relatório JaCoCo indisponível | Testes ou geração do relatório ainda não executados. | Executar o comando de geração do relatório de cobertura. |

Para verificar as versões das ferramentas instaladas:

```powershell
java -version
git --version
node --version
npm --version
.\mvnw.cmd --version
```

## 6. Licença do projeto

O Pisciclean utiliza a licença MIT, disponibilizada
no arquivo LICENSE presente na raiz do repositório.

A licença MIT é uma licença permissiva que permite:

- Utilizar o código-fonte.
- Estudar seu funcionamento.
- Realizar modificações.
- Distribuir cópias.
- Utilizar o código em outros projetos.
- Distribuir versões modificadas.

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

Cada registro apresenta informações sobre:

- Contexto da decisão.
- Problema identificado.
- Solução adotada.
- Justificativa.
- Benefícios esperados ou observados.
- Consequências e limitações.
- Evidências relacionadas.

### 7.1 ADR-001 — Utilização do H2 nos testes

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O teste de carregamento do contexto Spring dependia de uma instância ativa do PostgreSQL. |
| Decisão | Adicionar H2 como dependência de teste e configurar um perfil específico para sua utilização. |
| Justificativa | Permitir a execução dos testes sem depender da instalação e configuração de um banco externo. |
| Benefícios | Maior independência do ambiente, facilidade de execução e preparação para o CI. |
| Limitações | O H2 não reproduz integralmente o comportamento do PostgreSQL. |

A utilização do H2 foi restrita ao ambiente
de testes.

O PostgreSQL permanece como banco de dados
da aplicação.

Essa decisão também possibilitou a execução
dos testes de contexto no GitHub Actions sem
a necessidade de configurar um serviço externo
de banco de dados.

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

A decisão permitiu que ConversaMapper e ServicoMapper
reutilizassem as operações existentes no ClienteMapper.

Também foram reorganizadas as conversões realizadas
pelo ConversaService.

A centralização não introduziu uma dependência
circular entre os mappers envolvidos.

**Smells relacionados:** CS-04 e CS-05.

**Evidências:**

- [ClienteMapper](../src/main/java/com/example/backend_piscina/mappers/ClienteMapper.java)
- [ConversaMapper](../src/main/java/com/example/backend_piscina/mappers/ConversaMapper.java)
- [ServicoMapper](../src/main/java/com/example/backend_piscina/mappers/ServicoMapper.java)
- [Evidências da refatoração](evidencias/03-centralizacao-mappers/)
- [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8)

### 7.3 ADR-003 — Centralização das operações de mensagens

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | ConversaService e MensagemService possuíam operações semelhantes de criação e listagem de mensagens. |
| Decisão | Concentrar essas operações no MensagemService e introduzir o objeto MensagemInput. |
| Justificativa | Reduzir a duplicação de responsabilidades e organizar as diferentes formas de entrada das mensagens. |
| Benefícios | Maior coesão dos serviços e centralização das operações relacionadas às mensagens. |
| Limitações | As diferenças de comportamento entre os endpoints foram preservadas para evitar alterações funcionais fora do escopo. |

O ConversaService passou a concentrar as operações
relacionadas às conversas.

O MensagemService passou a concentrar as operações
de criação e listagem de mensagens.

Durante o processo de revisão, também foram realizados
ajustes para centralizar a lógica de busca e validação
da propriedade das conversas.

Foram implementados testes específicos para
MensagemInput, considerando a utilização de um
atributo do tipo byte[] no record.

**Smells relacionados:** CS-03 e CS-05.

**Evidências:**

- [MensagemService](../src/main/java/com/example/backend_piscina/services/MensagemService.java)
- [ConversaService](../src/main/java/com/example/backend_piscina/services/ConversaService.java)
- [MensagemInput](../src/main/java/com/example/backend_piscina/dtos/MensagemInput.java)
- [Evidências da refatoração](evidencias/04-unificacao-servicos/)
- [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9)

### 7.4 ADR-004 — Extração da geração de resumos

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O ServicoService concentrava operações de solicitações, validações e geração de resumos das conversas. |
| Decisão | Extrair a geração de resumos para o componente ResumoChatGenerator. |
| Justificativa | Separar uma responsabilidade específica da classe responsável pelas solicitações. |
| Benefícios | Maior coesão e possibilidade de testar a geração de resumos isoladamente. |
| Consequências | Inclusão de uma nova dependência no ServicoService e criação de um componente especializado. |

O ResumoChatGenerator recebe os dados necessários
por meio de parâmetros, sem depender diretamente
dos repositories.

Durante o code review do PR #10, também foram
introduzidas constantes simbólicas para os textos
fixos utilizados na geração dos resumos.

As alterações buscaram preservar o comportamento
existente, melhorando a organização e a legibilidade
do componente.

**Smell relacionado:** CS-01.

**Evidências:**

- [ServicoService](../src/main/java/com/example/backend_piscina/services/ServicoService.java)
- [ServicoServiceTest](../src/test/java/com/example/backend_piscina/services/ServicoServiceTest.java)
- [Evidências da refatoração](evidencias/05-large-class-message-chains/)
- [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)

### 7.5 ADR-005 — Utilização de DTOs e enum Role

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | O ClienteController acessava diretamente o repository e utilizava a entidade Cliente nas requisições e respostas. Os papéis eram representados por strings. |
| Decisão | Transferir cadastro e login para o ClienteService, introduzir DTOs específicos e utilizar o enum Role. |
| Justificativa | Reduzir o acoplamento entre a camada web e a persistência e restringir os valores possíveis dos papéis. |
| Benefícios | Separação de responsabilidades, representação explícita dos dados e maior testabilidade. |
| Consequências | A representação dos papéis fica restrita aos valores do enum, e o papel nulo no DTO de cadastro passa a assumir USER. |
| Limitações | A reestruturação completa da autenticação e autorização permanece fora do escopo. |

A representação textual dos papéis foi mantida
na persistência por meio da anotação
Enumerated com EnumType.STRING.

A introdução do enum Role representa uma alteração
na forma de validação dos valores recebidos pela API.

A possibilidade de informar ADMIN durante o cadastro
foi preservada como uma limitação conhecida do sistema.

**Smells relacionados:** CS-02 e CS-08.

**Evidências:**

- [ClienteController](../src/main/java/com/example/backend_piscina/controllers/ClienteController.java)
- [ClienteService](../src/main/java/com/example/backend_piscina/services/ClienteService.java)
- [ClienteCadastroDTO](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroDTO.java)
- [Role](../src/main/java/com/example/backend_piscina/entities/enums/Role.java)
- [Evidências da refatoração](evidencias/06-controller-primitive-obsession/)
- [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

### 7.6 ADR-006 — Separação dos DTOs de entrada e saída do cadastro

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | Durante o code review do PR #11, foi identificado que o DTO retornado na operação de cadastro continha a senha do cliente. |
| Decisão | Criar o ClienteCadastroOutputDTO para representar exclusivamente os dados que devem ser retornados pela operação. |
| Justificativa | Evitar a exposição da senha e separar as responsabilidades dos objetos utilizados na entrada e na saída da API. |
| Benefícios | Maior controle sobre os dados retornados, redução da exposição de informações sensíveis e melhor organização dos contratos da API. |
| Consequências | Alteração intencional da resposta do endpoint de cadastro e necessidade de atualização dos testes. |
| Limitações | A forma de armazenamento das senhas e os demais problemas de autenticação e autorização não foram corrigidos. |

O DTO de entrada permanece responsável por receber
os dados necessários à operação de cadastro.

O DTO de saída possui somente os dados que devem
ser disponibilizados na resposta.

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

As alterações foram realizadas no ClienteMapper,
ClienteService e ClienteController.

Os testes relacionados também foram atualizados,
incluindo a verificação da ausência do campo senha
no JSON serializado a partir da resposta do cadastro.

Essa decisão complementa o tratamento do acoplamento
entre a camada web e a persistência, além de representar
uma correção pontual de segurança.

**Smell relacionado:** CS-08.

**Evidências:**

- [ClienteCadastroOutputDTO](../src/main/java/com/example/backend_piscina/dtos/ClienteCadastroOutputDTO.java)
- [ClienteMapper](../src/main/java/com/example/backend_piscina/mappers/ClienteMapper.java)
- [ClienteService](../src/main/java/com/example/backend_piscina/services/ClienteService.java)
- [ClienteControllerTest](../src/test/java/com/example/backend_piscina/controllers/ClienteControllerTest.java)
- [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)
- [Changelog](../CHANGELOG.md)

### 7.7 ADR-007 — Encapsulamento da validação de propriedade das conversas

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | Os serviços navegavam pela estrutura interna da entidade Conversa para verificar se ela pertencia ao cliente informado. |
| Decisão | Introduzir o método pertenceAo na entidade Conversa e reutilizá-lo nos pontos de validação. |
| Justificativa | Encapsular a navegação entre os relacionamentos e reduzir o conhecimento dos serviços sobre a estrutura interna das entidades. |
| Benefícios | Melhor encapsulamento, legibilidade e redução da duplicação da lógica de validação. |
| Consequências | A entidade passa a disponibilizar uma operação específica para verificar sua propriedade. |
| Limitações | A alteração não substitui uma reestruturação completa das regras de autorização da aplicação. |

Antes da refatoração:

```java
conversa.getCliente().getIdCliente().equals(idCliente);
```

Após a refatoração:

```java
conversa.pertenceAo(idCliente);
```

A alteração foi direcionada aos pontos de validação
identificados no diagnóstico inicial.

**Smells relacionados:** CS-05 e CS-09.

**Evidências:**

- [Conversa](../src/main/java/com/example/backend_piscina/entities/Conversa.java)
- [MensagemService](../src/main/java/com/example/backend_piscina/services/MensagemService.java)
- [ServicoService](../src/main/java/com/example/backend_piscina/services/ServicoService.java)
- [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)

### 7.8 ADR-008 — Implementação da integração contínua

| Campo | Descrição |
|---|---|
| Status | Implementado |
| Contexto | As verificações de qualidade eram executadas principalmente no ambiente local de desenvolvimento. |
| Decisão | Configurar um workflow de integração contínua utilizando GitHub Actions. |
| Justificativa | Automatizar as verificações das alterações enviadas ao repositório e complementar os mecanismos locais de qualidade. |
| Benefícios | Maior consistência das verificações, identificação de regressões e disponibilidade dos relatórios de cobertura. |
| Consequências | Inclusão de um workflow responsável pela compilação, testes, Checkstyle, JaCoCo e validação das mensagens de commit. |
| Limitações | A obrigatoriedade dos checks depende das configurações de proteção das branches. |

O workflow foi organizado em dois jobs.

| Job | Responsabilidade |
|---|---|
| build | Compilação, execução dos testes, Checkstyle e geração do relatório de cobertura. |
| commitlint | Validação das mensagens de commit presentes nas Pull Requests. |

A configuração utiliza o Maven Wrapper para
executar as verificações do backend e Node.js
para a validação das mensagens de commit.

Durante o code review, foram adicionados limites
de duração aos jobs para evitar execuções
prolongadas desnecessariamente.

A integração contínua foi incorporada à main
por meio do PR #15.

**Evidências:**

- [Workflow de integração contínua](../.github/workflows/ci.yml)
- [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Ferramentas de Qualidade](03-ferramentas.md)

### 7.9 ADR-009 — Supressões justificadas do Checkstyle

| Campo | Descrição |
|---|---|
| Status | Configuração encaminhada no PR #16; validação final a confirmar |
| Contexto | Após as refatorações estruturais, permaneceram violações relacionadas à nomenclatura e à quantidade de parâmetros. |
| Decisão | Utilizar supressões específicas e justificadas para as ocorrências cuja alteração não foi considerada adequada ao escopo do trabalho. |
| Justificativa | Preservar contratos existentes, convenções do Spring Data JPA e dependências necessárias, sem desabilitar indiscriminadamente as regras do linter. |
| Benefícios esperados | Possibilidade de exigir a aprovação do Checkstyle para as violações não contempladas pelas exceções justificadas. |
| Consequências | Necessidade de manter e revisar as exceções configuradas quando ocorrerem alterações nos componentes relacionados. |
| Limitações | As supressões não representam a correção estrutural das ocorrências nem a eliminação de code smells. |

As ocorrências remanescentes estão relacionadas aos
seguintes componentes:

| Componente | Justificativa |
|---|---|
| Mensagem.java | Preservação dos contratos existentes de persistência e comunicação da aplicação. |
| Repositories | Manutenção das convenções utilizadas nas consultas derivadas do Spring Data JPA. |
| ServicoDTO.java | Preservação da estrutura de representação dos dados. |
| ServicoService.java | Manutenção da injeção explícita das dependências necessárias ao serviço. |

Os indicadores obtidos após as supressões devem
ser apresentados separadamente dos resultados
das refatorações estruturais.

Dessa forma, a redução de 34 para 13 violações
permanece registrada como resultado das etapas
estruturais de refatoração.

Os resultados definitivos das supressões e
a ativação da falha obrigatória do Checkstyle
deverão ser confirmados na validação final.

**Evidências:**

- [Configuração do Checkstyle](../checkstyle.xml)
- [Configuração Maven](../pom.xml)
- [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)
- [Ferramentas de Qualidade](03-ferramentas.md)

### 7.10 Resumo das decisões registradas

| ADR | Decisão | Situação |
|---|---|---|
| ADR-001 | Utilização do H2 nos testes. | Implementado |
| ADR-002 | Centralização das conversões nos mappers. | Implementado |
| ADR-003 | Centralização das operações de mensagens. | Implementado |
| ADR-004 | Extração da geração de resumos. | Implementado |
| ADR-005 | Utilização de DTOs e enum Role. | Implementado |
| ADR-006 | Separação dos DTOs de entrada e saída do cadastro. | Implementado |
| ADR-007 | Encapsulamento da validação de propriedade das conversas. | Implementado |
| ADR-008 | Implementação da integração contínua. | Implementado |
| ADR-009 | Supressões justificadas do Checkstyle. | Validação final a confirmar |

Os registros permitem compreender não somente
quais alterações foram realizadas, mas também
as razões pelas quais determinadas soluções
foram adotadas.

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

### 8.1 Integração da documentação ao repositório

A elaboração inicial dos seis documentos foi realizada
na branch docs/012-documentacao-final.

Durante o processo de integração, foi identificado
que o PR #14 havia sido direcionado à branch de
refatoração do ClienteController, em vez da main.

Como as refatorações dessa branch já haviam sido
integradas anteriormente, os documentos adicionados
posteriormente não estavam presentes na versão
principal do projeto.

Para solucionar a situação, foi criada a branch:

```text
docs/014-integra-documentacao-final
```

Os arquivos foram recuperados a partir da branch
de documentação anterior e revisados considerando
as alterações já integradas à main.

Também foram atualizados:

- README principal.
- Índice da documentação.
- Referências do diagnóstico.
- Changelog.
- Exemplos de código relacionados ao cadastro.
- Registros dos code reviews.
- Configurações da integração contínua.
- Registros das decisões técnicas.

Essa estratégia permite integrar somente os
documentos e suas respectivas atualizações,
sem repetir alterações de código já incorporadas
à versão principal.

Os detalhes do processo estão registrados em
[Organização do Repositório](05-repositorio.md).

### 8.2 Critérios de atualização

| Alteração realizada | Documento a atualizar |
|---|---|
| Alteração nas instruções de instalação | README principal e documentação do projeto. |
| Inclusão de uma refatoração | Análise de Code Smells, Arquitetura e Changelog. |
| Inclusão ou alteração de testes | Cobertura de Testes e Changelog. |
| Configuração de ferramentas | Ferramentas de Qualidade e documentação do projeto. |
| Alteração estrutural relevante | Arquitetura e Dependências e ADRs. |
| Alteração nas regras do repositório | Organização do Repositório. |
| Correção de segurança | Changelog, diagnóstico e documentos relacionados. |
| Alteração de uma decisão técnica | Registro de decisão arquitetural correspondente. |

### 8.3 Validação das referências

Os links internos da documentação devem apontar
para arquivos e diretórios existentes no repositório.

Durante as atualizações, devem ser conferidos:

- Caminhos dos arquivos Markdown.
- Caminhos dos arquivos de configuração.
- Referências ao código-fonte.
- Links das evidências.
- Links das Pull Requests.
- Referências aos comentários de code review.
- Links para os relatórios das ferramentas.

Também devem ser verificadas possíveis marcações
de conflitos de merge, evitando sua inclusão
nos documentos finais.

Para conferir problemas de formatação no diff:

```powershell
git diff --check
```

Para verificar o estado dos arquivos modificados:

```powershell
git status
```

Para consultar os arquivos da documentação presentes
na versão remota da main:

```powershell
git ls-tree -r --name-only origin/main -- docs
```

Essas verificações complementam a revisão manual
da documentação.

### 8.4 Atualização dos indicadores finais

As métricas registradas durante as refatorações
estruturais foram preservadas como evidências
históricas das etapas do trabalho.

| Indicador | Baseline | Após as refatorações estruturais |
|---|---:|---:|
| Violações do Checkstyle | 34 | 13 |
| Cobertura de instruções | 89% | 91% |
| Cobertura de branches | 80% | 86% |

Após a conclusão das configurações complementares,
deverá ser realizada uma nova execução das ferramentas
para registrar os resultados definitivos.

Essa validação deve considerar:

- Quantidade total de testes executados.
- Quantidade de testes aprovados, com falhas ou ignorados.
- Cobertura de instruções.
- Cobertura de linhas.
- Cobertura de branches.
- Violações não suprimidas do Checkstyle.
- Funcionamento dos hooks.
- Resultados das verificações no GitHub Actions.
- Configuração final do formatador.
- Resultados dos Quality Gates.

Os resultados definitivos não devem substituir
os registros históricos de cada etapa.

A comparação entre as versões permite compreender
a evolução das refatorações e os efeitos das
configurações finais das ferramentas.

## 9. Limitações conhecidas

O trabalho foi direcionado à identificação e ao
tratamento de code smells e à melhoria dos
mecanismos de qualidade do backend.

A aplicação mantém algumas limitações funcionais
e de segurança que não foram contempladas
pelas refatorações.

| Limitação | Situação |
|---|---|
| Armazenamento da senha em texto puro durante o cadastro | Fora do escopo das refatorações. |
| Exposição da senha na resposta do cadastro | Corrigida durante o code review do PR #11. |
| Inconsistências na autenticação | Fora do escopo das refatorações. |
| Inversão de informações na resposta de login | Comportamento existente preservado. |
| Possibilidade de informar ADMIN durante o cadastro | Limitação conhecida preservada. |
| Ausência de exclusão efetiva do cliente | Comportamento existente preservado. |
| Configuração de segurança com rotas liberadas | Reestruturação da autorização fora do escopo. |
| Diferenças de comportamento entre os endpoints de mensagens | Preservadas para evitar alterações funcionais não planejadas. |
| Ausência de testes de integração específicos com PostgreSQL | A suíte priorizou testes unitários e carregamento do contexto com H2. |
| Cobertura parcial dos controllers | Priorização das classes diretamente relacionadas às refatorações. |
| Frontend mobile | Não contemplado pelas refatorações deste repositório. |

A correção da exposição da senha na resposta do cadastro
não representa a solução de todos os problemas
relacionados à segurança das credenciais.

Da mesma forma, a melhoria dos indicadores de qualidade
não garante a ausência de defeitos funcionais.

Essas limitações devem ser consideradas antes
de uma eventual utilização da aplicação em
ambientes de produção.

Os detalhes estão registrados no:

- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Changelog](../CHANGELOG.md)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)

## 10. Atendimento aos requisitos de documentação

| Requisito | Situação |
|---|---|
| README com descrição do projeto | Implementado |
| Identificação dos integrantes | Implementado |
| Instruções de instalação e execução | Documentadas |
| Descrição das tecnologias utilizadas | Documentada |
| Estrutura e arquitetura do sistema | Documentadas |
| Catálogo de code smells | Documentado |
| Exemplos de código antes e depois | Documentados |
| Técnicas de refatoração aplicadas | Documentadas |
| Estratégia de testes automatizados | Documentada |
| Resultados de cobertura | Registrados por etapa |
| Configuração das ferramentas de qualidade | Documentada |
| Configuração da integração contínua | Documentada |
| Organização do repositório | Documentada |
| Processo de code review | Documentado |
| Registro das limitações conhecidas | Documentado |
| Changelog | Elaborado |
| Licença do projeto | MIT |
| Registros de decisões arquiteturais | Nove ADRs documentados |
| Evidências das refatorações | Organizadas por etapa |
| Indicadores finais de qualidade | Validação definitiva a confirmar |
| Conferência completa das autorias e revisões | A complementar |
| Configuração final do formatador | A confirmar |
| Integração definitiva dos documentos à main | Em preparação |

A documentação reúne os principais registros técnicos
e organizacionais relacionados ao desenvolvimento
do trabalho.

As informações que dependem de validações finais
foram identificadas para evitar a apresentação
de resultados ou configurações ainda não confirmados.

## Evidências

### Documentação

- [README principal](../README.md)
- [CHANGELOG](../CHANGELOG.md)
- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Índice da documentação](README.md)
- [Licença](../LICENSE)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Arquitetura e Dependências](04-arquitetura-e-dependencias.md)
- [Organização do Repositório](05-repositorio.md)

### Configurações e código-fonte

- [Configuração Maven](../pom.xml)
- [Configuração do Checkstyle](../checkstyle.xml)
- [Configuração do PostgreSQL](../src/main/resources/application.properties)
- [Configuração do H2](../src/test/resources/application-test.properties)
- [Dependências npm](../package.json)
- [Configuração do Commitlint](../commitlint.config.js)
- [Hooks do Git](../.husky/)
- [Workflow de integração contínua](../.github/workflows/ci.yml)
- [Template de Pull Request](../.github/pull_request_template.md)
- [Código-fonte](../src/main/java/)
- [Testes automatizados](../src/test/java/)

### Pull Requests relacionadas à documentação

- [PR #12 — Atualização do README e índice](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12)
- [PR #13 — Atualização do diagnóstico](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13)
- [PR #14 — Documentação final](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14)

### Pull Requests relacionadas às decisões técnicas

- [PR #7 — Remoção de código morto e comentários](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7)
- [PR #8 — Centralização dos mappers](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8)
- [PR #9 — Unificação das operações de mensagens](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9)
- [PR #10 — Reorganização das responsabilidades dos serviços](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)
- [PR #11 — Desacoplamento do controller e enum Role](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)
- [PR #15 — Integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [PR #16 — Supressões justificadas do Checkstyle](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)

### Relatórios

- [Baseline original do Checkstyle](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Medições iniciais](evidencias/01-antes-das-refatoracoes/)
- [Dead Code e Comments](evidencias/02-dead-code-comments/)
- [Centralização dos mappers](evidencias/03-centralizacao-mappers/)
- [Unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Large Class e Message Chains](evidencias/05-large-class-message-chains/)
- [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/)

### Histórico de desenvolvimento

- [Repositório do projeto](https://github.com/HianRick/pisciclean-backend-cleancode)
- [Versão original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Versão refatorada](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Evidências das refatorações](evidencias/)

### Referências

- [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)
- [Conventional Commits](https://www.conventionalcommits.org/pt-br/v1.0.0/)
- [Architecture Decision Records](https://adr.github.io/)
- [Licença MIT](../LICENSE)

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

Também registramos as principais decisões técnicas
por meio de ADRs, contemplando a utilização do H2,
a centralização dos mappers e serviços, a separação
das responsabilidades e a integração contínua.

Esses registros permitem compreender as justificativas
das alterações realizadas e as limitações que
permaneceram fora do escopo do trabalho.

Durante a apresentação, serão demonstrados o README,
o CHANGELOG, o índice da documentação e um exemplo
de decisão arquitetural registrada.