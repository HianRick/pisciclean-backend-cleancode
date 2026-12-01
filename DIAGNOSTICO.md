# Projeto Final — Clean Code

## Diagnóstico Inicial e Plano de Refatoração do Pisciclean (Backend)

**Projeto:** Pisciclean — API de Assistência para Manutenção e Limpeza de Piscinas  
**Integrantes:** Patricia Morais, Hian Rick e Katleen Martins  
**Repositório do frontend:** https://github.com/patriciamrs/projeto-psciclean  
**Repositório original do backend:** https://github.com/Katleenmm/backend-piscina  
**Repositório do trabalho de Clean Code:** https://github.com/HianRick/pisciclean-backend-cleancode  
**Versão original (branch `original`):** commit `6c43824b5ad28168fea1ef32f2d9c9f144392468` (03/12/2025 — "Update README.md")

Este documento apresenta o diagnóstico inicial, o planejamento das refatorações e os ajustes realizados durante a execução do trabalho. As informações da versão original foram preservadas para permitir a comparação com os resultados finais.

## 1. Descrição do software

O Pisciclean é um aplicativo mobile para auxiliar proprietários de piscinas nos cuidados e na manutenção da água.

Este trabalho trata do backend do sistema: uma API REST em Spring Boot responsável pelo cadastro e autenticação de clientes, pelo registro e acompanhamento de solicitações de serviços presenciais e pelo armazenamento do histórico de conversas do chatbot, utilizado para gerar um resumo anexado à solicitação de serviço.

### 1.1 Principais funcionalidades

- **Cadastro e autenticação:** criação de contas e login de clientes (`POST /cliente`, `POST /cliente/login`).
- **Gerenciamento de conta:** consulta, edição e remoção de clientes (`GET/PUT/DELETE /cliente/{id}`).
- **Solicitação de serviços:** criação de solicitações de atendimento presencial, com resumo opcional da conversa com o chatbot (`POST /servicos`).
- **Consulta de solicitações:** listagem geral e por cliente (`GET /servicos`, `GET /servicos/cliente/{idCliente}`).
- **Atualização de status:** alteração do status entre `PENDENTE`, `AGENDADO` e `CONCLUIDO` (`PATCH /servicos/{id}/status`, `PATCH /servicos/{id}/concluido`).
- **Histórico do chat:** criação de conversas e registro de mensagens com texto e imagem (`/conversas/...`, `/mensagens`).
- **Perfis de acesso:** diferenciação entre clientes e administradores pelo campo `role`.

As limitações relacionadas ao funcionamento dessas operações estão registradas na seção 8.4.

### 1.2 Stack tecnológica original

| Camada ou finalidade | Tecnologia |
|---|---|
| Linguagem | Java 17 |
| Framework | Spring Boot 3.5.6 (Spring Web) |
| Persistência | Spring Data JPA / Hibernate |
| Banco de dados | PostgreSQL (driver 42.6.0) |
| Segurança | Spring Security (BCrypt e rotas liberadas com `permitAll`) |
| Build e dependências | Maven Wrapper |
| Testes | Spring Boot Starter Test (JUnit 5, Mockito e AssertJ), sem testes unitários implementados |
| Cliente da API | React Native / Expo |

O escopo do trabalho concentra-se no backend. O aplicativo mobile permaneceu fora das refatorações estruturais realizadas neste repositório.

### 1.3 Contagem de linhas de código — cloc

A medição inicial considerou os arquivos Java presentes em `src/main/java` da versão original, excluindo linhas em branco, comentários, testes, arquivos gerados, dependências e lockfiles.

| Pacote | Arquivos | Linhas de código |
|---|---:|---:|
| `services` | 4 | 330 |
| `entities` (inclui SecurityConfig e enums) | 6 | 241 |
| `controllers` | 4 | 197 |
| `dtos` | 11 | 160 |
| `mappers` | 4 | 125 |
| `repositories` | 4 | 35 |
| Pacote principal | 2 | 30 |
| **Total** | **35** | **1.118** |

A contagem corresponde à versão original, anterior à implementação dos testes de caracterização e às refatorações.

O total de 1.118 linhas supera a faixa de 400 a 800 linhas indicada nas orientações. O escopo foi apresentado na Entrega 01 com essa medição e aprovado pelo professor.

Saída do cloc (v2.12), executado sobre `src/main/java` do commit `6c43824`:

