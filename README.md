# Pisciclean — Backend | Clean Code

## Sobre o projeto

O Pisciclean é um aplicativo mobile desenvolvido para auxiliar
proprietários de piscinas nos cuidados e na manutenção da água.

Por meio do aplicativo, os usuários podem enviar imagens de suas
piscinas, esclarecer dúvidas com o auxílio de inteligência
artificial, receber orientações de tratamento e solicitar
serviços de manutenção e limpeza.

Este repositório contém o backend do sistema, desenvolvido
como uma API REST, responsável pelo gerenciamento de clientes,
solicitações de serviços e histórico de conversas.

O projeto foi utilizado como objeto de estudo na disciplina
de Clean Code do curso de Engenharia de Software, com foco
na identificação de code smells, aplicação de técnicas de
refatoração e melhoria da qualidade e manutenção do código.

## Integrantes

| Integrante |
|---|
| Patricia Morais da Silva |
| Hian Rick |
| Katleen Martins |

## Objetivos da refatoração

- Identificar e analisar code smells presentes no código original.
- Aplicar técnicas de refatoração baseadas no catálogo estudado.
- Reduzir o acoplamento e a duplicação de código.
- Melhorar a organização e a separação de responsabilidades.
- Facilitar a manutenção e a compreensão do código.
- Implementar uma suíte de testes automatizados.
- Integrar ferramentas de análise e qualidade de código.
- Preservar as funcionalidades existentes durante as refatorações,
  respeitando as limitações documentadas.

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
| Java 17 | Linguagem de programação |
| Spring Boot 3.5.6 | Desenvolvimento do backend |
| Spring Web | Desenvolvimento da API REST |
| Spring Data JPA | Persistência de dados |
| Hibernate | Mapeamento objeto-relacional |
| Spring Security | Recursos de segurança |
| PostgreSQL | Banco de dados da aplicação |
| H2 | Banco de dados em memória para testes |
| Maven | Gerenciamento de dependências e build |
| Node.js e npm | Gerenciamento das ferramentas de hooks |
| React Native | Desenvolvimento do aplicativo mobile |
| Expo | Ambiente de execução do frontend |

O escopo das refatorações está concentrado no backend.
O frontend foi mantido fora do escopo de alterações.

## Arquitetura do projeto

O backend utiliza uma arquitetura organizada em camadas,
separando as responsabilidades de comunicação, regras de
negócio, persistência e representação dos dados.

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
| Controllers | Recebimento das requisições e retorno das respostas HTTP |
| Services | Processamento das regras de negócio |
| Repositories | Comunicação com o banco de dados |
| Entities | Representação das entidades do domínio |
| DTOs | Transferência de dados entre as camadas e a API |
| Mappers | Conversão entre entidades e DTOs |

Os detalhes das alterações arquiteturais estão disponíveis
na documentação de arquitetura e dependências.

