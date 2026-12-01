# 05 — Organização do Repositório

## 1. Organização do trabalho

O desenvolvimento das refatorações do backend do Pisciclean foi organizado de maneira incremental, utilizando Git para o controle de versão e GitHub para o gerenciamento das alterações e colaboração entre os integrantes.

O trabalho foi dividido em etapas, contemplando a configuração das ferramentas de qualidade, implementação dos testes de caracterização, refatorações estruturais, integração contínua e elaboração da documentação.

As alterações foram desenvolvidas em branches específicas e submetidas a Pull Requests, permitindo a revisão por outros integrantes antes da integração à branch principal.

**Repositório do projeto:**

https://github.com/HianRick/pisciclean-backend-cleancode

### 1.1 Integrantes

| Integrante | Usuário no GitHub |
|---|---|
| Patricia Morais | [patriciamrs](https://github.com/patriciamrs) |
| Hian Rick | [HianRick](https://github.com/HianRick) |
| Katleen Martins | [Katleenmm](https://github.com/Katleenmm) |

### 1.2 Organização das atividades

| Recurso | Finalidade |
|---|---|
| Issues | Registro e acompanhamento de atividades, quando utilizadas. |
| Branches | Isolamento das alterações realizadas em cada etapa. |
| Commits | Registro incremental das modificações. |
| Pull Requests | Revisão, validação e integração das alterações. |
| Code Review | Avaliação das alterações realizadas pelos integrantes. |
| GitHub Actions | Automatização das verificações de qualidade. |
| SonarQube Cloud | Análise estática das alterações submetidas nas PRs. |
| Documentação Markdown | Registro das decisões, refatorações, resultados e evidências do projeto. |

O planejamento inicial das atividades está registrado no [diagnóstico do projeto](../DIAGNOSTICO.md).

O acompanhamento das atividades pode ser consultado no histórico de [Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr) e na área de [Issues](https://github.com/HianRick/pisciclean-backend-cleancode/issues).

A utilização efetiva das Issues deverá ser confirmada na conferência final do repositório.

## 2. Organização das branches

O repositório foi organizado com branches destinadas à preservação da versão original, integração das alterações e desenvolvimento das refatorações.

| Branch ou padrão | Finalidade |
|---|---|
| `original` | Preservar a versão original do software. |
| `main` | Concentrar a versão refatorada do projeto. |
| `feat/*` | Configurar ferramentas e implementar testes. |
| `refactor/*` | Desenvolver refatorações específicas. |
| `docs/*` | Elaborar e atualizar a documentação. |
| `ci/*` | Configurar e ajustar a integração contínua. |
| `chore/*` | Realizar configurações e atividades de manutenção. |

### 2.1 Branch original

A branch original representa a versão do sistema anterior às refatorações.

O commit registrado no diagnóstico inicial é:

```text
6c43824b5ad28168fea1ef32f2d9c9f144392468
```

Para verificar a preservação da versão original, foram utilizados os seguintes comandos:

```powershell
git fetch origin
git rev-parse origin/original
git log -1 origin/original
```

A consulta ao histórico da branch apresentou o seguinte resultado:

```text
commit 6c43824b5ad28168fea1ef32f2d9c9f144392468 (origin/original)
Author: Katleenmm
Date:   Wed Dec 3 00:24:47 2025 -0300

    Update README.md
```

O endereço de e-mail da autora foi omitido da transcrição por não ser necessário à comprovação do commit.

| Informação | Resultado |
|---|---|
| Branch | original |
| Commit registrado no diagnóstico | 6c43824b5ad28168fea1ef32f2d9c9f144392468 |
| Commit encontrado na branch remota | 6c43824b5ad28168fea1ef32f2d9c9f144392468 |
| Autora | Katleenmm |
| Data | 03/12/2025 |
| Mensagem | Update README.md |
| Preservação do commit original | Confirmada |

O resultado comprova que a branch original continua apontando para o commit registrado na Entrega 01.

A proteção administrativa contra alterações e pushes deverá ser confirmada nas configurações do GitHub.

**Evidências:**

- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)
- [Diagnóstico inicial](../DIAGNOSTICO.md)

### 2.2 Branch main

A branch main é destinada à integração das alterações desenvolvidas durante o projeto.

O fluxo de trabalho estabelece que as alterações devem ser integradas por meio de Pull Requests, após a realização do code review e das verificações de qualidade aplicáveis.

As cinco etapas principais de refatoração, desenvolvidas nos PRs #7 a #11, foram integradas à branch principal.

Também foram integradas as alterações relacionadas aos testes, à documentação, à integração contínua e às supressões justificadas do Checkstyle.

Na coleta realizada em 01/12/2026, a versão remota da main estava associada ao commit:

```text
223a4fc
```

Mensagem:

```text
Merge pull request #16 from HianRick/chore/014-checkstyle-supressoes
```

Esse commit representa o ponto de referência utilizado para o levantamento do histórico apresentado neste documento.

**Evidências:**

- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Commit de referência da coleta](https://github.com/HianRick/pisciclean-backend-cleancode/commit/223a4fc)

### 2.3 Branches de desenvolvimento

| Branch | Objetivo | Smells |
|---|---|---|
| `docs/diagnostico-inicial` | Elaborar o diagnóstico inicial e o planejamento. | — |
| `feat/002` | Configurar ferramentas de qualidade. | — |
| `feat/003-test` | Implementar testes do ServicoService. | — |
| `feat/004-test` | Implementar testes do ClienteService e mappers. | — |
| `feat/005-test` | Implementar testes dos serviços de conversas e mensagens. | — |
| `feat/006-test` | Implementar testes do ClienteController. | — |
| `refactor/007-dead-code-comments` | Remover código morto e comentários obsoletos. | CS-06 e CS-07 |
| `refactor/008-centraliza-mappers` | Centralizar as conversões entre entidades e DTOs. | CS-04 e CS-05 |
| `refactor/009-unifica-mensagens` | Unificar as operações relacionadas às mensagens. | CS-03 e CS-05 |
| `refactor/010-servico-responsabilidades` | Reorganizar as responsabilidades do serviço de solicitações. | CS-01 e CS-09 |
| `refactor/011-desacopla-controller` | Desacoplar o controller da persistência e introduzir o enum Role. | CS-02 e CS-08 |
| `docs/012-documentacao-final` | Elaborar a documentação final das refatorações. | — |
| `patriciamrs-patch-1` | Atualizar o README principal e criar o índice da documentação. | — |
| `patriciamrs-patch-2` | Atualizar as informações e referências do diagnóstico. | — |
| `ci/013-github-actions` | Configurar o workflow de integração contínua. | — |
| `chore/014-checkstyle-supressoes` | Configurar as supressões justificadas do Checkstyle. | CS-01 e demais ocorrências remanescentes |
| `docs/014-integra-documentacao-final` | Integrar os documentos finais à main e atualizar suas referências. | — |

### 2.4 Ordem de integração das refatorações

As branches de refatoração foram desenvolvidas de maneira sequencial, considerando as dependências entre as alterações.

```mermaid
flowchart TD
    A[Preparacao das ferramentas e testes]
    B[007 - Dead Code e Comments]
    C[008 - Centralizacao dos mappers]
    D[009 - Unificacao das mensagens]
    E[010 - Responsabilidades dos services]
    F[011 - Desacoplamento do controller]
    G[Integracao das refatoracoes na main]
    H[Integracao continua]
    I[Documentacao final]
    J[Supressoes do Checkstyle]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G --> H
    H --> I
    I --> J
```

O diagrama representa a organização lógica das principais etapas do trabalho.

As datas e os merges efetivamente realizados estão registrados na seção 4 deste documento.

### 2.5 Estratégia de atualização das branches

Durante o processo de integração, algumas branches precisaram ser atualizadas com as alterações mais recentes da main.

Essa atualização permitiu incorporar as alterações integradas anteriormente e resolver possíveis conflitos antes da aprovação das Pull Requests.

Os comandos utilizados foram:

```powershell
git fetch origin
git merge origin/main
```

Após a atualização, foram realizadas novas verificações e, quando necessário, novas aprovações.

O histórico das revisões apresenta registros com status `DISMISSED`, indicando aprovações anteriores que foram descartadas durante o processo de atualização das branches.

Entre os exemplos estão os PRs #3, #4, #5, #6, #7, #8, #9, #11 e #16, que posteriormente receberam aprovações válidas.

### 2.6 Estratégia de merge

As integrações das refatorações foram conduzidas priorizando a opção Create a merge commit.

Essa estratégia permite preservar os commits realizados durante o desenvolvimento de cada refatoração e identificar os pontos de integração no histórico do repositório.

As branches dependentes foram mantidas durante o processo de integração, evitando a exclusão prematura de referências necessárias às demais Pull Requests.

A utilização de merge commits pode ser verificada na saída do comando `git log --oneline --graph`, apresentada na seção 10.

### 2.7 Recuperação e integração da documentação

Durante a integração dos documentos finais, foi identificado que a Pull Request #14 havia sido direcionada à branch `refactor/011-desacopla-controller`, em vez da branch main.

Como a integração da refatoração do controller à main já havia ocorrido anteriormente, os arquivos adicionados posteriormente à branch de refatoração não estavam presentes na versão principal.

A situação foi identificada por meio da conferência dos arquivos disponíveis na main:

```powershell
git ls-tree -r --name-only origin/main -- docs
```

Para solucionar o problema sem reintegrar alterações de código já existentes, foi criada a branch:

```text
docs/014-integra-documentacao-final
```

Os seis documentos foram recuperados diretamente da branch de documentação anterior:

```powershell
git restore --source=docs/012-documentacao-final -- docs/01-analise-de-smells.md docs/02-cobertura-de-testes.md docs/03-ferramentas.md docs/04-arquitetura-e-dependencias.md docs/05-repositorio.md docs/06-documentacao.md
```

Também foi recuperado o histórico detalhado do Changelog.

Durante essa etapa, a nova branch precisou incorporar uma atualização recente da main. Para preservar as alterações locais ainda não registradas em commits, foi utilizado o Git Stash:

```powershell
git stash push -u -m "documentacao final em andamento"
git fetch origin
git merge origin/main
git stash pop
```

Após a recuperação, os seis documentos foram revisados e suas referências foram atualizadas.

As alterações foram registradas no commit:

```text
e44fde2 docs: integra documentacao final e restaura referencias
```

A integração definitiva ocorreu por meio da Pull Request #17, aprovada por Hian Rick e mergeada em 01/12/2026, às 02:58:38 UTC.

```mermaid
flowchart TD
    A[PR 14 - Documentacao original]
    B[Branch refactor/011-desacopla-controller]
    C[Main sem os seis documentos]
    D[Nova branch baseada na main]
    E[Recuperacao dos arquivos]
    F[Atualizacao das referencias]
    G[PR 17 - Integracao na main]
    H[Documentacao integrada]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G --> H
```

**Evidências:**

- [PR #14 — Documentação inicial](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14)
- [PR #17 — Integração definitiva da documentação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17)
- [Commit de recuperação da documentação](https://github.com/HianRick/pisciclean-backend-cleancode/commit/e44fde2)
- [Commit de merge da documentação](https://github.com/HianRick/pisciclean-backend-cleancode/commit/7fdd346)

## 3. Convenção de commits

O projeto adotou o padrão Conventional Commits para padronizar as mensagens e facilitar a identificação das alterações realizadas.

### 3.1 Estrutura das mensagens

```text
tipo: descricao da alteracao
```

Também é possível utilizar um escopo para identificar o componente afetado:

```text
tipo(escopo): descricao da alteracao
```

### 3.2 Tipos utilizados

| Tipo | Finalidade |
|---|---|
| `feat` | Implementação de funcionalidades. |
| `fix` | Correção de problemas. |
| `refactor` | Alterações estruturais no código. |
| `test` | Implementação ou atualização de testes. |
| `docs` | Criação ou atualização da documentação. |
| `chore` | Configuração e manutenção do projeto. |
| `ci` | Alterações na integração contínua. |
| `style` | Alterações de formatação sem impacto funcional. |

### 3.3 Exemplos de mensagens registradas

Os exemplos abaixo foram extraídos do histórico efetivo do repositório.

| Commit | Mensagem |
|---|---|
| `d2b0e1d` | chore: configura Checkstyle, JaCoCo, commitlint e hooks |
| `3a7370f` | test: adiciona testes de caracterização do ServicoService |
| `f0e0b06` | test(servico): encadeia assertions sobre o resumo conforme revisão |
| `41434d9` | refactor: remove codigo morto e comentarios do ServicoService |
| `62fe15d` | refactor: reutiliza ClienteMapper no ConversaMapper |
| `d99a7a3` | refactor: padroniza entrada para criacao de mensagens |
| `ea16c77` | refactor: encapsula validacao de posse da conversa |
| `b226247` | refactor: extrai constantes textuais do ResumoChatGenerator |
| `140c6f4` | fix: remove exposicao da senha na resposta do cadastro |
| `00b606c` | style: ajusta organizacao e indentacao do ConversaMapper |
| `84cf89f` | ci: adiciona timeout aos jobs do workflow |
| `86bcf14` | chore: adiciona supressoes justificadas ao checkstyle |
| `e44fde2` | docs: integra documentacao final e restaura referencias |

A adoção da convenção contribuiu para a rastreabilidade das alterações e para a identificação das atividades realizadas em cada etapa.

### 3.4 Validação das mensagens

As mensagens são verificadas pelo Commitlint, integrado ao hook `commit-msg` por meio do Husky.

A validação também foi integrada ao ambiente de integração contínua por meio do PR #15.

| Ambiente | Ferramenta | Situação |
|---|---|---|
| Desenvolvimento local | Husky e Commitlint | Configurado |
| Integração contínua | GitHub Actions e Commitlint | Implementado |

### 3.5 Limitações do histórico

Embora o projeto tenha adotado Conventional Commits, foram identificadas mensagens que não seguem integralmente a convenção.

Entre os exemplos estão:

- O commit `770aabb`, com a mensagem `Adicionei arquivos CHANGELOG E LICENSE`.
- O commit `b4bbf61`, cuja mensagem de merge contém instruções do editor de mensagens do Git.
- Mensagens automáticas geradas durante a integração das branches.

Parte dessas ocorrências está relacionada ao período anterior à configuração completa das ferramentas ou às operações de merge.

Não foi realizada uma reescrita retroativa do histórico, preservando os registros efetivos do desenvolvimento.

A existência do Commitlint não implica que todos os commits anteriores à sua configuração atendam ao padrão.

**Evidências:**

- [Configuração do Commitlint](../commitlint.config.js)
- [Hook commit-msg](../.husky/commit-msg)
- [Workflow do GitHub Actions](../.github/workflows/ci.yml)
- [PR #2 — Configuração das ferramentas](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2)
- [PR #15 — Integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

## 4. Pull Requests

As alterações foram organizadas em Pull Requests específicas, permitindo a revisão individual das etapas e a identificação dos smells relacionados.

Cada Pull Request deve apresentar, quando aplicável:

- Objetivo da alteração.
- Identificação dos smells relacionados.
- Descrição das modificações realizadas.
- Técnicas de refatoração aplicadas.
- Testes que protegem as alterações.
- Resultados do Checkstyle.
- Resultados de cobertura do JaCoCo.
- Links para as evidências.

### 4.1 Registro das Pull Requests

O levantamento foi realizado em 01/12/2026, utilizando o GitHub CLI.

Comando utilizado:

```powershell
gh pr list --state all --limit 100 --json number,title,author,state,createdAt,mergedAt,reviewDecision
```

| PR | Alteração | Autor | Revisor com aprovação registrada | Smells | Status |
|---|---|---|---|---|---|
| [#1](https://github.com/HianRick/pisciclean-backend-cleancode/pull/1) | Diagnóstico inicial e plano de refatoração. | Hian | Sem revisão registrada | — | Mergeada na main |
| [#2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2) | Configuração das ferramentas de qualidade. | Katleen | Patricia | — | Aprovada e mergeada |
| [#3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3) | Testes de caracterização do ServicoService. | Katleen | Patricia | CS-01 | Aprovada e mergeada |
| [#4](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4) | Testes de caracterização do ClienteService e mappers. | Katleen | Patricia | CS-02, CS-04 e CS-05 | Aprovada e mergeada |
| [#5](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5) | Testes dos serviços de conversas e mensagens. | Katleen | Patricia | CS-03 e CS-09 | Aprovada e mergeada |
| [#6](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6) | Testes de caracterização do ClienteController. | Katleen | Patricia | CS-08 | Aprovada e mergeada |
| [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Remoção de código morto e comentários. | Patricia | Katleen | CS-06 e CS-07 | Aprovada e mergeada |
| [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Centralização das conversões nos mappers. | Patricia | Katleen | CS-04 e CS-05 | Aprovada e mergeada |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação das operações de mensagens. | Patricia | Katleen | CS-03 e CS-05 | Aprovada e mergeada |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Reorganização das responsabilidades dos serviços. | Patricia | Hian | CS-01 e CS-09 | Aprovada e mergeada |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Desacoplamento do ClienteController e enum Role. | Patricia | Hian | CS-02 e CS-08 | Aprovada e mergeada |
| [#12](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12) | Atualização do README e criação do índice. | Patricia | Katleen | — | Aprovada e mergeada |
| [#13](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13) | Atualização do diagnóstico e suas referências. | Patricia | Katleen | — | Aprovada e mergeada |
| [#14](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14) | Elaboração da documentação final. | Patricia | Sem revisão registrada | — | Mergeada na branch de refatoração do controller |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Configuração da integração contínua. | Hian | Patricia | — | Aprovada e mergeada |
| [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Supressões justificadas do Checkstyle. | Hian | Patricia | CS-01 e ocorrências remanescentes | Aprovada e mergeada |
| [#17](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17) | Integração definitiva da documentação. | Patricia | Hian | — | Aprovada e mergeada |

Os smells associados aos PRs de testes representam a relação desses testes com as refatorações posteriores, não necessariamente a eliminação de smells nesses PRs.

O PR #16 também não representa a eliminação dos smells remanescentes, mas a configuração de exceções justificadas nas regras do linter.

### 4.2 Datas de criação e integração

Os horários apresentados correspondem ao fuso UTC, conforme retornado pelo GitHub CLI.

| PR | Data e horário de criação (UTC) | Data e horário de merge (UTC) |
|---|---|---|
| #1 | 19/11/2026 13:30:54 | 19/11/2026 13:34:17 |
| #2 | 29/11/2026 04:07:46 | 30/11/2026 12:00:53 |
| #3 | 29/11/2026 04:35:44 | 30/11/2026 12:30:52 |
| #4 | 29/11/2026 05:01:44 | 30/11/2026 12:32:55 |
| #5 | 29/11/2026 05:15:37 | 30/11/2026 12:37:11 |
| #6 | 29/11/2026 05:40:43 | 30/11/2026 12:39:06 |
| #7 | 30/11/2026 15:02:14 | 30/11/2026 22:49:29 |
| #8 | 30/11/2026 15:37:41 | 30/11/2026 22:52:38 |
| #9 | 30/11/2026 17:13:35 | 30/11/2026 22:53:54 |
| #10 | 30/11/2026 18:16:59 | 01/12/2026 00:23:37 |
| #11 | 30/11/2026 18:43:26 | 01/12/2026 01:00:33 |
| #12 | 30/11/2026 19:08:41 | 01/12/2026 02:02:47 |
| #13 | 30/11/2026 19:14:49 | 01/12/2026 02:17:08 |
| #14 | 30/11/2026 19:45:08 | 01/12/2026 01:11:55 |
| #15 | 01/12/2026 00:32:18 | 01/12/2026 01:16:45 |
| #16 | 01/12/2026 02:04:12 | 01/12/2026 03:04:58 |
| #17 | 01/12/2026 02:56:59 | 01/12/2026 02:58:38 |

As datas permitem acompanhar a sequência das atividades, incluindo o diagnóstico inicial, a implementação dos testes, as refatorações, as revisões e as configurações complementares.

### 4.3 Pull Requests de refatoração

| PR | Branch | Técnicas principais |
|---|---|---|
| #7 | `refactor/007-dead-code-comments` | Remove Dead Code, Remove Parameter e remoção de comentários obsoletos. |
| #8 | `refactor/008-centraliza-mappers` | Move Method e reutilização de métodos existentes. |
| #9 | `refactor/009-unifica-mensagens` | Move Method, Rename Method, Introduce Parameter Object e Extract Method. |
| #10 | `refactor/010-servico-responsabilidades` | Extract Class, Move Method, Extract Method, Hide Delegate e Replace Magic Number with Symbolic Constant. |
| #11 | `refactor/011-desacopla-controller` | Move Method, Introduce Parameter Object, Replace Type Code with Class e utilização de DTOs específicos. |

As cinco Pull Requests de refatoração contemplaram os nove code smells registrados no diagnóstico inicial.

O repositório possui 17 Pull Requests no total, superando a quantidade mínima de seis PRs estabelecida pela disciplina.

Entretanto, deve-se distinguir a quantidade total de PRs das cinco PRs especificamente destinadas às etapas de refatoração estrutural.

Os detalhes técnicos das alterações estão disponíveis em [Análise de Code Smells](01-analise-de-smells.md).

### 4.4 Template de Pull Request

O repositório possui um template destinado à padronização das descrições das Pull Requests.

O template contempla os itens exigidos na disciplina:

- Identificação do code smell.
- Técnica de refatoração aplicada.
- Testes relacionados.
- Verificação do linter.
- Cobertura de testes.

**Evidências:**

- [Template de Pull Request](../.github/pull_request_template.md)
- [Commit de inclusão do template](https://github.com/HianRick/pisciclean-backend-cleancode/commit/20cbd9e)

### 4.5 Evidências associadas às Pull Requests

| PR | Evidência |
|---|---|
| #7 | [Dead Code e Comments](evidencias/02-dead-code-comments/) |
| #8 | [Centralização dos mappers](evidencias/03-centralizacao-mappers/) |
| #9 | [Unificação dos serviços](evidencias/04-unificacao-servicos/) |
| #10 | [Large Class e Message Chains](evidencias/05-large-class-message-chains/) |
| #11 | [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/) |
| #15 | [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions) |
| #16 | [Pull Request de supressões do Checkstyle](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) |
| #17 | [Pull Request de integração da documentação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17) |

### 4.6 Resumo quantitativo

| Indicador | Quantidade |
|---|---:|
| Total de Pull Requests | 17 |
| Pull Requests mergeadas | 17 |
| Pull Requests mergeadas diretamente na main | 16 |
| Pull Requests mergeadas em outra branch | 1 |
| Pull Requests com aprovação registrada | 15 |
| Pull Requests sem aprovação registrada | 2 |
| Pull Requests com comentários substantivos identificados | 13 |
| Pull Requests sem comentários substantivos identificados | 4 |
| Pull Requests de refatoração estrutural | 5 |

Os valores correspondem ao levantamento realizado em 01/12/2026, considerando as PRs #1 a #17.

## 5. Code Review

O processo de code review permite que as alterações realizadas por um integrante sejam avaliadas por outro membro da equipe antes da integração.

As revisões consideraram:

- Legibilidade e organização do código.
- Adequação das técnicas de refatoração.
- Preservação dos comportamentos existentes.
- Separação de responsabilidades.
- Adequação dos testes.
- Resultados das ferramentas de qualidade.
- Impactos nas demais funcionalidades.
- Segurança dos dados retornados pela aplicação.
- Consistência da documentação.

### 5.1 Classificação dos comentários

| Classificação | Descrição |
|---|---|
| `[BLOQUEANTE]` | Problema que deve ser corrigido antes da aprovação e integração da PR. |
| `[NÃO BLOQUEANTE]` | Sugestão de melhoria que não impede a aprovação, mas deve ser avaliada e resolvida. |

A classificação foi identificada nos comentários originais registrados no GitHub.

### 5.2 Procedimento de levantamento

Para consultar os revisores e as aprovações das Pull Requests, foi utilizado:

```powershell
1..17 | ForEach-Object {
    gh pr view $_ --json number,title,author,reviews,baseRefName,url
}
```

Para consultar os comentários realizados diretamente nas alterações:

```powershell
gh api repos/HianRick/pisciclean-backend-cleancode/pulls/comments --paginate --jq '.[] | {pr: .pull_request_url, revisor: .user.login, arquivo: .path, comentario: .body, link: .html_url, data: .created_at}'
```

Os resultados permitiram identificar os apontamentos, seus autores, os arquivos relacionados e os respectivos links.

Os commits de correção foram identificados por meio do histórico do Git.

### 5.3 Comentários nas ferramentas e nos testes

| PR | Revisor | Arquivo | Classificação | Apontamento | Tratamento |
|---|---|---|---|---|---|
| #2 | Patricia | `.husky/pre-commit` | Não bloqueante | Ativar o bloqueio do Checkstyle após a conclusão das refatorações. | Sugestão aceita e encaminhada para implementação posterior. |
| #3 | Patricia | `ServicoServiceTest.java` | Não bloqueante | Encadear assertions relacionadas à mesma variável. | Assertions reorganizadas nos testes de geração de resumo. |
| #4 | Patricia | `MensagemMapperTest.java` | Não bloqueante | Adicionar limite superior à validação do timestamp. | Utilização de `isBetween(antes, depois)`. |
| #5 | Patricia | `ConversaServiceTest.java` | Não bloqueante | Verificar se o repository de mensagens não é consultado quando a conversa não existe. | Inclusão de `verify(mensagemRepository, never())`. |
| #6 | Patricia | `ClienteControllerTest.java` | Não bloqueante | Verificar a delegação da atualização ao ClienteService. | Inclusão de `verify(clienteService).updateCliente(id, entrada)`. |

### 5.4 Evidências das revisões dos testes

| PR | Comentário original | Resposta do autor | Commit da correção |
|---|---|---|---|
| #2 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2#discussion_r4732012986) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2#discussion_r4732316161) | Implementação completa pendente |
| #3 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3#discussion_r4732036419) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3#discussion_r4732402976) | [f0e0b06](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f0e0b06) |
| #4 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4#discussion_r4732055560) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4#discussion_r4732443460) | [f8db8b0](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f8db8b0) |
| #5 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5#discussion_r4732164648) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5#discussion_r4732470938) | [736ec77](https://github.com/HianRick/pisciclean-backend-cleancode/commit/736ec77) |
| #6 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6#discussion_r4732185528) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6#discussion_r4732490637) | [9e92ea0](https://github.com/HianRick/pisciclean-backend-cleancode/commit/9e92ea0) |

No PR #2, a equipe decidiu manter inicialmente o Checkstyle em modo não bloqueante, considerando as 34 violações presentes no código original.

A ativação do bloqueio foi encaminhada para uma etapa posterior, evitando que as violações existentes impedissem o desenvolvimento das refatorações.

### 5.5 Comentários nas refatorações

| PR | Revisor | Arquivo | Classificação | Apontamento | Correção |
|---|---|---|---|---|---|
| #7 | Katleen | `ClienteRepository.java` | Não bloqueante | Método `existsByLogin` sem utilização. | Remoção do método. |
| #8 | Katleen | `ConversaMapper.java` | Não bloqueante | Organização inadequada do atributo, construtor e indentação. | Reorganização da classe e ajuste da indentação. |
| #9 | Katleen | `MensagemService.java` | Não bloqueante | Duplicação da busca e validação de propriedade da conversa. | Extração do método auxiliar `buscarConversaDoCliente`. |
| #10 | Hian | `ResumoChatGenerator.java` | Não bloqueante | Textos fixos sem constantes simbólicas. | Criação das constantes `REMETENTE_DESCONHECIDO` e `SUFIXO_TRUNCAMENTO`. |
| #11 | Hian | `ClienteService.java` | Bloqueante | Exposição da senha na resposta do cadastro. | Criação do `ClienteCadastroOutputDTO` e adaptação dos testes. |

### 5.6 Evidências das revisões das refatorações

| PR | Comentário original | Commit da correção |
|---|---|---|
| #7 | [Comentário de Katleen](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7#discussion_r4742734244) | [322743c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/322743c) |
| #8 | [Comentário de Katleen](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8#discussion_r4742907912) | [00b606c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/00b606c) |
| #9 | [Comentário de Katleen](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9#discussion_r4743034651) | [a848322](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a848322) |
| #10 | [Comentário de Hian](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10#discussion_r4747314015) | [b226247](https://github.com/HianRick/pisciclean-backend-cleancode/commit/b226247) |
| #11 | [Comentário de Hian](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882) | [140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4) |

### 5.7 Comentários na documentação e integração contínua

| PR | Revisor | Arquivo | Classificação | Apontamento | Correção |
|---|---|---|---|---|---|
| #12 | Katleen | `README.md` | Bloqueante | Caminho incorreto do baseline e ausência do arquivo de índice da documentação. | Correção do caminho e inclusão de `docs/README.md`. |
| #13 | Katleen | `DIAGNOSTICO.md` | Bloqueante | Link incorreto do baseline, conteúdo duplicado e necessidade de conferir nomes das branches. | Atualização das referências, remoção da duplicação e conferência das branches. |
| #15 | Patricia | `.github/workflows/ci.yml` | Não bloqueante | Ausência de limite de duração para os jobs do pipeline. | Inclusão de `timeout-minutes` nos jobs. |

### 5.8 Evidências das revisões complementares

| PR | Comentário original | Resposta do autor | Commit da correção |
|---|---|---|---|
| #12 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12#discussion_r4747845472) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12#discussion_r4748105434) | [9f7c59d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/9f7c59d) |
| #13 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13#discussion_r4747875510) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13#discussion_r4748284088) | [8b3d65d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/8b3d65d) |
| #15 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747814312) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747863884) | [84cf89f](https://github.com/HianRick/pisciclean-backend-cleancode/commit/84cf89f) |

### 5.9 Exemplo de comentário não bloqueante — PR #7

Durante a revisão da refatoração destinada à remoção de código morto e comentários obsoletos, Katleen identificou que o método `existsByLogin`, declarado no ClienteRepository, não possuía utilização no projeto.

A sugestão foi classificada como não bloqueante.

O método foi removido no commit `322743c`, complementando a identificação inicial de código morto.

| Informação | Registro |
|---|---|
| Smell relacionado | CS-06 — Dead Code |
| Autora da PR | Patricia |
| Revisora | Katleen |
| Classificação | Não bloqueante |
| Correção | Remoção do método sem utilização |
| Aprovação final | 30/11/2026 22:48:35 UTC |
| Merge | 30/11/2026 22:49:29 UTC |

**Evidências:**

- [Comentário original](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7#discussion_r4742734244)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/322743c)
- [Pull Request e aprovação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7)

### 5.10 Exemplo de comentário não bloqueante — PR #10

Durante a revisão da extração do ResumoChatGenerator, Hian sugeriu a utilização de constantes simbólicas para representar textos fixos empregados na geração dos resumos.

Foram introduzidas as constantes:

- `REMETENTE_DESCONHECIDO`.
- `SUFIXO_TRUNCAMENTO`.

A alteração buscou melhorar a legibilidade e a consistência do componente, sem modificar o comportamento da geração dos resumos.

| Informação | Registro |
|---|---|
| Smell relacionado | CS-01 — Large Class |
| Autora da PR | Patricia |
| Revisor | Hian |
| Classificação | Não bloqueante |
| Correção | Extração de constantes textuais |
| Commit | b226247 |
| Aprovação final | 01/12/2026 00:23:25 UTC |
| Merge | 01/12/2026 00:23:37 UTC |

**Evidências:**

- [Comentário original](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10#discussion_r4747314015)
- [Resposta da autora](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10#discussion_r4747458924)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/b226247)
- [Pull Request e aprovação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)

### 5.11 Exemplo de comentário bloqueante — PR #11

Durante a revisão da refatoração do ClienteController, Hian identificou que o DTO inicialmente utilizado na resposta do cadastro ainda continha o campo senha.

Embora a refatoração já tivesse transferido as operações de cadastro para o ClienteService, o problema de exposição da informação permanecia.

O comentário foi classificado como bloqueante.

Para solucionar o apontamento, foi criado o `ClienteCadastroOutputDTO`, contendo somente os dados necessários à resposta da operação de cadastro.

A alteração envolveu:

- Criação do DTO específico de saída.
- Atualização das conversões realizadas pelo ClienteMapper.
- Alteração do tipo de retorno do ClienteService.
- Atualização do DTO retornado pelo ClienteController.
- Adaptação dos testes automatizados.
- Verificação da ausência do campo senha no JSON serializado.

| Informação | Registro |
|---|---|
| Smell relacionado | CS-08 — Inappropriate Intimacy |
| Autora da PR | Patricia |
| Revisor | Hian |
| Classificação | Bloqueante |
| Correção | Separação dos DTOs de entrada e saída do cadastro |
| Commit | 140c6f4 |
| Aprovação final | 01/12/2026 01:00:23 UTC |
| Merge | 01/12/2026 01:00:33 UTC |

O revisor confirmou posteriormente que o DTO de saída não continha a senha e que a alteração estava protegida pelo teste do controller.

Essa alteração representa uma correção pontual de segurança, registrada no diagnóstico e no Changelog.

Também foi registrada uma sugestão complementar não bloqueante para renomear o método `toCadastroDTO` para `toCadastroOutputDTO`. A implementação dessa sugestão adicional não foi confirmada no levantamento.

**Evidências:**

- [Comentário bloqueante original](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882)
- [Resposta da autora](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747583335)
- [Confirmação da correção pelo revisor](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747703619)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4)
- [Pull Request e aprovação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

### 5.12 Exemplo de comentário não bloqueante — PR #15

Durante a revisão do workflow de integração contínua, Patricia sugeriu a inclusão da propriedade `timeout-minutes` nos jobs.

A ausência de um limite de duração poderia permitir execuções prolongadas caso alguma etapa apresentasse problemas ou permanecesse travada.

A configuração foi ajustada para estabelecer os seguintes limites:

| Job | Limite |
|---|---:|
| build | 15 minutos |
| commitlint | 5 minutos |

Segundo a resposta registrada pelo autor, os limites foram definidos considerando os tempos observados na primeira execução, de 57 segundos para o build e 11 segundos para o commitlint.

| Informação | Registro |
|---|---|
| Autor da PR | Hian |
| Revisora | Patricia |
| Classificação | Não bloqueante |
| Commit da correção | 84cf89f |
| Aprovação final | 01/12/2026 01:16:28 UTC |
| Merge | 01/12/2026 01:16:45 UTC |

**Evidências:**

- [Comentário original](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747814312)
- [Resposta do autor](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747863884)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/84cf89f)
- [Pull Request e aprovação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)

### 5.13 Registro das aprovações

A tabela apresenta a última aprovação válida identificada em cada Pull Request.

Os horários correspondem ao fuso UTC.

| PR | Revisor | Data e horário da aprovação | Evidência |
|---|---|---|---|
| #1 | — | Sem aprovação registrada | [PR #1](https://github.com/HianRick/pisciclean-backend-cleancode/pull/1) |
| #2 | Patricia | 29/11/2026 17:28:46 | [PR #2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2) |
| #3 | Patricia | 30/11/2026 12:22:54 | [PR #3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3) |
| #4 | Patricia | 30/11/2026 12:32:36 | [PR #4](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4) |
| #5 | Patricia | 30/11/2026 12:36:28 | [PR #5](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5) |
| #6 | Patricia | 30/11/2026 12:38:50 | [PR #6](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6) |
| #7 | Katleen | 30/11/2026 22:48:35 | [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| #8 | Katleen | 30/11/2026 22:52:20 | [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) |
| #9 | Katleen | 30/11/2026 22:53:44 | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| #10 | Hian | 01/12/2026 00:23:25 | [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) |
| #11 | Hian | 01/12/2026 01:00:23 | [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |
| #12 | Katleen | 01/12/2026 02:02:38 | [PR #12](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12) |
| #13 | Katleen | 01/12/2026 02:16:55 | [PR #13](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13) |
| #14 | — | Sem aprovação registrada | [PR #14](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14) |
| #15 | Patricia | 01/12/2026 01:16:28 | [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) |
| #16 | Patricia | 01/12/2026 03:04:49 | [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) |
| #17 | Hian | 01/12/2026 02:58:22 | [PR #17](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17) |

Todas as 15 aprovações válidas identificadas foram realizadas por integrantes diferentes dos respectivos autores.

As aprovações ocorreram antes das datas de merge das Pull Requests correspondentes.

### 5.14 Resumo dos comentários

Para a contabilização, foi considerado um apontamento principal classificado por Pull Request.

| Indicador | Quantidade |
|---|---:|
| PRs com apontamento principal substantivo identificado | 13 |
| PRs com apontamento principal não bloqueante | 10 |
| PRs com apontamento principal bloqueante | 3 |
| PRs sem apontamento substantivo identificado | 4 |
| PRs com correções vinculadas a commits identificados | 12 |
| PRs com implementação integral do apontamento principal pendente | 1 |

As três PRs com apontamentos principais bloqueantes foram:

- PR #11 — Exposição da senha na resposta do cadastro.
- PR #12 — Referências incorretas e ausência do índice da documentação.
- PR #13 — Referências e inconsistências do diagnóstico.

Os três apontamentos principais bloqueantes receberam correções antes do merge, conforme os commits e aprovações registrados.

A confirmação de que todas as discussões foram formalmente marcadas como resolvidas na interface do GitHub ainda deverá ser realizada.

### 5.15 Exceções identificadas no processo de revisão

O levantamento também identificou situações que não atenderam integralmente ao fluxo de revisão previsto na disciplina.

| PR | Situação identificada |
|---|---|
| #1 | Mergeada na main sem revisão ou aprovação registrada. |
| #2 | Comentário substantivo registrado e aprovado, com implementação do bloqueio do Checkstyle encaminhada para uma etapa posterior. |
| #11 | Sugestão adicional não bloqueante sobre a nomenclatura de um método, cuja implementação não foi confirmada. |
| #14 | Mergeada em uma branch intermediária sem revisão ou aprovação registrada. |
| #16 | Aprovação registrada, mas sem comentário substantivo identificado na coleta de comentários de código. |
| #17 | Aprovação registrada, mas sem comentário substantivo identificado na coleta de comentários de código. |

O PR #14 foi sucedido pelo PR #17, que integrou corretamente a documentação à main e recebeu aprovação de outro integrante.

Entretanto, a integração posterior não modifica a ausência de aprovação no PR #14.

No PR #16, também existe uma revisão descartada de Katleen, mas a aprovação válida registrada antes do merge foi realizada por Patricia.

Essas ocorrências foram preservadas como parte do histórico real do desenvolvimento, sem criação retroativa de evidências.

## 6. Participação dos integrantes

Conforme os requisitos da disciplina, cada integrante deve ser autor de pelo menos duas Pull Requests e revisor de pelo menos duas Pull Requests de colegas.

A participação foi analisada considerando a autoria das PRs, as aprovações válidas e os comentários substantivos realizados.

### 6.1 Atividades desenvolvidas

| Integrante | Atividades identificadas |
|---|---|
| Patricia Morais | Desenvolvimento das cinco etapas principais de refatoração, elaboração da documentação, atualização do README e diagnóstico, revisão dos testes de caracterização e revisão das configurações do CI e Checkstyle. |
| Hian Rick | Elaboração do diagnóstico inicial, configuração da integração contínua, implementação das supressões do Checkstyle e revisão das refatorações e da documentação. |
| Katleen Martins | Configuração inicial das ferramentas de qualidade, implementação dos testes de caracterização e revisão das refatorações e da documentação. |

### 6.2 Pull Requests de autoria

| Integrante | PRs de autoria | Quantidade | Mínimo exigido | Situação |
|---|---|---:|---:|---|
| Patricia | #7, #8, #9, #10, #11, #12, #13, #14 e #17 | 9 | 2 | Atendido |
| Hian | #1, #15 e #16 | 3 | 2 | Atendido |
| Katleen | #2, #3, #4, #5 e #6 | 5 | 2 | Atendido |
| Total | — | 17 | — | — |

### 6.3 Pull Requests aprovadas

| Integrante | PRs aprovadas de outros integrantes | Quantidade | Mínimo exigido | Situação |
|---|---|---:|---:|---|
| Patricia | #2, #3, #4, #5, #6, #15 e #16 | 7 | 2 | Atendido |
| Hian | #10, #11 e #17 | 3 | 2 | Atendido |
| Katleen | #7, #8, #9, #12 e #13 | 5 | 2 | Atendido |
| Total | — | 15 | — | — |

Para essa contabilização, foram consideradas apenas PRs distintas com aprovação válida registrada.

Aprovações descartadas, aprovações repetidas e comentários realizados pelos próprios autores não foram contabilizados como novas aprovações.

### 6.4 Pull Requests com comentários substantivos

| Integrante | PRs com comentários substantivos identificados | Quantidade |
|---|---|---:|
| Patricia | #2, #3, #4, #5, #6 e #15 | 6 |
| Hian | #10 e #11 | 2 |
| Katleen | #7, #8, #9, #12 e #13 | 5 |
| Total | — | 13 |

Os comentários apresentados nas tabelas de evidências demonstram a realização de revisões relacionadas a testes, código-fonte, documentação e configurações.

### 6.5 Consolidação da participação

| Integrante | PRs de autoria | PRs aprovadas | PRs com comentários substantivos | Situação quantitativa |
|---|---:|---:|---:|---|
| Patricia | 9 | 7 | 6 | Atendido |
| Hian | 3 | 3 | 2 | Atendido |
| Katleen | 5 | 5 | 5 | Atendido |
| Total | 17 | 15 | 13 | — |

Os três integrantes atingiram os requisitos mínimos quantitativos de autoria e revisão de Pull Requests.

Também foram identificados comentários substantivos de cada integrante em pelo menos duas PRs distintas de colegas.

A confirmação do atendimento integral dos requisitos qualitativos de revisão depende da verificação das discussões formalmente resolvidas e das exceções registradas na seção 5.15.

## 7. Integração contínua e verificações de qualidade

A integração contínua foi implementada com o objetivo de automatizar a validação das alterações submetidas ao repositório.

O workflow foi integrado à branch main por meio do PR #15.

| Verificação | Ferramenta | Situação |
|---|---|---|
| Compilação | Maven | Configurada localmente e no CI |
| Testes automatizados | JUnit, Mockito e AssertJ | Configurados localmente e no CI |
| Análise de padrões de código | Checkstyle | Configurado localmente e no CI |
| Cobertura de testes | JaCoCo | Configurado localmente e no CI |
| Validação de commits | Commitlint | Configurado no hook e no CI |
| Análise estática nas PRs | SonarQube Cloud | Utilizado |
| Automatização das verificações | GitHub Actions | Implementado |
| Publicação dos relatórios de cobertura | GitHub Actions | Configurada no workflow |
| Supressões justificadas | Checkstyle | Integradas pelo PR #16 |
| Formatação automática | Spotless | Configuração final pendente de confirmação |

### 7.1 Fluxo de integração contínua

```mermaid
flowchart TD
    A[Alteracao em uma branch]
    B[Hooks locais]
    C[Commit]
    D[Push para GitHub]
    E[Pull Request]
    F[GitHub Actions]
    G[SonarQube Cloud]
    H[Code Review]
    I{Checks e review aprovados?}
    J[Corrigir apontamentos]
    K[Merge na main]
    L[Execucao do CI na main]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    E --> G
    E --> H
    F --> I
    G --> I
    H --> I
    I -->|Nao| J
    J --> A
    I -->|Sim| K
    K --> L
```

O diagrama representa o fluxo de validação previsto para as alterações.

A obrigatoriedade de cada check para realização do merge depende das regras de proteção efetivamente configuradas no repositório.

### 7.2 GitHub Actions

A configuração do workflow está disponível no arquivo:

[.github/workflows/ci.yml](../.github/workflows/ci.yml)

A integração contínua foi organizada em dois jobs.

| Job | Responsabilidade | Ambiente | Timeout |
|---|---|---|---|
| build | Compilação, testes, Checkstyle e geração dos relatórios de cobertura. | Java 17 e Maven Wrapper | 15 minutos |
| commitlint | Validação das mensagens dos commits presentes nas Pull Requests. | Node.js 20 | 5 minutos |

O job de build utiliza o seguinte comando:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O parâmetro `dependency-check.skip=true` desabilita a execução do OWASP Dependency Check nesse fluxo.

Portanto, a aprovação desse build não comprova a realização de uma análise completa de vulnerabilidades das dependências.

O relatório de cobertura do JaCoCo é disponibilizado como artefato das execuções do workflow, conforme sua configuração.

### 7.3 Eventos de execução

O workflow está configurado para realizar verificações nas Pull Requests direcionadas à main e nos pushes realizados nessa branch.

A validação dos commits presentes na Pull Request é realizada pelo job específico do Commitlint.

Essa organização permite verificar as alterações antes da integração e acompanhar a versão integrada à branch principal.

### 7.4 Relatórios da integração contínua

Os relatórios de cobertura podem ser consultados nas execuções do GitHub Actions.

O workflow realiza a publicação dos arquivos gerados pelo JaCoCo, permitindo que os integrantes consultem os resultados sem depender exclusivamente da execução local.

O levantamento definitivo das execuções bem-sucedidas e dos respectivos artefatos deverá ser complementado na validação final.

**Evidências:**

- [PR #15 — Configuração da integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Commit de configuração do CI](https://github.com/HianRick/pisciclean-backend-cleancode/commit/2138571)
- [Commit de inclusão dos timeouts](https://github.com/HianRick/pisciclean-backend-cleancode/commit/84cf89f)
- [Arquivo do workflow](../.github/workflows/ci.yml)
- [GitHub Actions do repositório](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

### 7.5 SonarQube Cloud

O SonarQube Cloud foi utilizado para analisar as alterações submetidas nas Pull Requests.

Entre os exemplos está a revisão da implementação do record MensagemInput, que recebeu ajustes nos métodos `equals`, `hashCode` e `toString` após apontamentos da ferramenta.

Também foram adicionados testes específicos para validar o comportamento desses métodos.

| Commit | Alteração |
|---|---|
| [a79c174](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a79c174) | Correção dos apontamentos do SonarQube na unificação de mensagens. |
| [7522f26](https://github.com/HianRick/pisciclean-backend-cleancode/commit/7522f26) | Inclusão de cobertura dos métodos de MensagemInput. |
| [a29c08d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a29c08d) | Atualização das evidências após as correções. |

A situação definitiva dos Quality Gates deverá ser confirmada durante a conferência final do repositório.

### 7.6 Supressões justificadas do Checkstyle

Durante as etapas de diagnóstico e refatoração, o Checkstyle foi utilizado para acompanhar a evolução das violações existentes.

Após as cinco refatorações estruturais, a quantidade de violações foi reduzida de 34 para 13.

O PR #16 introduziu o arquivo `checkstyle-suppressions.xml`, contendo exceções relacionadas às ocorrências remanescentes.

Também foram atualizados o `checkstyle.xml` e o `pom.xml` para carregar as supressões.

| Arquivo ou grupo | Regra suprimida | Justificativa |
|---|---|---|
| `Mensagem.java` | MemberName, MethodName e ParameterName | Preservação de nomes utilizados nos contratos existentes de persistência e comunicação. |
| Classes Repository | MethodName | Preservação das convenções de consultas derivadas do Spring Data JPA. |
| `ServicoDTO.java` | ParameterNumber | Preservação do construtor utilizado para transporte de dados. |
| `ServicoService.java` | ParameterNumber | Preservação das dependências necessárias ao serviço e registro do smell remanescente. |

As supressões foram direcionadas a regras e arquivos específicos.

Entretanto, algumas exceções abrangem todos os casos da regra no arquivo correspondente, podendo também suprimir futuras ocorrências da mesma regra nesses componentes.

As supressões não representam a eliminação estrutural das 13 violações anteriormente registradas.

| Indicador | Situação |
|---|---|
| Violações iniciais | 34 |
| Violações após as refatorações estruturais | 13 |
| Configuração de supressões | Integrada à main |
| Violações não suprimidas após a configuração | A medir |
| Checkstyle bloqueante | Ainda não ativado na configuração analisada |

O PR #16 foi aprovado por Patricia e integrado à main em 01/12/2026, às 03:04:58 UTC.

O modo de execução não bloqueante foi mantido nesse PR.

A configuração definitiva de `checkstyle.fail=true` e os resultados das supressões deverão ser confirmados após a validação final.

**Evidências:**

- [PR #16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)
- [Commit de configuração das supressões](https://github.com/HianRick/pisciclean-backend-cleancode/commit/86bcf14)
- [Commit de merge](https://github.com/HianRick/pisciclean-backend-cleancode/commit/223a4fc)
- [Arquivo de supressões](../checkstyle-suppressions.xml)
- [Checkstyle](../checkstyle.xml)
- [Configuração Maven](../pom.xml)

## 8. Hooks do Git

O Husky foi utilizado para integrar verificações automatizadas ao fluxo local de desenvolvimento.

| Hook | Ferramenta | Finalidade |
|---|---|---|
| `pre-commit` | Checkstyle | Verificar os padrões de código antes do commit. |
| `commit-msg` | Commitlint | Validar a mensagem do commit. |

### 8.1 Hook pre-commit

O hook `pre-commit` executa a verificação do Checkstyle antes da criação do commit.

```bash
./mvnw -q -B checkstyle:check
```

Durante as refatorações, o Checkstyle foi utilizado em modo de acompanhamento, sem bloquear os commits por causa das violações existentes.

Com a integração das supressões justificadas, foi estabelecida a preparação para a futura ativação do bloqueio por violações não suprimidas.

### 8.2 Hook commit-msg

O hook `commit-msg` realiza a validação da mensagem do commit utilizando o Commitlint.

```bash
npx --no -- commitlint --edit "$1"
```

A mensagem deve atender à convenção configurada no arquivo `commitlint.config.js`.

### 8.3 Relação entre os hooks e o CI

```mermaid
flowchart LR
    A[Alteracao local] --> B[Checkstyle]
    B --> C[Commitlint]
    C --> D[Commit registrado]
    D --> E[Push]
    E --> F[GitHub Actions]
    F --> G[Validacao remota]
```

Os hooks permitem identificar problemas antes da publicação das alterações.

As verificações remotas complementam os mecanismos locais e permitem validar as alterações presentes no repositório.

Dessa forma, o Checkstyle está integrado em duas etapas do fluxo de desenvolvimento:

1. Hook local de pre-commit.
2. Pipeline de integração contínua.

O Commitlint também está integrado em duas etapas:

1. Hook local de commit-msg.
2. Job de validação de commits no GitHub Actions.

**Evidências:**

- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração do Commitlint](../commitlint.config.js)
- [Dependências npm](../package.json)
- [Workflow de integração contínua](../.github/workflows/ci.yml)
- [Ferramentas de Qualidade](03-ferramentas.md)

## 9. Proteção das branches

As branches principais devem possuir mecanismos de proteção que preservem a versão original e garantam a qualidade das alterações integradas.

A conferência administrativa das regras depende do acesso às configurações do repositório.

### 9.1 Proteção da branch original

| Regra ou verificação | Finalidade | Situação |
|---|---|---|
| Preservação do commit original | Manter a referência registrada no diagnóstico inicial. | Confirmada |
| Impedir alterações diretas | Preservar o commit original. | Configuração a confirmar |
| Impedir exclusão da branch | Manter a referência para comparação. | Configuração a confirmar |
| Impedir force push | Evitar alterações no histórico. | Configuração a confirmar |

A execução do comando `git log -1 origin/original` confirmou que a branch permanece associada ao commit:

```text
6c43824b5ad28168fea1ef32f2d9c9f144392468
```

Portanto, a preservação do commit foi comprovada.

Essa comprovação não demonstra, isoladamente, a existência de regras administrativas que impeçam alterações futuras.

### 9.2 Proteção da branch main

| Regra | Finalidade | Situação |
|---|---|---|
| Exigir Pull Request | Impedir integração direta de alterações no fluxo protegido. | Obrigatoriedade a confirmar nas configurações |
| Exigir pelo menos uma aprovação | Garantir a revisão por outro integrante. | Utilizada nas integrações revisadas; obrigatoriedade a confirmar |
| Invalidar aprovações após novas alterações | Garantir que a revisão considere a versão atualizada da PR. | Comportamento identificado no histórico |
| Exigir resolução das discussões | Garantir o tratamento dos comentários de review. | Configuração a confirmar |
| Exigir checks de qualidade aprovados | Impedir integração de alterações que falhem nas verificações obrigatórias. | CI implementado; obrigatoriedade a confirmar |
| Exigir atualização da branch antes do merge | Evitar integração de alterações desatualizadas em relação à main. | Atualizações realizadas durante as integrações; obrigatoriedade a confirmar |
| Impedir force push | Preservar o histórico de desenvolvimento. | Configuração a confirmar |
| Impedir exclusão da branch | Preservar a versão principal. | Configuração a confirmar |

Durante as integrações, foi necessário atualizar algumas branches com as alterações recentes da main.

Também ocorreram situações em que aprovações anteriores foram invalidadas após novas alterações.

Nesses casos, as Pull Requests receberam novas aprovações antes da integração.

A relação completa das regras habilitadas deverá ser confirmada diretamente nas configurações administrativas do repositório.

### 9.3 Checks obrigatórios

A integração contínua foi implementada por meio do PR #15.

Os principais mecanismos de verificação são:

| Check ou mecanismo | Situação |
|---|---|
| Build | Configurado no GitHub Actions |
| Testes automatizados | Integrados ao build |
| Checkstyle | Integrado ao build, ainda não bloqueante na configuração analisada |
| Commitlint | Configurado em job específico |
| SonarQube Cloud | Utilizado nas análises das PRs |
| Spotless | Configuração final a confirmar |

A implementação de um workflow não significa, isoladamente, que seus checks sejam obrigatórios para realização do merge.

A obrigatoriedade deverá ser confirmada nas regras de proteção da main, utilizando os nomes dos checks efetivamente registrados pelo GitHub.

### 9.4 Evidências das proteções

A conferência administrativa deverá ser realizada pelo responsável com acesso às configurações do repositório.

As evidências deverão demonstrar:

- Proteção da branch original contra alterações.
- Proteção da branch original contra exclusão e force push.
- Exigência de Pull Request para integração à main.
- Exigência de pelo menos uma aprovação.
- Resolução obrigatória das discussões, quando configurada.
- Checks obrigatórios antes do merge.
- Restrições de exclusão e force push na main.

| Evidência | Situação |
|---|---|
| Hash da branch original | Confirmado por comando Git |
| Configuração de proteção da original | Pendente de conferência administrativa |
| Configuração de proteção da main | Pendente de conferência administrativa |
| Configuração dos checks obrigatórios | Pendente de conferência administrativa |

**Referências:**

- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Configurações de proteção de branches](https://github.com/HianRick/pisciclean-backend-cleancode/settings/branches)
- [Rulesets do repositório](https://github.com/HianRick/pisciclean-backend-cleancode/settings/rules)

O acesso às configurações administrativas pode exigir permissões específicas.

## 10. Histórico de desenvolvimento

O histórico do Git permite verificar a evolução do projeto e identificar as alterações realizadas desde a versão original.

Os dados apresentados nesta seção foram coletados em 01/12/2026, considerando a versão remota da main no commit `223a4fc`.

### 10.1 Histórico de commits

Comando utilizado:

```powershell
git --no-pager log --oneline --graph origin/original..origin/main
```

Saída obtida:

```text
*   223a4fc (origin/main, origin/HEAD) Merge pull request #16 from HianRick/chore/014-checkstyle-supressoes
|\
| *   d82fb46 (origin/chore/014-checkstyle-supressoes) Merge remote-tracking branch 'origin/main' into chore/014-checkstyle-supressoes
| |\
| |/
|/|
* |   7fdd346 Merge pull request #17 from HianRick/docs/014-integra-documentacao-final
|\ \
| * | e44fde2 (HEAD -> docs/014-integra-documentacao-final, origin/docs/014-integra-documentacao-final) docs: integra documentacao final e restaura referencias
|/ /
* |   2023d87 Merge pull request #13 from HianRick/patriciamrs-patch-2
|\ \
| * | 8b3d65d (origin/patriciamrs-patch-2, patriciamrs-patch-2) docs: corrige referencias e inconsistencias do diagnostico
| * |   69e1cb6 Merge remote-tracking branch 'origin/main' into patriciamrs-patch-2
| |\ \
| |/ /
|/| |
* | |   49fed42 (main) Merge pull request #12 from HianRick/patriciamrs-patch-1
|\ \ \
| * | | 9f7c59d (origin/patriciamrs-patch-1, patriciamrs-patch-1) docs: corrige estrutura do projeto e adiciona indice
| * | |   31b1059 Merge remote-tracking branch 'origin/main' into patriciamrs-patch-1
| |\ \ \
| |/ / /
|/| | |
| * | | a033a5f docs: atualiza README principal e adiciona indice da documentacao
| | * | 06d5197 docs: atualiza diagnostico e registra baseline de qualidade
| |/ /
| | * 86bcf14 chore: adiciona supressoes justificadas ao checkstyle
| |/
|/|
* |   1fd929c Merge pull request #15 from HianRick/ci/013-github-actions
|\ \
| * | 84cf89f (origin/ci/013-github-actions) ci: adiciona timeout aos jobs do workflow
| * | b36f3e8 ci: adiciona timeout aos jobs do workflow
| * | dea478f docs: registra workflow de CI no changelog
| * | 2138571 ci: adiciona workflow de testes, checkstyle e commitlint
* | |   90d685d Merge pull request #11 from HianRick/refactor/011-desacopla-controller
|\ \ \
| |/ /
|/| |
| * |   f4ce4be Merge remote-tracking branch 'origin/main' into refactor/011-desacopla-controller
| |\ \
| |/ /
|/| |
* | |   f691774 Merge pull request #10 from HianRick/refactor/010-servico-responsabilidades
|\ \ \
| * | | b226247 (origin/refactor/010-servico-responsabilidades, refactor/010-servico-responsabilidades) refactor: extrai constantes textuais do ResumoChatGenerator
| | * | 140c6f4 fix: remove exposicao da senha na resposta do cadastro
| | * |   8da2836 Merge remote-tracking branch 'origin/refactor/010-servico-responsabilidades' into refactor/011-desacopla-controller
| | |\ \
| | |/ /
| |/| |
| * | |   8d86eef merge: integra main e resolve conflito no MensagemService
| |\ \ \
| |/ / /
|/| | |
* | | |   e042a65 Merge pull request #9 from HianRick/refactor/009-unifica-mensagens
|\ \ \ \
| * | | | a848322 (origin/refactor/009-unifica-mensagens, refactor/009-unifica-mensagens) refactor: centraliza validacao de propriedade da conversa
* | | | |   2491a3f Merge pull request #8 from HianRick/refactor/008-centraliza-mappers
|\ \ \ \ \
| * | | | | 00b606c (origin/refactor/008-centraliza-mappers, refactor/008-centraliza-mappers) style: ajusta organizacao e indentacao do ConversaMapper
* | | | | |   01f1a6c Merge pull request #7 from HianRick/refactor/007-dead-code-comments
|\ \ \ \ \ \
| |_|_|_|_|/
|/| | | | |
| * | | | | 322743c (origin/refactor/007-dead-code-comments, refactor/007-dead-code-comments) refactor: remove metodo nao utilizado do ClienteRepository
| | | | | * 3878676 docs: adiciona evidencias das refatoracoes Primitive Obsession e Inappropriate Intimacy
| | | | | * 175b7cc refactor: desacopla ClienteController e introduz enum Role
| | | | |/
| | | | * f1dbefd docs: atualiza evidencias da quarta refatoracao
| | | | *   764b968 Merge branch 'refactor/009-unifica-mensagens' into refactor/010-servico-responsabilidades
| | | | |\
| | | | |/
| | | |/|
| | | * | a29c08d docs: atualiza evidencias apos correcoes do SonarQube
| | | * | 7522f26 test: adiciona cobertura dos metodos do MensagemInput
| | | * | a79c174 fix: corrige apontamentos do SonarQube na unificacao de mensagens
| | | | * b4bbf61 Merge branch 'refactor/009-unifica-mensagens' into refactor/010-servico-responsabilidades # Please enter a commit message to explain why this merge is necessary, # especially if it merges an updated upstream into a topic branch. # # Lines starting with '#' will be ignored, and an empty message aborts # the commit.
| | | | * a0b3dfe docs: adiciona evidencias das refatoracoes Large Class e Message Chains
| | | | * ad69759 refactor: extrai geracao de resumo e reorganiza responsabilidades do ServicoService
| | | | * ea16c77 refactor: encapsula validacao de posse da conversa
| | | |/
| | | * 3ec1862 docs: adiciona evidencias da unificacao dos servicos de mensagens
| | | * baeafc8 refactor: consolida listagem de mensagens e separa responsabilidades dos servicos
| | | * b0ffed6 refactor: centraliza operacoes de mensagens no MensagemService
| | | * d99a7a3 refactor: padroniza entrada para criacao de mensagens
| | |/
| | * 6897e60 docs: adiciona evidencias da centralizacao dos mappers
| | * 24af2f0 refactor: reutiliza MensagemMapper no ConversaService
| | * b305d48 refactor: reutiliza ConversaMapper no ConversaService
| | * 3177224 refactor: reutiliza ClienteMapper no ServicoMapper
| | * 62fe15d refactor: reutiliza ClienteMapper no ConversaMapper
| |/
| * 5388832 docs: complementa evidencias da primeira refatoracao
| * 24ce26d docs: adiciona evidencias anteriores as refatoracoes
| * 850f34a docs: organiza baseline e evidencias da primeira refatoracao
| * 3602efb refactor: remove comentarios redundantes e organiza imports
| * a361438 refactor: remove comentarios obsoletos do ConversaService e ServicoDTO
| * 0d6c910 refactor: remove metodo sem uso do ClienteMapper
| * 5685115 refactor: remove codigo morto e centraliza configuracao de seguranca
| * 41434d9 refactor: remove codigo morto e comentarios do ServicoService
| * f18173a test: configura H2 e corrige teste de resumo do chat
|/
*   d84b8eb test: adiciona testes do ClienteController (#6)
|\
| *   4076ba6 (origin/feat/006-test, feat/006-test) Merge remote-tracking branch 'origin/main' into feat/006-test
| |\
| |/
|/|
* |   336e5fd test: adiciona testes do ConversaService e MensagemService (#5)
|\ \
| * \   6b81fa6 (origin/feat/005-test, feat/005-test) Merge remote-tracking branch 'origin/main' into feat/005-test
| |\ \
| |/ /
|/| |
* | |   abdda5a (feat/004-test) test: adiciona testes do ClienteService e mappers (#4)
|\ \ \
| * \ \   f15453e (origin/feat/004-test) Merge remote-tracking branch 'origin/main' into feat/004-test
| |\ \ \
| |/ / /
|/| | |
* | | |   ca91341 test: adiciona testes do ServicoService (#3)
|\ \ \ \
| * \ \ \   c9ec05d (origin/feat/003-test, feat/003-test) Merge remote-tracking branch 'origin/main' into feat/003-test
| |\ \ \ \
| |/ / / /
|/| | | |
* | | | |   23d5853 chore: configura ferramentas de qualidade (#2)
|\ \ \ \ \
| | * | | | 01c2092 test: substitui concatenacao de strings por text block
| | * | | | f0e0b06 test(servico): encadeia assertions sobre o resumo conforme revisão
| | | * | | f8db8b0 test(mapper): limita o timestamp ao intervalo da chamada conforme revisão
| | | | * | 736ec77 test(conversa): verifica que mensagens não são consultadas sem conversa conforme revisão
| | | | | * 9e92ea0 test(controller): verifica a delegação do update ao serviço conforme revisão
| | | | | * ff16fa2 test(controller): adiciona testes de caracterização do ClienteController
| | | | |/
| | | | * 5a15dda test: adiciona testes de caracterização de ConversaService e MensagemService
| | | |/
| | | * c038269 test: adiciona testes de caracterização de ClienteService e mappers
| | |/
| | * 3a7370f test: adiciona testes de caracterização do ServicoService
| |/
| * d2b0e1d (origin/feat/002) chore: configura Checkstyle, JaCoCo, commitlint e hooks
|/
* 20cbd9e docs: adiciona template de pull request
* 770aabb Adicionei arquivos CHANGELOG E LICENSE
* 7489514 Merge pull request #1 from HianRick/docs/diagnostico-inicial
* 364547c (origin/docs/diagnostico-inicial) docs: adicionar diagnóstico inicial e plano de refatoração
```

O resultado evidencia a evolução incremental do projeto, incluindo:

- Diagnóstico inicial.
- Configuração das ferramentas de qualidade.
- Implementação dos testes de caracterização.
- Desenvolvimento das refatorações.
- Correções realizadas durante as revisões.
- Atualizações das evidências.
- Integração contínua.
- Integração da documentação.
- Configuração das supressões do Checkstyle.

As referências de branches locais presentes na saída correspondem ao ambiente em que o comando foi executado.

### 10.2 Quantidade de commits por autor

Comando utilizado:

```powershell
git shortlog -sn origin/original..origin/main
```

Saída obtida:

```text
    46  patricia
    10  Patricia Morais
     9  “Katleenmm”
     7  Katleenmm
     6  Your Name
     4  Hian
     1  HianRick
```

O levantamento contabilizou 83 commits, incluindo commits de merge.

Foram identificados registros de autoria com nomes diferentes, relacionados às configurações locais do Git utilizadas pelos integrantes.

Para auxiliar na identificação, também foi executado:

```powershell
git shortlog -sne origin/original..origin/main
```

A consulta aos endereços de e-mail confirmou a associação entre os nomes `patricia` e `Patricia Morais`, assim como entre `Hian` e `HianRick`.

Os dois registros relacionados a Katleen foram agrupados considerando os nomes de autoria e sua associação às contribuições identificadas.

### 10.3 Identificação dos commits com autoria genérica

Seis commits foram registrados com o nome de autor `Your Name` e o endereço de e-mail genérico `you@example.com`.

Para identificar as alterações correspondentes, foi executado:

```powershell
git --no-pager log origin/original..origin/main --author="you@example.com" --oneline
```

Saída obtida:

```text
d82fb46 (origin/chore/014-checkstyle-supressoes) Merge remote-tracking branch 'origin/main' into chore/014-checkstyle-supressoes
86bcf14 chore: adiciona supressoes justificadas ao checkstyle
84cf89f (origin/ci/013-github-actions) ci: adiciona timeout aos jobs do workflow
b36f3e8 ci: adiciona timeout aos jobs do workflow
dea478f docs: registra workflow de CI no changelog
2138571 ci: adiciona workflow de testes, checkstyle e commitlint
```

Os commits estão associados às seguintes Pull Requests:

| Commit | Alteração | PR |
|---|---|---|
| d82fb46 | Atualização da branch de supressões. | #16 |
| 86bcf14 | Configuração das supressões do Checkstyle. | #16 |
| 84cf89f | Inclusão de timeout nos jobs. | #15 |
| b36f3e8 | Inclusão de timeout nos jobs. | #15 |
| dea478f | Registro do CI no Changelog. | #15 |
| 2138571 | Configuração do workflow de integração contínua. | #15 |

As duas Pull Requests são de autoria de Hian Rick.

Dessa forma, os seis commits podem ser associados às atividades desenvolvidas nessas PRs.

Entretanto, a associação à autoria individual de Hian deverá ser confirmada pelo próprio integrante, pois o histórico do Git apresenta uma identidade genérica.

Não foi realizada uma reescrita retroativa do histórico para alterar essas informações.

### 10.4 Consolidação dos commits

Considerando os nomes identificados no histórico:

| Integrante ou identificação | Quantidade |
|---|---:|
| Patricia Morais | 56 |
| Katleen Martins | 16 |
| Hian Rick | 5 |
| Identificação genérica associada aos PRs #15 e #16 | 6 |
| Total | 83 |

Caso a autoria dos seis commits genéricos seja confirmada por Hian, a distribuição consolidada corresponderá a 56 commits de Patricia, 16 de Katleen e 11 de Hian.

A quantidade de commits complementa a análise da participação da equipe, mas não substitui os critérios de autoria e revisão das Pull Requests.

### 10.5 Verificação da versão original

Comando utilizado:

```powershell
git log -1 origin/original
```

Commit identificado:

```text
6c43824b5ad28168fea1ef32f2d9c9f144392468
```

O resultado corresponde ao commit registrado no diagnóstico inicial, comprovando a preservação da referência original na data da coleta.

### 10.6 Comparação entre as versões

Para consultar os arquivos modificados entre a versão original e a versão refatorada:

```powershell
git diff --stat origin/original..origin/main
```

Para consultar as alterações detalhadas:

```powershell
git diff origin/original..origin/main
```

A comparação também está disponível diretamente no GitHub:

[Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)

### 10.7 Principais commits de integração

| PR | Commit de integração | Finalidade |
|---|---|---|
| #1 | [7489514](https://github.com/HianRick/pisciclean-backend-cleancode/commit/7489514) | Diagnóstico inicial |
| #2 | [23d5853](https://github.com/HianRick/pisciclean-backend-cleancode/commit/23d5853) | Ferramentas de qualidade |
| #3 | [ca91341](https://github.com/HianRick/pisciclean-backend-cleancode/commit/ca91341) | Testes do ServicoService |
| #4 | [abdda5a](https://github.com/HianRick/pisciclean-backend-cleancode/commit/abdda5a) | Testes do ClienteService e mappers |
| #5 | [336e5fd](https://github.com/HianRick/pisciclean-backend-cleancode/commit/336e5fd) | Testes de conversas e mensagens |
| #6 | [d84b8eb](https://github.com/HianRick/pisciclean-backend-cleancode/commit/d84b8eb) | Testes do ClienteController |
| #7 | [01f1a6c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/01f1a6c) | Dead Code e Comments |
| #8 | [2491a3f](https://github.com/HianRick/pisciclean-backend-cleancode/commit/2491a3f) | Centralização dos mappers |
| #9 | [e042a65](https://github.com/HianRick/pisciclean-backend-cleancode/commit/e042a65) | Unificação das mensagens |
| #10 | [f691774](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f691774) | Responsabilidades dos serviços |
| #11 | [90d685d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/90d685d) | Desacoplamento do controller |
| #12 | [49fed42](https://github.com/HianRick/pisciclean-backend-cleancode/commit/49fed42) | README e índice |
| #13 | [2023d87](https://github.com/HianRick/pisciclean-backend-cleancode/commit/2023d87) | Atualização do diagnóstico |
| #15 | [1fd929c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/1fd929c) | Integração contínua |
| #16 | [223a4fc](https://github.com/HianRick/pisciclean-backend-cleancode/commit/223a4fc) | Supressões do Checkstyle |
| #17 | [7fdd346](https://github.com/HianRick/pisciclean-backend-cleancode/commit/7fdd346) | Integração da documentação |

O PR #14 não está presente entre os commits de integração direta à main, pois foi mergeado em uma branch intermediária.

Seu conteúdo documental foi recuperado e integrado posteriormente pelo PR #17.

## 11. Atendimento aos requisitos do repositório

| Requisito | Situação | Evidência |
|---|---|---|
| Repositório público | Visibilidade a confirmar | Repositório do GitHub |
| Branch original criada | Atendido | Branch original |
| Preservação do commit original | Atendido | Hash 6c43824b5ad28168fea1ef32f2d9c9f144392468 |
| Branch original protegida contra push | A confirmar | Configurações administrativas |
| Branch main contendo a versão refatorada | Atendido | PRs #7 a #11 |
| Conventional Commits | Adotado, com exceções históricas registradas | Histórico de commits |
| Commitlint no hook commit-msg | Configurado | `.husky/commit-msg` |
| Commitlint no CI | Implementado | PR #15 |
| Linter no hook pre-commit | Configurado | `.husky/pre-commit` |
| Linter no CI | Implementado | PR #15 |
| Formatação automática do código | Configuração final a confirmar | Ferramentas de qualidade |
| Uma PR por etapa principal de refatoração | Cinco etapas documentadas | PRs #7 a #11 |
| Pelo menos seis PRs no total | Atendido | 17 PRs realizadas |
| Pelo menos duas PRs por integrante | Atendido | Patricia: 9; Hian: 3; Katleen: 5 |
| Pelo menos duas revisões por integrante | Mínimo quantitativo atendido | Patricia: 7; Hian: 3; Katleen: 5 aprovações |
| Aprovação de outro integrante em cada PR | Parcialmente atendido | 15 de 17 PRs aprovadas |
| Comentários substantivos classificados em cada PR | Parcialmente atendido | 13 de 17 PRs com comentários identificados |
| Pelo menos duas PRs com comentários substantivos por integrante | Atendido | Patricia: 6; Hian: 2; Katleen: 5 |
| Resolução dos comentários antes do merge | Correções comprovadas em 12 PRs; conferência formal pendente | Tabelas de code review |
| Template de Pull Request | Atendido | `.github/pull_request_template.md` |
| Proteção da branch main | Conferência administrativa pendente | Rulesets ou regras clássicas |
| Checks obrigatórios | Configuração final a confirmar | Configurações administrativas |
| Histórico incremental das alterações | Atendido | Datas, commits e merges |
| Saída do git log --oneline --graph | Registrada | Seção 10.1 |
| Saída do git shortlog -sn | Registrada | Seção 10.2 |
| Documentação das refatorações | Integrada | PR #17 |
| Evidências do Checkstyle e JaCoCo | Organizadas por etapa | Diretório de evidências |
| Integração contínua | Implementada | PR #15 |
| Supressões justificadas do Checkstyle | Implementadas | PR #16 |
| Checkstyle bloqueante | Pendente de ativação e validação | `pom.xml` |
| Resultados finais dos Quality Gates | A confirmar | SonarQube Cloud e checks das PRs |

O levantamento evidencia que os requisitos quantitativos de participação individual foram atendidos pelos três integrantes.

Também foram documentadas as exceções identificadas no processo de aprovação e revisão.

A conferência final deverá considerar as configurações administrativas, o funcionamento efetivo das ferramentas e os resultados das verificações automatizadas.

## 12. Resumo do fluxo de desenvolvimento

O processo adotado durante o trabalho contemplou as seguintes etapas:

```mermaid
flowchart TD
    A[Preservacao da versao original]
    B[Diagnostico e planejamento]
    C[Configuracao das ferramentas]
    D[Testes de caracterizacao]
    E[Refatoracoes estruturais]
    F[Pull Requests e Code Review]
    G[Correcoes e aprovacoes]
    H[Integracao na main]
    I[Integracao continua]
    J[Documentacao]
    K[Supressoes justificadas]
    L[Validacao final]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G --> H
    H --> I
    I --> J
    J --> K
    K --> L
```

Na data da coleta, foram registradas 17 Pull Requests e 83 commits no intervalo entre a versão original e a versão refatorada.

Os três integrantes participaram da autoria e revisão de Pull Requests, atingindo as quantidades mínimas exigidas pela disciplina.

O histórico também permitiu identificar os comentários substantivos, os commits de correção e as aprovações correspondentes.

As pendências estão concentradas na conferência administrativa das proteções, na validação final das ferramentas e na atualização dos indicadores após a conclusão das configurações restantes.

## Evidências

### Repositório

- [Repositório do projeto](https://github.com/HianRick/pisciclean-backend-cleancode)
- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)
- [Commit de referência do levantamento](https://github.com/HianRick/pisciclean-backend-cleancode/commit/223a4fc)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Issues](https://github.com/HianRick/pisciclean-backend-cleancode/issues)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)

### Pull Requests de diagnóstico, configuração e testes

- [PR #1 — Diagnóstico inicial](https://github.com/HianRick/pisciclean-backend-cleancode/pull/1)
- [PR #2 — Ferramentas de qualidade](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2)
- [PR #3 — Testes do ServicoService](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3)
- [PR #4 — Testes do ClienteService e mappers](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4)
- [PR #5 — Testes de conversas e mensagens](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5)
- [PR #6 — Testes do ClienteController](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6)

### Pull Requests das refatorações

- [PR #7 — Dead Code e Comments](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7)
- [PR #8 — Centralização dos mappers](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8)
- [PR #9 — Unificação das mensagens](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9)
- [PR #10 — Responsabilidades dos serviços](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)
- [PR #11 — Desacoplamento do controller e enum Role](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

### Pull Requests de documentação e qualidade

- [PR #12 — README e índice da documentação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12)
- [PR #13 — Atualização do diagnóstico](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13)
- [PR #14 — Documentação final](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14)
- [PR #15 — Integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [PR #16 — Supressões justificadas do Checkstyle](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)
- [PR #17 — Integração definitiva da documentação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17)

### Principais evidências de code review

| Exemplo | Comentário | Correção | Aprovação |
|---|---|---|---|
| Melhoria dos testes | [PR #3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3#discussion_r4732036419) | [f0e0b06](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f0e0b06) | [PR #3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3) |
| Remoção de código morto | [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7#discussion_r4742734244) | [322743c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/322743c) | [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| Centralização de validações | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9#discussion_r4743034651) | [a848322](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a848322) | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| Extração de constantes | [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10#discussion_r4747314015) | [b226247](https://github.com/HianRick/pisciclean-backend-cleancode/commit/b226247) | [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) |
| Correção de segurança | [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882) | [140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4) | [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |
| Melhoria do pipeline | [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747814312) | [84cf89f](https://github.com/HianRick/pisciclean-backend-cleancode/commit/84cf89f) | [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) |

### Configurações

- [Template de Pull Request](../.github/pull_request_template.md)
- [Checkstyle](../checkstyle.xml)
- [Supressões do Checkstyle](../checkstyle-suppressions.xml)
- [Configuração do Commitlint](../commitlint.config.js)
- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração das ferramentas Maven](../pom.xml)
- [Dependências npm](../package.json)
- [Workflow do GitHub Actions](../.github/workflows/ci.yml)

### Comandos utilizados no levantamento

```powershell
git fetch origin
git log -1 origin/original
git rev-parse origin/original
git --no-pager log --oneline --graph origin/original..origin/main
git shortlog -sn origin/original..origin/main
git shortlog -sne origin/original..origin/main
git --no-pager log origin/original..origin/main --author="you@example.com" --oneline
```

```powershell
gh pr list --state all --limit 100 --json number,title,author,state,createdAt,mergedAt,reviewDecision
```

```powershell
1..17 | ForEach-Object {
    gh pr view $_ --json number,title,author,reviews,baseRefName,url
}
```

```powershell
gh api repos/HianRick/pisciclean-backend-cleancode/pulls/comments --paginate --jq '.[] | {pr: .pull_request_url, revisor: .user.login, arquivo: .path, comentario: .body, link: .html_url, data: .created_at}'
```

### Relatórios e evidências das refatorações

- [Baseline original](evidencias/00-baseline-original/baseline-checkstyle.txt)
- [Medições anteriores às refatorações](evidencias/01-antes-das-refatoracoes/)
- [Dead Code e Comments](evidencias/02-dead-code-comments/)
- [Centralização dos mappers](evidencias/03-centralizacao-mappers/)
- [Unificação dos serviços](evidencias/04-unificacao-servicos/)
- [Large Class e Message Chains](evidencias/05-large-class-message-chains/)
- [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/)

### Documentação complementar

- [README principal](../README.md)
- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Arquitetura e Dependências](04-arquitetura-e-dependencias.md)
- [Documentação do Projeto](06-documentacao.md)
- [Changelog](../CHANGELOG.md)

### Evidências a complementar na validação final

- Captura de tela da configuração de proteção da branch original.
- Captura de tela da configuração de proteção da branch main.
- Captura de tela dos checks obrigatórios.
- Conferência formal da resolução das discussões.
- Evidências das execuções bem-sucedidas do GitHub Actions.
- Resultados finais dos Quality Gates.
- Confirmação da ativação do Checkstyle bloqueante.
- Configuração final do formatador.
- Confirmação da autoria individual dos seis commits com identificação genérica.
- Atualização dos indicadores de participação e histórico caso novas Pull Requests sejam integradas.
- Confirmação da visibilidade pública do repositório.

## Roteiro de 1 minuto

O desenvolvimento das refatorações foi organizado utilizando Git e GitHub, mantendo a branch original preservada no commit registrado no diagnóstico e a main destinada à versão refatorada.

Ao longo do trabalho, foram realizadas 17 Pull Requests e registrados 83 commits. Todos os integrantes atingiram o mínimo de duas PRs de autoria e duas revisões de colegas.

Os comentários foram classificados como bloqueantes ou não bloqueantes. Como exemplo, podemos destacar a revisão que identificou a exposição da senha na resposta do cadastro, corrigida por meio da criação de um DTO específico de saída.

Também configuramos o GitHub Actions para automatizar a execução dos testes, do Checkstyle, do JaCoCo e do Commitlint, complementando as verificações locais realizadas pelos hooks.

Durante a apresentação, serão demonstrados o histórico das Pull Requests, um exemplo de comentário com sua respectiva correção e aprovação, a preservação da versão original e o funcionamento da integração contínua.