```text
Language    files   blank   comment   code
Java           35     304        20   1118
```

Evidências: [saída do cloc](docs/evidencias/00-baseline-original/cloc-original.txt) · [print da execução](docs/evidencias/00-baseline-original/cloc-original.png)

## 2. Baseline — estado anterior à refatoração

### 2.1 Diagnóstico inicial

| Indicador | Situação original | Ação planejada |
|---|---|---|
| Cobertura de testes | Apenas o teste `contextLoads()`, dependente do PostgreSQL. Ausência de testes unitários. | Implementar testes de caracterização e configurar JaCoCo. |
| Avisos e erros de linter | Não mensurados. | Configurar Checkstyle e registrar a primeira execução. |
| Complexidade | Não mensurada. | Avaliar regras e ferramentas de complexidade ciclomática. |
| Comportamento das funcionalidades | Endpoints identificados por inspeção do código e chamadas do aplicativo. | Validar os comportamentos antes das refatorações. |
| Dependências | Listadas no pom.xml, com arquivos e componentes sem utilização identificados. | Revisar dependências e remover elementos desnecessários. |

A ausência de testes unitários na versão original não representa uma medição efetiva de 0% de cobertura geral do código.

### 2.2 Baseline medido

Após a configuração das ferramentas de qualidade e a implementação dos testes de caracterização, foram realizadas as medições anteriores às refatorações estruturais.

| Indicador | Resultado inicial |
|---|---:|
| Violações do Checkstyle | 34 |
| Cobertura de instruções | 89% |
| Cobertura de branches | 80% |
| Quantidade de testes automatizados | 63 |
| Cobertura de linhas | Não registrada |
| Complexidade ciclomática | Não mensurada separadamente |

Comandos utilizados:

```powershell
.\mvnw.cmd clean test jacoco:report checkstyle:check
.\mvnw.cmd checkstyle:checkstyle
```

A cobertura foi medida após a implementação dos testes de caracterização, não correspondendo à cobertura da versão original sem esses testes.

Não foi realizada uma medição específica de complexidade ciclomática utilizando o PMD.

**Evidências:**

- [Relatório inicial do Checkstyle](docs/evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Evidências das medições iniciais](docs/evidencias/01-antes-das-refatoracoes/)

## 3. Catálogo inicial de code smells

Foram identificados nove code smells, contemplando as cinco categorias estudadas no Tópico 10 da disciplina.

As localizações abaixo correspondem ao código original.

| ID | Code smell | Categoria | Localização original | Evidência e impacto |
|---|---|---|---|---|
| CS-01 | Large Class | Inchaços (Bloaters) | `services/ServicoService.java:20-145` | O serviço depende de cinco componentes e concentra criação de solicitações, validação de conversas, atualização de status e geração de resumos. |
| CS-02 | Primitive Obsession | Inchaços (Bloaters) | `entities/Cliente.java:18`; `services/ClienteService.java:48`; `dtos/ClienteDTO.java:11` | O papel do cliente é representado por uma String livre, permitindo valores inválidos e comparações repetidas. |
| CS-03 | Alternative Classes with Different Interfaces | Abusos de orientação a objetos (Object-Orientation Abusers) | `services/MensagemService.java:32-48`; `services/ConversaService.java:78-106` | Duas classes criam e listam mensagens com assinaturas e validações distintas, gerando duplicação de responsabilidades. |
| CS-04 | Shotgun Surgery | Impedidores de mudança (Change Preventers) | `services/ConversaService.java:49-54,68-73`; `mappers/ServicoMapper.java:16-21`; `mappers/ConversaMapper.java:15-21` | A conversão de Cliente para ClienteOutputDTO é repetida em quatro pontos, apesar da existência do ClienteMapper. |
| CS-05 | Duplicate Code | Dispensáveis (Dispensables) | `services/ConversaService.java:94-105,119-129,82-84,112-114`; `services/ServicoService.java:79-81` | Duplicação das conversões de mensagens, tratamento de imagens em Base64 e validações de propriedade das conversas. |
| CS-06 | Dead Code | Dispensáveis (Dispensables) | `services/ServicoService.java:123-129`; `services/ClienteService.java:41-52,76-83`; `entities/SecurityConfig.java:14-19`; `services/ConversaService.java:24` | Métodos, classes, imports e dependências sem utilização dificultam a compreensão do código. |
| CS-07 | Comments | Dispensáveis (Dispensables) | `services/ServicoService.java:49,57,72,96,103-104,112,123`; `services/ConversaService.java:25,31,36`; `dtos/ServicoDTO.java:10,19,30,40` | Comentários obsoletos e relacionados ao histórico de alterações, em vez da intenção do código. |
| CS-08 | Inappropriate Intimacy | Acopladores (Couplers) | `controllers/ClienteController.java:26,49,70-79` | O controller acessa diretamente o repository e utiliza a entidade Cliente nas requisições e respostas, expondo detalhes da persistência. |
| CS-09 | Message Chains | Acopladores (Couplers) | `services/ConversaService.java:82,112`; `services/ServicoService.java:79`; `mappers/ConversaMapper.java:16-19` | A navegação por `conversa.getCliente().getIdCliente()` expõe a estrutura interna das entidades aos demais componentes. |