## Estrutura do projeto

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
│   │   └── 00-baseline-original/
│   │       └── baseline-checkstyle.txt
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
│   │   │   │   └── enums/
│   │   │   ├── mappers/
│   │   │   ├── repositories/
│   │   │   ├── services/
│   │   │   ├── BackendPiscinaApplication.java
│   │   │   └── CorsConfig.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/
│       └── resources/
│           └── application-test.properties
├── .gitattributes
├── .gitignore
├── checkstyle.xml
├── commitlint.config.js
├── package.json
├── package-lock.json
├── pom.xml
├── mvnw
├── mvnw.cmd
├── CHANGELOG.md
└── README.md
```

## Instalação e execução

### Pré-requisitos

Para executar o projeto localmente, é necessário possuir:

- Java JDK 17;
- Git;
- PostgreSQL;
- Node.js e npm, para as ferramentas de qualidade;
- Uma IDE, como Visual Studio Code ou IntelliJ IDEA.

O projeto utiliza Maven Wrapper, portanto não é necessário
instalar o Maven separadamente.

### 1. Clonar o repositório

```bash
git clone https://github.com/HianRick/pisciclean-backend-cleancode.git
cd pisciclean-backend-cleancode
```

### 2. Selecionar a versão do projeto

Versão refatorada:

```bash
git switch main
```

Versão original:

```bash
git switch original
```

### 3. Configurar o banco de dados

Com o PostgreSQL em execução, crie um banco de dados
chamado `piscina`.

```sql
CREATE DATABASE piscina;
```

Configure as credenciais de acesso no arquivo:

`src/main/resources/application.properties`

As principais propriedades são:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/piscina
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

Substitua `SUA_SENHA` pela senha configurada no PostgreSQL
local.

Não publique credenciais pessoais no repositório.

### 4. Instalar as ferramentas de qualidade

Na versão refatorada, execute:

```bash
npm ci
```

Esse comando instala as dependências utilizadas pelo Husky
e pelo Commitlint e prepara os hooks do Git.

### 5. Executar o backend

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A API estará disponível em:

http://localhost:8080

Também é possível executar o projeto diretamente pela classe
`BackendPiscinaApplication.java` em uma IDE.

## Execução do frontend

O aplicativo mobile está disponível em um repositório separado:

[Repositório do frontend](https://github.com/patriciamrs/projeto-psciclean)

Clone o repositório:

```bash
git clone https://github.com/patriciamrs/projeto-psciclean.git
cd projeto-psciclean
```

Instale as dependências:

```bash
npm install
```

Inicie o aplicativo:

```bash
npx expo start
```

O aplicativo pode ser executado utilizando:

- Emulador Android;
- Dispositivo físico com Expo Go;
- Navegador, quando houver compatibilidade.

É necessário configurar a URL da API de acordo com o
ambiente de execução e manter o backend em funcionamento.

## Principais endpoints

| Método | Endpoint | Funcionalidade |
|---|---|---|
| POST | `/cliente` | Cadastrar cliente |
| POST | `/cliente/login` | Realizar login |
| GET | `/cliente` | Listar clientes |
| GET | `/cliente/{id}` | Consultar cliente |
| PUT | `/cliente/{id}` | Atualizar cliente |
| DELETE | `/cliente/{id}` | Solicitar exclusão de cliente |
| POST | `/servicos` | Criar solicitação de serviço |
| GET | `/servicos` | Listar solicitações |
| GET | `/servicos/cliente/{idCliente}` | Listar serviços de um cliente |
| PATCH | `/servicos/{id}/status` | Atualizar status |
| PATCH | `/servicos/{id}/concluido` | Atualizar conclusão |
| POST | `/mensagens` | Registrar mensagem |

As operações relacionadas ao histórico do chatbot também
são disponibilizadas pelos controllers de conversas e
mensagens.

## Testes automatizados

A suíte de testes foi desenvolvida utilizando JUnit 5,
Mockito e AssertJ.

Foram implementados testes de caracterização para registrar
o comportamento existente antes das refatorações, além de
testes adicionais para validar as alterações realizadas.

Os testes utilizam o H2 como banco de dados em memória,
permitindo sua execução sem a necessidade de uma instância
do PostgreSQL ativa.

### Executar todos os testes

Windows:

```powershell
.\mvnw.cmd clean test
```

Linux ou macOS:

```bash
./mvnw clean test
```

### Executar testes e gerar relatório de cobertura

Windows:

```powershell
.\mvnw.cmd clean test jacoco:report
```

Linux ou macOS:

```bash
./mvnw clean test jacoco:report
```

O relatório de cobertura é disponibilizado em:

`target/site/jacoco/index.html`

### Executar testes de uma classe específica

```powershell
.\mvnw.cmd test "-Dtest=ClienteServiceTest"
```

## Ferramentas de qualidade

| Ferramenta | Finalidade | Configuração |
|---|---|---|
| Checkstyle | Verificação de padrões de código | `checkstyle.xml` e `pom.xml` |
| JUnit 5 | Execução de testes automatizados | `pom.xml` |
| Mockito | Simulação de dependências nos testes | `pom.xml` |
| AssertJ | Validação dos resultados dos testes | `pom.xml` |
| JaCoCo | Medição de cobertura de testes | `pom.xml` |
| Husky | Gerenciamento dos hooks do Git | `.husky/` |
| Commitlint | Validação das mensagens de commit | `commitlint.config.js` |
| SonarQube Cloud | Análise estática de código | Integração com GitHub |
| OWASP Dependency Check | Análise de vulnerabilidades em dependências | `pom.xml` |
| GitHub Actions | Automação da execução dos testes e verificações de qualidade | `.github/workflows/ci.yml` |

### Executar Checkstyle

Windows:

```powershell
.\mvnw.cmd checkstyle:check
```

Linux ou macOS:

```bash
./mvnw checkstyle:check
```

### Gerar relatório HTML do Checkstyle

```powershell
.\mvnw.cmd checkstyle:checkstyle
```

O relatório é disponibilizado em:

`target/reports/checkstyle.html`

### Executar a validação de qualidade

Windows:

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
```

Linux ou macOS:

```bash
./mvnw clean test jacoco:report checkstyle:check
```

## Code smells identificados

Durante a análise inicial, foram identificados nove code
smells, distribuídos entre as cinco categorias estudadas
na disciplina.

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

As evidências, técnicas aplicadas e comparações entre
os trechos originais e refatorados estão disponíveis na
documentação detalhada.

## Principais refatorações realizadas

| Refatoração | Smells relacionados |
|---|---|
| Remoção de código morto e comentários desnecessários | CS-06 e CS-07 |
| Centralização das conversões nos mappers | CS-04 e CS-05 |
| Unificação das operações de mensagens | CS-03 |
| Reorganização das responsabilidades dos services | CS-01 e CS-09 |
| Desacoplamento do ClienteController e criação do enum Role | CS-02 e CS-08 |

As alterações foram desenvolvidas de maneira incremental,
utilizando branches específicas, pull requests e testes
automatizados.

