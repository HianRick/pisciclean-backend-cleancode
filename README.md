# Pisciclean — Backend | Clean Code

## Sobre o projeto

O Pisciclean é um aplicativo mobile desenvolvido para auxiliar proprietários de piscinas nos cuidados e na manutenção da água.

Por meio do aplicativo, os usuários podem enviar imagens de suas piscinas, esclarecer dúvidas com inteligência artificial, receber orientações de tratamento e solicitar serviços de manutenção e limpeza.

Este repositório contém o backend do sistema, desenvolvido como uma API REST responsável pelo gerenciamento de clientes, solicitações de serviços e histórico de conversas.

O projeto foi utilizado na disciplina de Clean Code do curso de Engenharia de Software, com foco na identificação de code smells, aplicação de técnicas de refatoração e melhoria da qualidade do código.

## Integrantes

| Integrante | GitHub |
|---|---|
| Patricia Morais da Silva | [patriciamrs](https://github.com/patriciamrs) |
| Hian Rick | [HianRick](https://github.com/HianRick) |
| Katleen Martins | [Katleenmm](https://github.com/Katleenmm) |

## Objetivos da refatoração

- Identificar e tratar code smells presentes no código original.
- Aplicar técnicas de refatoração estudadas na disciplina.
- Reduzir a duplicação e o acoplamento entre componentes.
- Melhorar a organização, legibilidade e separação de responsabilidades.
- Implementar testes automatizados e ferramentas de qualidade.
- Automatizar as verificações por meio da integração contínua.
- Preservar as funcionalidades existentes, respeitando as alterações intencionais e limitações documentadas.

## Principais funcionalidades

- Cadastro e autenticação de clientes.
- Consulta e atualização de dados cadastrais.
- Criação e acompanhamento de solicitações de serviços.
- Gerenciamento do status das solicitações.
- Armazenamento do histórico de conversas.
- Registro de mensagens com texto e imagens.
- Geração de resumos das conversas para solicitações de serviços.
- Diferenciação entre usuários e administradores.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem de programação. |
| Spring Boot 3.5.6 | Desenvolvimento do backend. |
| Spring Web | Desenvolvimento da API REST. |
| Spring Data JPA / Hibernate | Persistência e mapeamento objeto-relacional. |
| Spring Security | Recursos de segurança. |
| PostgreSQL | Banco de dados da aplicação. |
| H2 | Banco de dados em memória para testes. |
| Maven | Gerenciamento de dependências e build. |
| Node.js e npm | Gerenciamento das ferramentas de desenvolvimento. |
| React Native e Expo | Desenvolvimento e execução do aplicativo mobile. |

As refatorações foram realizadas exclusivamente no backend.

## Arquitetura

O backend utiliza uma arquitetura em camadas, separando as responsabilidades de comunicação HTTP, regras de negócio, persistência e representação dos dados.

```mermaid
flowchart TD
    A[Aplicativo Mobile] --> B[Controllers]
    B --> C[Services]
    C --> D[Repositories]
    C --> E[Mappers]
    D --> F[PostgreSQL]
    D --> G[Entities]
    E --> G
    E --> H[DTOs]
    B --> H
```

| Camada | Responsabilidade |
|---|---|
| Controllers | Receber requisições e retornar respostas HTTP. |
| Services | Processar regras de negócio. |
| Repositories | Realizar operações de persistência. |
| Entities | Representar as entidades do domínio. |
| DTOs | Representar os dados transferidos entre componentes e pela API. |
| Mappers | Converter entidades e DTOs. |

A arquitetura original foi preservada, com reorganização das responsabilidades e dependências nos pontos identificados.

**Detalhes:** [Arquitetura e Dependências](docs/04-arquitetura-e-dependencias.md).

## Estrutura do projeto

Estrutura simplificada dos principais arquivos e diretórios:

```text
pisciclean-backend-cleancode/
├── .github/
│   ├── workflows/
│   │   └── ci.yml
│   └── pull_request_template.md
├── .husky/
│   ├── pre-commit
│   └── commit-msg
├── .mvn/
├── docs/
│   ├── evidencias/
│   ├── README.md
│   ├── 01-analise-de-smells.md
│   ├── 02-cobertura-de-testes.md
│   ├── 03-ferramentas.md
│   ├── 04-arquitetura-e-dependencias.md
│   ├── 05-repositorio.md
│   └── 06-documentacao.md
├── src/
│   ├── main/
│   │   ├── java/com/example/backend_piscina/
│   │   │   ├── controllers/
│   │   │   ├── dtos/
│   │   │   ├── entities/
│   │   │   ├── mappers/
│   │   │   ├── repositories/
│   │   │   └── services/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/
│       └── resources/
│           └── application-test.properties
├── checkstyle.xml
├── checkstyle-suppressions.xml
├── commitlint.config.js
├── package.json
├── package-lock.json
├── pom.xml
├── mvnw
├── mvnw.cmd
├── DIAGNOSTICO.md
├── CHANGELOG.md
├── LICENSE
└── README.md
```

## Instalação e execução

### Pré-requisitos

- Java JDK 17 ou versão compatível com o projeto.
- Git.
- PostgreSQL.
- Node.js e npm para instalação das ferramentas de desenvolvimento.
- IDE de preferência (opcional).

O projeto utiliza Maven Wrapper, dispensando a instalação separada do Maven.

### 1. Clonar o repositório

```bash
git clone https://github.com/HianRick/pisciclean-backend-cleancode.git
cd pisciclean-backend-cleancode
```

### 2. Selecionar a versão

Versão refatorada:

```bash
git switch main
git pull --ff-only origin main
```

Versão original:

```bash
git switch original
```

### 3. Configurar o banco de dados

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

Substitua as credenciais pelos valores configurados no ambiente local.

Não publique credenciais pessoais no repositório.

### 4. Instalar as ferramentas de desenvolvimento

Na versão refatorada, execute:

```bash
npm ci
```

Esse comando instala as dependências utilizadas pelo Husky e pelo Commitlint e prepara os hooks do Git.

### 5. Executar o backend

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação também pode ser executada diretamente pela classe `BackendPiscinaApplication.java` em uma IDE.

A API estará disponível em:

`http://localhost:8080`

## Execução do frontend

O aplicativo mobile está disponível em um repositório separado:

[Repositório do frontend](https://github.com/patriciamrs/projeto-psciclean).

```bash
git clone https://github.com/patriciamrs/projeto-psciclean.git
cd projeto-psciclean
npm install
npx expo start
```

Configure a URL da API conforme o ambiente:

| Ambiente | Endereço |
|---|---|
| Emulador Android | `http://10.0.2.2:8080` |
| Dispositivo físico | `http://IP_DO_COMPUTADOR:8080` |

O backend e o PostgreSQL devem estar em funcionamento para utilizar as funcionalidades que dependem da API.

## Principais endpoints

| Método | Endpoint | Funcionalidade |
|---|---|---|
| POST | `/cliente` | Cadastrar cliente. |
| POST | `/cliente/login` | Realizar login. |
| GET | `/cliente` | Listar clientes. |
| GET | `/cliente/{id}` | Consultar cliente. |
| PUT | `/cliente/{id}` | Atualizar cliente. |
| DELETE | `/cliente/{id}` | Solicitar exclusão de cliente. |
| POST | `/servicos` | Criar solicitação de serviço. |
| GET | `/servicos` | Listar solicitações. |
| GET | `/servicos/cliente/{idCliente}` | Listar serviços de um cliente. |
| PATCH | `/servicos/{id}/status` | Atualizar status. |
| PATCH | `/servicos/{id}/concluido` | Atualizar conclusão. |
| POST | `/mensagens` | Registrar mensagem. |

As operações relacionadas ao histórico do chatbot também são disponibilizadas pelos controllers de conversas e mensagens.

As limitações funcionais conhecidas estão registradas no [Diagnóstico](DIAGNOSTICO.md).

## Testes automatizados

A suíte foi desenvolvida utilizando JUnit 5, Mockito e AssertJ.

Foram implementados testes de caracterização antes das refatorações e testes adicionais para validar as alterações realizadas.

Na versão refatorada, os testes unitários utilizam dependências simuladas, enquanto o teste de contexto utiliza H2 como banco de dados em memória. Dessa forma, não é necessário manter o PostgreSQL ativo durante a execução da suíte.

### Comandos

| Finalidade | Comando no Windows |
|---|---|
| Executar todos os testes | `.\mvnw.cmd clean test` |
| Executar uma classe específica | `.\mvnw.cmd test "-Dtest=ClienteServiceTest"` |
| Gerar relatório de cobertura | `.\mvnw.cmd clean test jacoco:report` |
| Executar Checkstyle | `.\mvnw.cmd checkstyle:check` |
| Gerar relatório HTML do Checkstyle | `.\mvnw.cmd checkstyle:checkstyle` |
| Executar a validação completa | `.\mvnw.cmd clean verify "-Ddependency-check.skip=true"` |

No Linux ou macOS, substitua `.\mvnw.cmd` por `./mvnw`.

### Relatórios

| Relatório | Localização |
|---|---|
| JaCoCo | `target/site/jacoco/index.html` |
| Checkstyle | `target/reports/checkstyle.html` |
| Resultados dos testes | `target/surefire-reports/` |

Caso o relatório HTML do Checkstyle seja apresentado sem arquivos contabilizados, remova o cache e gere novamente o relatório:

```powershell
Remove-Item target/checkstyle-cachefile -ErrorAction SilentlyContinue
.\mvnw.cmd checkstyle:checkstyle
```

**Detalhes:** [Cobertura de Testes](docs/02-cobertura-de-testes.md).

## Ferramentas de qualidade

| Ferramenta | Finalidade | Configuração |
|---|---|---|
| Checkstyle | Verificação de padrões de código. | [checkstyle.xml](checkstyle.xml) |
| JUnit 5, Mockito e AssertJ | Testes automatizados. | [pom.xml](pom.xml) |
| JaCoCo | Medição da cobertura de código. | [pom.xml](pom.xml) |
| Husky | Gerenciamento dos hooks do Git. | [.husky/](.husky/) |
| Commitlint | Validação das mensagens de commit. | [commitlint.config.js](commitlint.config.js) |
| SonarQube Cloud | Análise estática complementar. | Integração com GitHub. |
| GitHub Actions | Automatização das verificações. | [ci.yml](.github/workflows/ci.yml) |
| OWASP Dependency Check | Análise de vulnerabilidades em dependências. | [pom.xml](pom.xml) |

O Checkstyle está configurado em modo bloqueante, com supressões justificadas para as ocorrências remanescentes.

O Spotless, previsto inicialmente, não foi adotado para evitar uma reformatação global ao final do projeto. A consistência de estilo ficou a cargo do Checkstyle e do formatador da IDE.

O PMD também não foi adotado, considerando as ferramentas de análise estática utilizadas.

**Detalhes:** [Ferramentas de Qualidade](docs/03-ferramentas.md).

## Integração contínua

O GitHub Actions foi configurado para executar verificações nas Pull Requests direcionadas à main e nos pushes realizados nessa branch.

| Job | Responsabilidade |
|---|---|
| build | Compilação, testes automatizados, Checkstyle e geração do relatório JaCoCo. |
| commitlint | Validação das mensagens de commit das Pull Requests. |

As verificações também estão configuradas no ambiente local:

| Hook | Verificação |
|---|---|
| pre-commit | Checkstyle. |
| commit-msg | Commitlint. |

Comando utilizado no job de build:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O OWASP Dependency Check é ignorado nesse fluxo. Portanto, o sucesso do build não comprova a ausência de vulnerabilidades nas dependências.

- [Workflow de integração contínua](.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

## Code smells identificados

Foram catalogados nove code smells, distribuídos entre as cinco categorias estudadas na disciplina.

| ID | Code smell | Categoria |
|---|---|---|
| CS-01 | Large Class | Inchaços |
| CS-02 | Primitive Obsession | Inchaços |
| CS-03 | Alternative Classes with Different Interfaces | Abusos de orientação a objetos |
| CS-04 | Shotgun Surgery | Impedidores de mudança |
| CS-05 | Duplicate Code | Dispensáveis |
| CS-06 | Dead Code | Dispensáveis |
| CS-07 | Comments | Dispensáveis |
| CS-08 | Inappropriate Intimacy | Acopladores |
| CS-09 | Message Chains | Acopladores |

## Principais refatorações

| Refatoração | Smells relacionados | Pull Request |
|---|---|---|
| Remoção de código morto e comentários obsoletos. | CS-06 e CS-07 | [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| Centralização das conversões nos mappers. | CS-04 e CS-05 | [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) |
| Unificação das operações de mensagens. | CS-03 e CS-05 | [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| Reorganização das responsabilidades e encapsulamento das validações. | CS-01 e CS-09 | [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) |
| Desacoplamento do ClienteController e introdução do enum Role. | CS-02 e CS-08 | [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |

As refatorações contemplaram quatro grupos de técnicas:

- Composição de métodos.
- Movimentação de recursos.
- Organização de dados.
- Simplificação de chamadas.

Todos os nove smells catalogados receberam intervenções. O Large Class foi parcialmente tratado, permanecendo uma quantidade elevada de dependências no ServicoService.

**Detalhes:** [Análise de Code Smells](docs/01-analise-de-smells.md).

## Resultados finais

### Comparação dos indicadores

| Indicador | Baseline | Resultado final |
|---|---:|---:|
| Testes automatizados | 63 | 80 |
| Cobertura de instruções | 89% | 91% |
| Cobertura de linhas | Não registrada | 91,0% |
| Cobertura de branches | 80% | 86% |
| Violações do Checkstyle antes das supressões | 34 | 13 |
| Violações não suprimidas | 34 | 0 |

O baseline corresponde ao período anterior às refatorações estruturais, após a configuração das ferramentas e a implementação dos testes de caracterização.

As violações do Checkstyle foram reduzidas de 34 para 13 durante as refatorações, representando uma redução de aproximadamente 61,8%.

As 13 violações remanescentes receberam supressões justificadas. Portanto, o resultado de zero violações não suprimidas não representa a eliminação estrutural de todas as ocorrências.

### Validação final — 01/12/2026

| Indicador | Resultado |
|---|---|
| Testes executados | 80 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Cobertura de linhas dos services | 99,3% |
| Cobertura de branches dos services | 94% |
| Cobertura dos mappers | 100% |
| Checkstyle bloqueante | Ativado |
| Violações não suprimidas | 0 |
| Resultado do build local | BUILD SUCCESS |

A cobertura de linhas superou a meta inicial de aproximadamente 50%.

### Evidências

- [Relatório inicial do Checkstyle](docs/evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Relatório final do JaCoCo](docs/evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](docs/evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](docs/evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Resultado final dos testes e build](docs/evidencias/07-validacao-final/checkstyle-terminal2.png)
- [Evidências de todas as etapas](docs/evidencias/)

## Organização do repositório

| Branch | Finalidade |
|---|---|
| `original` | Preservar a versão original do projeto. |
| `main` | Concentrar a versão refatorada. |
| `feat/*` | Configuração das ferramentas e implementação dos testes. |
| `refactor/*` | Desenvolvimento das refatorações. |
| `docs/*` | Alterações na documentação. |
| `ci/*` | Configuração da integração contínua. |
| `chore/*` | Configurações e manutenção. |

A versão original está associada ao commit:

[6c43824b5ad28168fea1ef32f2d9c9f144392468](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468).

### Convenção de commits

O projeto adota o padrão Conventional Commits, com validação pelo Commitlint no ambiente local e na integração contínua.

Exemplos:

```text
refactor: reorganiza responsabilidades
test: adiciona testes de caracterizacao
fix: corrige comportamento
docs: atualiza documentacao
chore: configura ferramentas de qualidade
ci: configura integracao continua
```

### Pull Requests e code review

As alterações foram organizadas em Pull Requests, utilizando um template com informações sobre os smells, técnicas aplicadas, testes e verificações de qualidade.

Os comentários de revisão foram classificados como bloqueantes ou não bloqueantes.

O levantamento histórico de autoria, revisões, aprovações, correções e exceções está registrado no documento de organização do repositório.

- [Template de Pull Request](.github/pull_request_template.md)
- [Histórico das Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)
- [Organização do Repositório](docs/05-repositorio.md)

## Utilização de inteligência artificial

ChatGPT e Claude foram utilizados como ferramentas de apoio nas seguintes atividades:

- Identificação e análise de code smells.
- Sugestão de técnicas de refatoração.
- Elaboração e adaptação de testes automatizados.
- Análise de erros e configuração de ferramentas.
- Elaboração da documentação técnica.

As sugestões foram avaliadas pelos integrantes por meio da inspeção do código, testes automatizados, ferramentas de qualidade e code reviews.

Os detalhes sobre as atividades, limitações e modelos utilizados estão registrados em [Ferramentas de Qualidade](docs/03-ferramentas.md).

## Limitações e escopo

O trabalho possui finalidade acadêmica e foi direcionado à melhoria da estrutura interna do backend.

Durante as refatorações, foram realizadas alterações intencionais de comportamento:

- Restrição dos papéis aos valores USER e ADMIN.
- Definição de USER como papel padrão quando o papel recebido no cadastro é nulo.
- Remoção da senha da resposta do cadastro por questões de segurança.

Permaneceram fora do escopo:

- Reestruturação completa da autenticação e autorização.
- Correção do armazenamento de senhas e demais defeitos funcionais registrados no diagnóstico.
- Implementação da exclusão efetiva de clientes.
- Padronização das diferenças de comportamento entre os endpoints de mensagens.
- Refatoração do frontend.
- Testes específicos de integração com PostgreSQL.
- Integração de um formatador automatizado ao CI.

A melhoria da cobertura e dos indicadores de qualidade não garante a ausência de defeitos ou vulnerabilidades.

As limitações devem ser consideradas antes de uma eventual utilização do sistema em produção.

**Detalhes:** [Diagnóstico Inicial](DIAGNOSTICO.md) e [CHANGELOG](CHANGELOG.md).

## Documentação

A documentação foi organizada conforme os seis blocos definidos pela disciplina.

| Documento | Conteúdo |
|---|---|
| [Diagnóstico inicial](DIAGNOSTICO.md) | Análise inicial e planejamento das refatorações. |
| [Índice da documentação](docs/README.md) | Organização dos documentos. |
| [01 — Análise de Code Smells](docs/01-analise-de-smells.md) | Catálogo, técnicas, exemplos antes e depois e resultados. |
| [02 — Cobertura de Testes](docs/02-cobertura-de-testes.md) | Estratégia de testes, cobertura e limitações. |
| [03 — Ferramentas de Qualidade](docs/03-ferramentas.md) | Ferramentas, configurações, CI e utilização de IA. |
| [04 — Arquitetura e Dependências](docs/04-arquitetura-e-dependencias.md) | Diagramas, alterações estruturais e acoplamento. |
| [05 — Organização do Repositório](docs/05-repositorio.md) | Branches, commits, PRs e code reviews. |
| [06 — Documentação do Projeto](docs/06-documentacao.md) | Instalação, execução, licença e decisões arquiteturais. |
| [Evidências](docs/evidencias/) | Relatórios e registros das refatorações. |
| [CHANGELOG](CHANGELOG.md) | Histórico das alterações seguindo Keep a Changelog. |

## Licença

Este projeto está licenciado sob a licença MIT.

A licença foi escolhida por permitir o uso, estudo, modificação e distribuição do código com poucas restrições, favorecendo a colaboração e a reutilização em projetos acadêmicos.

Devem ser preservados os avisos de autoria e os termos da licença.

Para mais informações, consulte o arquivo [LICENSE](LICENSE).