### 3.1 Distribuição por categoria

| Categoria | Quantidade |
|---|---:|
| Inchaços | 2 |
| Abusos de orientação a objetos | 1 |
| Impedidores de mudança | 1 |
| Dispensáveis | 3 |
| Acopladores | 2 |
| **Total** | **9** |

Os exemplos de código antes e depois estão disponíveis em [Análise de Code Smells](docs/01-analise-de-smells.md).

## 4. Plano de refatoração

### 4.1 CS-01 — Large Class

**Problema:** o ServicoService concentra diferentes responsabilidades, incluindo criação de solicitações, validação de conversas, atualização de status e geração de resumos.

**Proposta:** utilizar Extract Method, Extract Class e Move Method para dividir as responsabilidades, transferindo a geração de resumos para um componente específico. Substituir números mágicos por constantes simbólicas.

### 4.2 CS-02 — Primitive Obsession

**Problema:** os papéis dos clientes são representados por strings, permitindo valores inválidos.

**Proposta:** aplicar Replace Type Code with Class, utilizando o enum Role e preservando a representação textual na persistência e no JSON.

### 4.3 CS-03 — Alternative Classes with Different Interfaces

**Problema:** MensagemService e ConversaService possuem operações semelhantes, com nomes, parâmetros e validações diferentes.

**Proposta:** utilizar Move Method, Rename Method e Introduce Parameter Object para centralizar as operações de mensagens no MensagemService e padronizar suas entradas.

### 4.4 CS-04 — Shotgun Surgery

**Problema:** a conversão de Cliente para ClienteOutputDTO é realizada manualmente em diferentes classes.

**Proposta:** centralizar as conversões nos mappers, utilizando Move Method, Inline Method quando aplicável e reutilização dos métodos existentes.

### 4.5 CS-05 — Duplicate Code

**Problema:** conversões de mensagens e validações de propriedade das conversas são repetidas em diferentes métodos.

**Proposta:** aplicar Extract Method, reutilizar MensagemMapper e avaliar a consolidação dos fragmentos condicionais duplicados.

### 4.6 CS-06 e CS-07 — Dead Code e Comments

**Problema:** presença de métodos, classes, imports, dependências sem utilização e comentários obsoletos.

**Proposta:** utilizar Remove Dead Code e Remove Parameter, além de melhorar a nomenclatura e organização dos métodos, mantendo somente comentários relevantes.

### 4.7 CS-08 — Inappropriate Intimacy

**Problema:** o ClienteController acessa diretamente o repository e utiliza a entidade de persistência nas operações de cadastro e autenticação.

**Proposta:** aplicar Move Method para transferir as operações ao ClienteService e utilizar DTOs específicos para representar os dados recebidos e retornados pela API.

### 4.8 CS-09 — Message Chains

**Problema:** os serviços navegam diretamente pela estrutura interna da entidade Conversa para verificar sua propriedade.

**Proposta:** aplicar Hide Delegate, criando o método `pertenceAo` na entidade Conversa.

## 5. Etapas previstas de refatoração

O planejamento inicial considerou a seguinte organização:

| Etapa | Objetivo | Técnicas previstas |
|---|---|---|
| 1 — Rede de segurança | Criar testes de caracterização antes das alterações. | Testes com JUnit e Mockito. |
| 2 — Organização das funções | Dividir responsabilidades e remover código morto. | Extract Method e Remove Dead Code. |
| 3 — Movimentação de recursos | Centralizar conversões, operações de mensagens e regras de negócio. | Move Method e Extract Class. |
| 4 — Organização de dados | Introduzir enum Role e constantes simbólicas. | Replace Type Code with Class e Replace Magic Number with Symbolic Constant. |
| 5 — Simplificação de condicionais | Centralizar verificações repetidas de propriedade e avaliar regras de status. | Extract Method, Guard Clauses e consolidação de condicionais. |
| 6 — Simplificação de chamadas | Revisar listas de parâmetros e nomenclaturas. | Introduce Parameter Object e Rename Method. |

O planejamento previa a preservação dos comportamentos existentes, utilizando testes de caracterização para identificar possíveis regressões.

Nem todas as técnicas propostas inicialmente foram aplicadas. As técnicas efetivamente utilizadas estão registradas no documento [Análise de Code Smells](docs/01-analise-de-smells.md).

## 6. Pull Requests previstas e realizadas

### 6.1 Planejamento inicial

| PR prevista | Objetivo | Smells relacionados |
|---|---|---|
| PR 01 | Configurar ferramentas de qualidade, incluindo Checkstyle, Spotless, JaCoCo, Husky, Commitlint e template de PR. | — |
| PR 02 | Configurar a integração contínua. | — |
| PR 03 | Implementar testes de caracterização. | — |
| PR 04 | Remover código morto e comentários obsoletos. | CS-06 e CS-07 |
| PR 05 | Centralizar conversões nos mappers. | CS-04 e CS-05 |
| PR 06 | Unificar as operações de mensagens. | CS-03 |
| PR 07 | Reorganizar as responsabilidades do serviço de solicitações. | CS-01 e CS-09 |
| PR 08 | Desacoplar o controller e introduzir o enum Role. | CS-02 e CS-08 |
| PR 09 | Atualizar a documentação. | — |

Cada Pull Request deveria apresentar os objetivos, modificações, smells relacionados, técnicas utilizadas, testes e evidências de qualidade.

### 6.2 Ajustes no planejamento

Durante a execução, a ordem e a distribuição das PRs foram reorganizadas para considerar as dependências entre as alterações e a necessidade de estabelecer uma rede de testes antes das refatorações estruturais.