## Resultados das refatorações

| Indicador | Antes | Após as refatorações |
|---|---:|---:|
| Violações do Checkstyle | 34 | 13 |
| Cobertura de instruções | 89% | 91% |
| Cobertura de branches | 80% | 86% |
| Cobertura de instruções dos services | — | 99% |
| Cobertura de branches dos services | — | 94% |

Os resultados demonstram uma redução de aproximadamente
61,8% nas violações identificadas pelo Checkstyle, além
do aumento da cobertura de testes.

As medições iniciais correspondem ao código anterior às
refatorações, após a preparação das ferramentas e dos
testes de caracterização.

Os relatórios e as capturas de tela utilizados para
comprovar os resultados estão disponíveis em:

[Evidencências das refatorações](docs/evidencias/)

## Organização do repositório

| Branch | Finalidade |
|---|---|
| `original` | Versão original e congelada do projeto |
| `main` | Versão refatorada |
| `refactor/*` | Desenvolvimento das refatorações |
| `docs/*` | Alterações na documentação, quando utilizadas |

A versão original está associada ao commit:

[6c43824b5ad28168fea1ef32f2d9c9f144392468](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)

### Convenção de commits

O projeto utiliza o padrão Conventional Commits para
padronizar as mensagens de commit.

Exemplos:

```text
feat: adiciona funcionalidade
fix: corrige comportamento
refactor: reorganiza responsabilidades
test: adiciona testes de caracterizacao
docs: atualiza documentacao
chore: configura ferramentas de qualidade
```

### Pull requests e code review

As alterações são organizadas em pull requests, utilizando
um template que identifica os smells relacionados, as
técnicas aplicadas, os testes e as verificações de qualidade.

Os comentários de revisão são classificados como:

- [BLOQUEANTE]: alteração necessária antes do merge.
- [NÃO BLOQUEANTE]: sugestão de melhoria que não impede
  a aprovação.

[Template de Pull Request](.github/pull_request_template.md)

[Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

## Utilização de inteligência artificial

Ferramentas de inteligência artificial, como ChatGPT e
Claude, foram utilizadas como apoio durante o desenvolvimento
do trabalho.

As principais atividades incluem:

- Apoio na identificação e análise de code smells.
- Sugestão de técnicas de refatoração.
- Auxílio na elaboração de testes automatizados.
- Análise de erros e resultados das ferramentas de qualidade.
- Apoio na elaboração da documentação técnica.

As sugestões foram avaliadas pelos integrantes por meio da
inspeção do código, execução dos testes automatizados e
análise dos relatórios de qualidade.

Os detalhes sobre os modelos utilizados, as limitações
encontradas e o processo de revisão estão disponíveis na
documentação de ferramentas.

## Limitações e escopo

O objetivo deste trabalho é melhorar a estrutura interna
e a qualidade do código, evitando alterações desnecessárias
nas funcionalidades existentes.

Durante o processo de code review, foi corrigida a exposição
da senha na resposta do cadastro de clientes, por meio da
separação dos DTOs de entrada e saída.

Alguns defeitos funcionais e problemas de segurança
relacionados ao armazenamento de senhas, autenticação,
autorização e exclusão de clientes permanecem fora
do escopo das refatorações.

Esses problemas estão documentados e devem ser tratados
antes de uma eventual utilização do sistema em produção.

A adoção do enum Role também restringiu os valores aceitos
para os papéis dos clientes, conforme documentado nas
refatorações.

O projeto possui finalidade acadêmica.

## Documentação

A documentação das refatorações está organizada conforme
os seis blocos definidos para a apresentação final.

| Documento | Conteúdo |
|---|---|
| [Diagnóstico inicial](DIAGNOSTICO.md) | Análise inicial e planejamento |
| [Índice da documentação](docs/README.md) | Organização dos documentos |
| [01 - Análise de smells](docs/01-analise-de-smells.md) | Identificação e refatoração dos smells |
| [02 - Cobertura de testes](docs/02-cobertura-de-testes.md) | Testes, cobertura e resultados |
| [03 - Ferramentas](docs/03-ferramentas.md) | Ferramentas de qualidade e uso de IA |
| [04 - Arquitetura e dependências](docs/04-arquitetura-e-dependencias.md) | Alterações estruturais e acoplamento |
| [05 - Repositório](docs/05-repositorio.md) | Branches, commits, PRs e revisões |
| [06 - Documentação](docs/06-documentacao.md) | Instalação, documentação e licença |
| [Evidências](docs/evidencias/) | Relatórios e registros das refatorações |
| [Changelog](CHANGELOG.md) | Histórico das alterações realizadas |

## Licença

Este projeto está licenciado sob a licença MIT.

A licença foi escolhida por permitir o uso, estudo,
modificação e distribuição do código, mantendo os avisos
de autoria e os termos da licença.

Para mais informações, consulte o arquivo [LICENSE](LICENSE).