| Atividade | PR realizada | Situação |
|---|---|---|
| Diagnóstico inicial | [#1](https://github.com/HianRick/pisciclean-backend-cleancode/pull/1) | Integrada |
| Configuração das ferramentas | [#2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2) | Integrada |
| Testes de caracterização | [#3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3), [#4](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4), [#5](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5) e [#6](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6) | Integradas |
| Dead Code e Comments | [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Integrada |
| Centralização dos mappers | [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Integrada |
| Unificação das mensagens | [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Integrada |
| Large Class e Message Chains | [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Integrada |
| Primitive Obsession e Inappropriate Intimacy | [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Integrada |
| README e diagnóstico | [#12](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12) e [#13](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13) | Integradas |
| Documentação inicial e recuperação | [#14](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14) e [#17](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17) | Integrada à main pelo PR #17 |
| Integração contínua | [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Integrada |
| Supressões justificadas do Checkstyle | [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Integrada |
| Checkstyle bloqueante | Branch `chore/016-checkstyle-bloqueante` | Implementado e validado |

### 6.3 Branches das refatorações estruturais

| Branch | Smells relacionados |
|---|---|
| `refactor/007-dead-code-comments` | CS-06 e CS-07 |
| `refactor/008-centraliza-mappers` | CS-04 e CS-05 |
| `refactor/009-unifica-mensagens` | CS-03 e CS-05 |
| `refactor/010-servico-responsabilidades` | CS-01 e CS-09 |
| `refactor/011-desacopla-controller` | CS-02 e CS-08 |

As cinco etapas estruturais contemplaram os nove code smells identificados no diagnóstico.

As informações sobre autoria, revisores, aprovações, datas e evidências estão disponíveis em [Organização do Repositório](docs/05-repositorio.md).

## 7. Ferramentas utilizadas

| Ferramenta | Finalidade | Situação final |
|---|---|---|
| Checkstyle | Verificar padrões de código e nomenclatura. | Implementado e bloqueante |
| PMD | Análise estática complementar e medição de complexidade. | Previsto, não adotado |
| Spotless / google-java-format | Automatizar a formatação do código. | Previsto, não adotado |
| JUnit 5 | Implementar e executar testes automatizados. | Implementado |
| Mockito | Simular dependências nos testes unitários. | Implementado |
| AssertJ | Validar os resultados dos testes. | Implementado |
| JaCoCo | Medir a cobertura de código. | Implementado |
| H2 | Disponibilizar banco de dados em memória para os testes. | Implementado |
| GitHub Actions | Automatizar lint, testes, cobertura e validação de commits. | Implementado |
| Husky | Gerenciar os hooks do Git. | Implementado |
| Commitlint | Validar mensagens de commit. | Implementado no hook e no CI |
| SonarQube Cloud | Realizar análise estática complementar nas PRs. | Utilizado |
| OWASP Dependency Check | Analisar vulnerabilidades nas dependências. | Configurado, sem execução comprovada |
| Formatador da IDE | Auxiliar na formatação do código. | Utilizado |
| Postman / requisições HTTP | Validar manualmente os endpoints. | Validado em 01/12/2026 com requisições HTTP (curl) nas duas versões ([original](docs/evidencias/09-validacao-manual/validacao-original.txt) e [refatorada](docs/evidencias/09-validacao-manual/validacao-refatorada.txt)) |
| ChatGPT e Claude | Auxiliar na análise, refatoração, testes e documentação. | Utilizados |

### 7.1 Alterações nas ferramentas previstas

**PMD:** não foi adotado, considerando a utilização do Checkstyle e do SonarQube Cloud para as análises estáticas realizadas no projeto. Não foi produzida uma medição independente de complexidade ciclomática pelo PMD.

**Spotless:** o Spotless, utilizando google-java-format, foi previsto no diagnóstico, mas não foi adotado. Aplicá-lo ao fim do projeto reformataria os arquivos Java, gerando um diff amplo sem relação direta com as refatorações e dificultando a revisão das PRs. A consistência de estilo ficou a cargo do Checkstyle e do formatador da IDE.

**H2:** foi incluído durante o desenvolvimento para permitir a execução do teste de contexto sem depender de uma instância externa do PostgreSQL.

**Checkstyle:** inicialmente utilizado em modo não bloqueante, passou a operar em modo bloqueante após as refatorações e a configuração das supressões justificadas.

Os detalhes das versões, configurações e evidências estão disponíveis em [Ferramentas de Qualidade](docs/03-ferramentas.md).

## 8. Riscos, limitações e escopo da refatoração

### 8.1 Riscos identificados

| Risco | Descrição | Medida preventiva |
|---|---|---|
| Alterações no comportamento | Possibilidade de regressões nas funcionalidades existentes. | Implementar testes de caracterização e executá-los durante as refatorações. |
| Contrato com o aplicativo | Alterações em rotas, campos ou respostas podem afetar o frontend. | Preservar os contratos sempre que possível e documentar alterações intencionais. |
| Autenticação | A movimentação das operações de login e cadastro pode alterar comportamentos existentes. | Proteger os comportamentos com testes e justificar eventuais correções. |
| Persistência | Alterações nas entidades podem afetar o esquema do banco de dados. | Preservar nomes de tabelas, colunas e relacionamentos. |
| Dependência do banco nos testes | O teste de contexto originalmente dependia do PostgreSQL. | Utilizar Mockito e um perfil de testes com H2. |
| Supressões do linter | Exceções por arquivo e regra podem ocultar novas ocorrências. | Documentar as justificativas e revisar as supressões durante a manutenção. |

### 8.2 Limitações

- **Cobertura parcial de testes:** a meta inicial foi atingir aproximadamente 50% de cobertura, priorizando a camada de serviços. A validação final alcançou 91,0% de cobertura de linhas, mas algumas áreas permanecem parcialmente cobertas.

- **Funcionalidades não consumidas pelo aplicativo:** os endpoints de conversas e mensagens não são utilizados pela versão do frontend descrita no diagnóstico. A validação manual completa desses endpoints permanece sem comprovação registrada.

- **Dependências externas:** os testes unitários utilizam Mockito, enquanto o teste de contexto utiliza H2. A suíte não contempla testes específicos de integração com PostgreSQL.

- **Complexidade:** não foi realizada uma medição independente e global da complexidade ciclomática.

- **Segurança:** as refatorações não contemplaram uma revisão completa da autenticação, autorização e armazenamento de credenciais.

- **Formatação automática:** não foi implementado um formatador automatizado integrado ao Maven ou ao CI.

### 8.3 O que ficou fora do escopo

| Área | Delimitação |
|---|---|
| Frontend | O aplicativo React Native não foi refatorado neste trabalho. |
| Banco de dados | Não foram planejadas alterações nas tabelas, colunas ou relacionamentos do PostgreSQL. |
| Contrato da API | Foi priorizada a preservação das rotas, campos e códigos HTTP, com exceção das alterações intencionais documentadas. |
| Funcionalidades | Não foram planejadas novas funcionalidades. |
| Segurança | A reestruturação completa da autenticação e autorização permaneceu fora do escopo. |
| Arquitetura | A arquitetura em camadas foi mantida, com reorganização interna dos componentes. |

### 8.4 Defeitos observados durante o diagnóstico

Os problemas abaixo não foram classificados como code smells, mas foram identificados durante a análise da versão original.

| Defeito | Localização original | Efeito | Situação final |
|---|---|---|---|
| Senha armazenada em texto puro no cadastro e utilizando BCrypt na edição. | `ClienteController.java:49,77`; `ClienteService.java:59` | A autenticação apresenta inconsistências após a alteração da senha. | Fora do escopo |
| `deleteCliente` não remove o cliente. | `ClienteService.java:70-75` | O endpoint informa sucesso sem realizar a exclusão. | Fora do escopo |
| Cadastro devolve a entidade completa. | `ClienteController.java:78` | A resposta inclui a senha do cliente. | Corrigido no PR #11 |
| Campos login e role invertidos na resposta de autenticação. | `ClienteController.java` | Os valores são retornados em campos incorretos. | Fora do escopo |
| Ausência de restrição para cadastro de administradores. | `ClienteController.java` | O cliente pode informar o papel ADMIN durante o cadastro. | Fora do escopo |
| Inconsistência nas validações das operações de mensagens. | `ConversaService.java` e `MensagemService.java` | As validações e o tratamento de imagens variam conforme o endpoint. | Comportamento preservado |

Os defeitos que permaneceram fora do escopo foram registrados como limitações conhecidas, não sendo apresentados como problemas corrigidos.

### 8.5 Alterações intencionais de comportamento

Embora o objetivo das refatorações tenha sido preservar o comportamento existente, algumas alterações pontuais foram realizadas e documentadas.

| Alteração | Justificativa | Evidência |
|---|---|---|
| Introdução do enum Role. | Restringir os papéis aos valores USER e ADMIN. | [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |
| Utilização de USER como valor padrão quando o papel é nulo. | Estabelecer um comportamento padrão para o cadastro. | Testes do ClienteService |
| Remoção da senha da resposta do cadastro. | Corrigir a exposição de uma informação sensível mediante a separação dos DTOs de entrada e saída. | [Commit 140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4) |

A remoção da senha da resposta do cadastro foi realizada durante o code review do PR #11, após um comentário bloqueante.

Essa correção não representa a solução dos demais problemas relacionados à autenticação ou ao armazenamento das credenciais.

## 9. Resultados após as refatorações

### 9.1 Situação dos code smells

| ID | Code smell | Resultado |
|---|---|---|
| CS-01 | Large Class | Parcialmente tratado mediante extração de responsabilidades do ServicoService. |
| CS-02 | Primitive Obsession | Tratado mediante introdução do enum Role. |
| CS-03 | Alternative Classes with Different Interfaces | Tratado mediante centralização das operações de mensagens. |
| CS-04 | Shotgun Surgery | Tratado mediante centralização das conversões nos mappers. |
| CS-05 | Duplicate Code | Tratado nos pontos de conversão e validação identificados. |
| CS-06 | Dead Code | Tratado mediante remoção dos elementos sem utilização identificados. |
| CS-07 | Comments | Tratado mediante remoção dos comentários obsoletos catalogados. |
| CS-08 | Inappropriate Intimacy | Tratado mediante desacoplamento do ClienteController e utilização de DTOs. |
| CS-09 | Message Chains | Tratado nos pontos de validação mediante encapsulamento na entidade Conversa. |

Todos os nove smells catalogados receberam intervenções, sendo oito considerados eliminados nos pontos tratados e um parcialmente tratado.

Essa classificação está limitada às ocorrências identificadas e às intervenções documentadas, não representando uma garantia de ausência de outros code smells no sistema.

### 9.2 Grupos de técnicas aplicados

| Grupo do Tópico 11 | Técnicas utilizadas |
|---|---|
| Composição de métodos | Extract Method |
| Movimentação de recursos | Move Method, Extract Class e Hide Delegate |
| Organização de dados | Replace Type Code with Class e Replace Magic Number with Symbolic Constant |
| Simplificação de chamadas | Rename Method, Remove Parameter e Introduce Parameter Object |

Foram contemplados quatro grupos de técnicas de refatoração.

### 9.3 Evolução dos indicadores

| Etapa | Violações Checkstyle | Cobertura de instruções | Cobertura de branches |
|---|---:|---:|---:|
| Baseline | 34 | 89% | 80% |
| Dead Code e Comments | 22 | 90% | 82% |
| Centralização dos mappers | 22 | 89% | 83% |
| Unificação dos serviços | 20 | 90% | 86% |
| Large Class e Message Chains | 15 | 90% | 86% |
| Primitive Obsession e Inappropriate Intimacy | 13 | 91% | 86% |
| Validação final com supressões | 0 não suprimidas | 91% | 86% |

### 9.4 Violações remanescentes e supressões

Após as refatorações estruturais, permaneceram 13 violações do Checkstyle.

| Componente | Violações | Justificativa |
|---|---:|---|
| `Mensagem.java` | 8 | Preservação dos contratos de persistência e comunicação da API. |
| Repositories | 3 | Convenções de consultas derivadas do Spring Data JPA. |
| `ServicoDTO.java` | 1 | Preservação da estrutura de representação dos dados. |
| `ServicoService.java` | 1 | Manutenção da injeção explícita das dependências necessárias. |
| **Total** | **13** | |

As supressões foram configuradas no [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16), por meio do arquivo [checkstyle-suppressions.xml](checkstyle-suppressions.xml).

As exceções foram delimitadas por arquivos e regras, podendo abranger futuras ocorrências das mesmas regras nos componentes relacionados.

Após a integração das supressões, o Checkstyle foi ativado em modo bloqueante.

A redução de 34 para 13 violações, equivalente a aproximadamente 61,8%, corresponde às melhorias obtidas durante as refatorações.

O resultado de zero violações não suprimidas decorre também da configuração das exceções justificadas, não representando a eliminação estrutural das 13 ocorrências remanescentes.

## 10. Validação final

A validação final foi realizada em 01/12/2026, utilizando:

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

### 10.1 Resultados obtidos

| Indicador | Baseline | Resultado final |
|---|---:|---:|
| Testes automatizados | 63 | 80 |
| Cobertura de instruções | 89% | 91% |
| Cobertura de linhas | Não registrada | 91,0% |
| Cobertura de branches | 80% | 86% |
| Violações antes das supressões | 34 | 13 |
| Violações não suprimidas | 34 | 0 |

| Indicador complementar | Resultado |
|---|---|
| Classes de teste | 10 |
| Testes executados com sucesso | 80 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Redução de violações por refatoração | 61,8% |
| Checkstyle bloqueante | Ativado |
| Integração contínua | Implementada |
| Spotless | Não adotado, com justificativa |
| Tempo do build local | 13,339 segundos |
| Resultado | BUILD SUCCESS |

A cobertura final de linhas superou a meta inicial de aproximadamente 50%.

O resultado do build comprova o sucesso das verificações executadas localmente. O OWASP Dependency Check foi ignorado nessa execução, não sendo possível afirmar a ausência de vulnerabilidades nas dependências.

A cobertura e os indicadores do linter não garantem a ausência de defeitos funcionais ou de segurança.

### 10.2 Conferências complementares

Conferidos em 01/12/2026:

- Proteção das branches original e main: confirmada ([05 §8](docs/05-repositorio.md)).
- Checks obrigatórios antes do merge: Build, testes e Checkstyle e Commitlint ([05 §8.2](docs/05-repositorio.md)).
- Execuções do GitHub Actions e Quality Gates do SonarQube Cloud: aprovados ([03 §7 e §8](docs/03-ferramentas.md)).
- Modelos de inteligência artificial: registrados em [03 §10.1](docs/03-ferramentas.md).
- Levantamento de autorias, revisões e commits: atualizado para as PRs #1 a #22 ([05 §4, §6 e §9](docs/05-repositorio.md)).
- Validação manual das funcionalidades: a versão original (branch `original`) e a refatorada (`main`) foram executadas lado a lado, com bancos PostgreSQL separados, e receberam a mesma sequência de requisições HTTP.

| Funcionalidade | Requisições | Original | Refatorada |
|---|---|---|---|
| Cadastro de cliente | `POST /cliente` | 201 | 201 |
| Login válido e inválido | `POST /cliente/login` | 200 / 401 | 200 / 401 |
| Consulta de cliente | `GET /cliente/{id}` | 200 | 200 |
| Criação de serviço | `POST /servicos` | 201 (`PENDENTE`) | 201 (`PENDENTE`) |
| Listagem por cliente | `GET /servicos/cliente/{id}` | 200 | 200 |
| Atualização de status | `PATCH /servicos/{id}/status` | 200 (`AGENDADO`) | 200 (`AGENDADO`) |
| Conclusão do serviço | `PATCH /servicos/{id}/concluido` | 200 (`CONCLUIDO`) | 200 (`CONCLUIDO`) |
| Conversa | `POST /conversas/conversas`, `GET .../conversas/ultima` | 201 / 200 | 201 / 200 |

As respostas são equivalentes, com uma diferença intencional: no cadastro, a versão original devolve o campo `senha`, e a refatorada não, em razão da correção bloqueante registrada na PR #11 (`ClienteCadastroOutputDTO`).

Comportamento preservado nas duas versões: a resposta do login apresenta os valores de `login` e `role` invertidos (`"login":"USER","role":"demo"`). O defeito já existia na versão original e foi mantido, pois a refatoração não altera comportamento.

Evidências: [validação da original](docs/evidencias/09-validacao-manual/validacao-original.txt) · [validação da refatorada](docs/evidencias/09-validacao-manual/validacao-refatorada.txt)

Os resultados e as limitações relacionados ao processo de desenvolvimento estão detalhados em [Organização do Repositório](docs/05-repositorio.md).

## 11. Documentação final

A documentação foi organizada em seis blocos, acompanhados de um índice.

| Documento | Conteúdo |
|---|---|
| [01 — Análise de Code Smells](docs/01-analise-de-smells.md) | Catálogo, técnicas de refatoração, exemplos antes e depois e resultados. |
| [02 — Cobertura de Testes](docs/02-cobertura-de-testes.md) | Estratégia de testes, resultados e limitações. |
| [03 — Ferramentas de Qualidade](docs/03-ferramentas.md) | Ferramentas, configurações, CI e utilização de IA. |
| [04 — Arquitetura e Dependências](docs/04-arquitetura-e-dependencias.md) | Diagramas, acoplamento e separação de responsabilidades. |
| [05 — Organização do Repositório](docs/05-repositorio.md) | Branches, commits, Pull Requests e code reviews. |
| [06 — Documentação do Projeto](docs/06-documentacao.md) | Instalação, execução, licença e decisões arquiteturais. |

**Documentos complementares:**

- [README principal](README.md)
- [Índice da documentação](docs/README.md)
- [CHANGELOG](CHANGELOG.md)
- [Licença MIT](LICENSE)

## Evidências

### Versões do projeto

- [Versão original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Versão refatorada](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)

### Indicadores de qualidade

- [Relatório inicial do Checkstyle](docs/evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Baseline anterior às refatorações](docs/evidencias/01-antes-das-refatoracoes/)
- [Dead Code e Comments](docs/evidencias/02-dead-code-comments/)
- [Centralização dos mappers](docs/evidencias/03-centralizacao-mappers/)
- [Unificação dos serviços](docs/evidencias/04-unificacao-servicos/)
- [Large Class e Message Chains](docs/evidencias/05-large-class-message-chains/)
- [Primitive Obsession e Inappropriate Intimacy](docs/evidencias/06-controller-primitive-obsession/)
- [Validação final](docs/evidencias/07-validacao-final/)

### Relatórios finais

- [Relatório final do JaCoCo](docs/evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](docs/evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](docs/evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Resultado final dos testes e build](docs/evidencias/07-validacao-final/checkstyle-terminal2.png)

### Histórico do desenvolvimento

- [Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Workflow de integração contínua](.github/workflows/ci.yml)
- [Configuração Maven](pom.xml)
- [Configuração do Checkstyle](checkstyle.xml)
- [Supressões justificadas](checkstyle-suppressions.xml)