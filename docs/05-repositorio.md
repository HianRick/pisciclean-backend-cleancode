# 05 — Organização do Repositório

## 1. Organização do trabalho

O desenvolvimento das refatorações do backend do Pisciclean foi organizado de maneira incremental, utilizando Git para controle de versão e GitHub para gerenciamento das alterações e colaboração entre os integrantes.

O trabalho contemplou diagnóstico, configuração das ferramentas de qualidade, testes de caracterização, refatorações estruturais, code reviews, integração contínua e documentação.

**Repositório:** https://github.com/HianRick/pisciclean-backend-cleancode

### 1.1 Integrantes

| Integrante | Usuário no GitHub |
|---|---|
| Patricia Morais | [patriciamrs](https://github.com/patriciamrs) |
| Hian Rick | [HianRick](https://github.com/HianRick) |
| Katleen Martins | [Katleenmm](https://github.com/Katleenmm) |

### 1.2 Recursos utilizados

| Recurso | Finalidade |
|---|---|
| Issues |  Não utilizadas. O planejamento ficou no diagnóstico e o acompanhamento, nas Pull Requests. |
| Branches | Isolamento das alterações de cada etapa. |
| Commits | Registro incremental das modificações. |
| Pull Requests | Revisão, validação e integração das alterações. |
| Code Review | Avaliação das alterações por outros integrantes. |
| GitHub Actions | Automatização das verificações de qualidade. |
| SonarQube Cloud | Análise estática complementar das PRs. |
| Documentação Markdown | Registro das decisões, resultados e evidências. |


As Issues do GitHub não foram utilizadas. As atividades foram planejadas no [Diagnóstico inicial](../DIAGNOSTICO.md) (catálogo de smells, ordem de execução e PRs previstas) e acompanhadas por branches e Pull Requests. O template de PR vincula cada alteração ao ID do smell (CS-01 a CS-09).

- [Issues do projeto](https://github.com/HianRick/pisciclean-backend-cleancode/issues)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

## 2. Organização das branches

| Branch ou padrão | Finalidade |
|---|---|
| `original` | Preservar a versão original do software. |
| `main` | Concentrar a versão refatorada. |
| `feat/*` | Configurar ferramentas e implementar testes. |
| `refactor/*` | Desenvolver refatorações específicas. |
| `docs/*` | Elaborar e atualizar a documentação. |
| `ci/*` | Configurar a integração contínua. |
| `chore/*` | Realizar configurações e manutenção. |

### 2.1 Preservação da versão original

A branch original foi mantida como referência para a comparação entre as versões do projeto.

Comandos utilizados:

```powershell
git fetch origin
git rev-parse origin/original
git log -1 origin/original
```

Resultado:

```text
commit 6c43824b5ad28168fea1ef32f2d9c9f144392468 (origin/original)
Author: Katleenmm
Date:   Wed Dec 3 00:24:47 2025 -0300

    Update README.md
```

O endereço de e-mail da autora foi omitido da transcrição.

| Indicador | Resultado |
|---|---|
| Commit registrado no diagnóstico | `6c43824b5ad28168fea1ef32f2d9c9f144392468` |
| Commit encontrado na branch remota | `6c43824b5ad28168fea1ef32f2d9c9f144392468` |
| Preservação da versão original | Confirmada na data da coleta |
| Proteção administrativa contra alterações | Confirmada: Lock branch ativo ([print](evidencias/08-configuracoes-repositorio/protecao-original.png)) |

**Evidências:**

- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)

### 2.2 Branch main

A branch main concentra a versão refatorada, incluindo os testes, ferramentas de qualidade, refatorações estruturais, documentação e integração contínua.

O levantamento das PRs e dos commits apresentado neste documento foi atualizado em 01/12/2026, utilizando como referência o commit:

```text
3ae9eb1 docs: atualiza conferencias finais no diagnostico e no bloco 06
```

Esse commit corresponde à main após o merge da PR #21, acrescida dos commits da PR #22, coletados antes do seu merge. Uma coleta anterior utilizou o commit `223a4fc` (merge da PR #16).

- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Commit de referência](https://github.com/HianRick/pisciclean-backend-cleancode/commit/3ae9eb1)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)

### 2.3 Branches de desenvolvimento

| Branch | Objetivo | Smells relacionados |
|---|---|---|
| `docs/diagnostico-inicial` | Diagnóstico e planejamento. | — |
| `feat/002` | Configuração das ferramentas de qualidade. | — |
| `feat/003-test` | Testes do ServicoService. | — |
| `feat/004-test` | Testes do ClienteService e mappers. | — |
| `feat/005-test` | Testes dos serviços de conversas e mensagens. | — |
| `feat/006-test` | Testes do ClienteController. | — |
| `refactor/007-dead-code-comments` | Remoção de código morto e comentários. | CS-06 e CS-07 |
| `refactor/008-centraliza-mappers` | Centralização das conversões. | CS-04 e CS-05 |
| `refactor/009-unifica-mensagens` | Unificação das operações de mensagens. | CS-03 e CS-05 |
| `refactor/010-servico-responsabilidades` | Reorganização das responsabilidades dos serviços. | CS-01 e CS-09 |
| `refactor/011-desacopla-controller` | Desacoplamento do controller e introdução do enum Role. | CS-02 e CS-08 |
| `docs/012-documentacao-final` | Elaboração da documentação final. | — |
| `patriciamrs-patch-1` | Atualização do README e criação do índice. | — |
| `patriciamrs-patch-2` | Atualização do diagnóstico. | — |
| `ci/013-github-actions` | Configuração da integração contínua. | — |
| `chore/014-checkstyle-supressoes` | Supressões justificadas do Checkstyle. | CS-01 e ocorrências remanescentes |
| `docs/014-integra-documentacao-final` | Integração dos documentos na main. | — |
| `docs/015-evidencias-repositorio` | Consolidação das evidências do repositório. | — |
| `chore/016-checkstyle-bloqueante` | Ativação do Checkstyle bloqueante e registro das evidências finais. | — |
| `docs/017-consolida-resultados-finais` | Consolidação dos resultados e revisão da documentação. | — |

### 2.4 Estratégia de integração

As refatorações foram desenvolvidas em branches específicas, considerando as dependências entre as alterações.

```mermaid
flowchart TD
    A[Diagnostico e planejamento]
    B[Ferramentas e testes]
    C[007 - Dead Code e Comments]
    D[008 - Centralizacao dos mappers]
    E[009 - Unificacao das mensagens]
    F[010 - Responsabilidades dos services]
    G[011 - Desacoplamento do controller]
    H[Integracao continua]
    I[Documentacao]
    J[Supressoes do Checkstyle]
    K[Checkstyle bloqueante]
    L[Validacao final]

    A --> B --> C --> D --> E --> F --> G
    G --> H --> I --> J --> K --> L
```

O diagrama representa a organização lógica das etapas, não necessariamente a ordem cronológica exata dos merges.

Durante as integrações, algumas branches precisaram ser atualizadas com as alterações recentes da main.

```powershell
git fetch origin
git merge origin/main
```

Foram identificadas aprovações com status `DISMISSED`, indicando revisões descartadas após atualizações das branches. Entre os exemplos estão os PRs #3, #4, #5, #6, #7, #8, #9, #11 e #16, que posteriormente receberam aprovações válidas.

Foi priorizada a opção Create a merge commit, preservando os commits e os pontos de integração das alterações.

As branches dependentes foram mantidas durante o processo de integração para evitar a exclusão prematura de referências necessárias às demais PRs.

### 2.5 Recuperação da documentação

A PR #14 foi direcionada à branch `refactor/011-desacopla-controller`, em vez da main. Como a refatoração do controller já havia sido integrada, os documentos adicionados posteriormente não estavam presentes na branch principal.

A ausência dos arquivos foi identificada por meio do comando:

```powershell
git ls-tree -r --name-only origin/main -- docs
```

Para corrigir a situação, foi criada a branch `docs/014-integra-documentacao-final`, recuperando os seis documentos:

```powershell
git restore --source=docs/012-documentacao-final -- docs/01-analise-de-smells.md docs/02-cobertura-de-testes.md docs/03-ferramentas.md docs/04-arquitetura-e-dependencias.md docs/05-repositorio.md docs/06-documentacao.md
```

Também foi recuperado o histórico detalhado do Changelog.

Durante a atualização da branch, foi utilizado o Git Stash para preservar as alterações locais.

```powershell
git stash push -u -m "documentacao final em andamento"
git fetch origin
git merge origin/main
git stash pop
```

A documentação foi integrada corretamente à main por meio da PR #17.

**Evidências:**

- [PR #14 — Documentação inicial](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14)
- [PR #17 — Integração definitiva](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17)
- [Commit de recuperação — e44fde2](https://github.com/HianRick/pisciclean-backend-cleancode/commit/e44fde2)
- [Commit de merge — 7fdd346](https://github.com/HianRick/pisciclean-backend-cleancode/commit/7fdd346)

## 3. Convenção de commits

O projeto adotou Conventional Commits para padronizar as mensagens e facilitar a identificação das alterações.

Formato:

```text
tipo(escopo opcional): descricao da alteracao
```

| Tipo | Finalidade |
|---|---|
| `feat` | Implementação de funcionalidades. |
| `fix` | Correção de problemas. |
| `refactor` | Alterações estruturais no código. |
| `test` | Implementação ou atualização de testes. |
| `docs` | Alterações na documentação. |
| `chore` | Configuração e manutenção. |
| `ci` | Alterações na integração contínua. |
| `style` | Alterações de formatação sem impacto funcional. |

### 3.1 Exemplos registrados no histórico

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

A validação das mensagens foi integrada ao hook `commit-msg` do Husky e ao GitHub Actions.

### 3.2 Exceções identificadas

Alguns commits históricos não seguem integralmente a convenção adotada:

- `770aabb`: Adicionei arquivos CHANGELOG E LICENSE.
- `b4bbf61`: mensagem de merge contendo instruções do editor do Git.
- Mensagens automáticas geradas durante operações de merge.

Não foi realizada uma reescrita retroativa do histórico, preservando os registros reais do desenvolvimento.

**Evidências:**

- [Configuração do Commitlint](../commitlint.config.js)
- [Hook commit-msg](../.husky/commit-msg)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

## 4. Pull Requests

As alterações foram organizadas em PRs específicas, contendo objetivos, smells relacionados, técnicas aplicadas, testes e resultados das ferramentas de qualidade, quando aplicáveis.

O levantamento foi realizado em 01/12/2026, considerando as PRs #1 a #22. A PR #22 estava em revisão no momento da coleta.

### 4.1 Registro das Pull Requests

| PR | Alteração | Autor | Revisor com aprovação válida | Smells | Status |
|---|---|---|---|---|---|
| [#1](https://github.com/HianRick/pisciclean-backend-cleancode/pull/1) | Diagnóstico inicial. | Hian | Sem revisão registrada | — | Mergeada na main |
| [#2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2) | Ferramentas de qualidade. | Katleen | Patricia | — | Aprovada e mergeada |
| [#3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3) | Testes do ServicoService. | Katleen | Patricia | CS-01 | Aprovada e mergeada |
| [#4](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4) | Testes do ClienteService e mappers. | Katleen | Patricia | CS-02, CS-04 e CS-05 | Aprovada e mergeada |
| [#5](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5) | Testes de conversas e mensagens. | Katleen | Patricia | CS-03 e CS-09 | Aprovada e mergeada |
| [#6](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6) | Testes do ClienteController. | Katleen | Patricia | CS-08 | Aprovada e mergeada |
| [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Remoção de código morto e comentários. | Patricia | Katleen | CS-06 e CS-07 | Aprovada e mergeada |
| [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Centralização dos mappers. | Patricia | Katleen | CS-04 e CS-05 | Aprovada e mergeada |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação das mensagens. | Patricia | Katleen | CS-03 e CS-05 | Aprovada e mergeada |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Reorganização das responsabilidades. | Patricia | Hian | CS-01 e CS-09 | Aprovada e mergeada |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Desacoplamento do controller e enum Role. | Patricia | Hian | CS-02 e CS-08 | Aprovada e mergeada |
| [#12](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12) | README e índice. | Patricia | Katleen | — | Aprovada e mergeada |
| [#13](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13) | Atualização do diagnóstico. | Patricia | Katleen | — | Aprovada e mergeada |
| [#14](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14) | Documentação final. | Patricia | Sem revisão registrada | — | Mergeada em branch intermediária |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Integração contínua. | Hian | Patricia | — | Aprovada e mergeada |
| [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Supressões do Checkstyle. | Hian | Patricia | CS-01 e ocorrências remanescentes | Aprovada e mergeada |
| [#17](https://github.com/HianRick/pisciclean-backend-cleancode/pull/17) | Integração da documentação. | Patricia | Hian | — | Aprovada e mergeada |
| [#18](https://github.com/HianRick/pisciclean-backend-cleancode/pull/18) | Evidências de autoria e code review. | Patricia | Katleen | — | Aprovada e mergeada |
| [#19](https://github.com/HianRick/pisciclean-backend-cleancode/pull/19) | Ativação do Checkstyle bloqueante. | Patricia | Katleen | CS-01 e ocorrências remanescentes | Aprovada e mergeada |
| [#20](https://github.com/HianRick/pisciclean-backend-cleancode/pull/20) | Consolidação dos resultados finais. | Patricia | Katleen | — | Aprovada e mergeada |
| [#21](https://github.com/HianRick/pisciclean-backend-cleancode/pull/21) | Registros da validação final. | Patricia | Katleen | — | Aprovada e mergeada |
| [#22](https://github.com/HianRick/pisciclean-backend-cleancode/pull/22) | Conferência final das evidências e indicadores. | Hian | Em revisão | — | Aberta no momento da coleta |

Os smells associados às PRs de testes representam a relação dos testes com as refatorações posteriores.

O PR #16 configura exceções justificadas nas regras do linter, não representando a eliminação estrutural dos smells remanescentes.

### 4.2 Datas de criação, aprovação e integração

Os horários estão apresentados em UTC, conforme retornado pelo GitHub CLI.

| PR | Criação (UTC) | Aprovação válida (UTC) | Merge (UTC) |
|---|---|---|---|
| #1 | 19/11/2026 13:30:54 | Não registrada | 19/11/2026 13:34:17 |
| #2 | 29/11/2026 04:07:46 | 29/11/2026 17:28:46 | 30/11/2026 12:00:53 |
| #3 | 29/11/2026 04:35:44 | 30/11/2026 12:22:54 | 30/11/2026 12:30:52 |
| #4 | 29/11/2026 05:01:44 | 30/11/2026 12:32:36 | 30/11/2026 12:32:55 |
| #5 | 29/11/2026 05:15:37 | 30/11/2026 12:36:28 | 30/11/2026 12:37:11 |
| #6 | 29/11/2026 05:40:43 | 30/11/2026 12:38:50 | 30/11/2026 12:39:06 |
| #7 | 30/11/2026 15:02:14 | 30/11/2026 22:48:35 | 30/11/2026 22:49:29 |
| #8 | 30/11/2026 15:37:41 | 30/11/2026 22:52:20 | 30/11/2026 22:52:38 |
| #9 | 30/11/2026 17:13:35 | 30/11/2026 22:53:44 | 30/11/2026 22:53:54 |
| #10 | 30/11/2026 18:16:59 | 01/12/2026 00:23:25 | 01/12/2026 00:23:37 |
| #11 | 30/11/2026 18:43:26 | 01/12/2026 01:00:23 | 01/12/2026 01:00:33 |
| #12 | 30/11/2026 19:08:41 | 01/12/2026 02:02:38 | 01/12/2026 02:02:47 |
| #13 | 30/11/2026 19:14:49 | 01/12/2026 02:16:55 | 01/12/2026 02:17:08 |
| #14 | 30/11/2026 19:45:08 | Não registrada | 01/12/2026 01:11:55 |
| #15 | 01/12/2026 00:32:18 | 01/12/2026 01:16:28 | 01/12/2026 01:16:45 |
| #16 | 01/12/2026 02:04:12 | 01/12/2026 03:04:49 | 01/12/2026 03:04:58 |
| #17 | 01/12/2026 02:56:59 | 01/12/2026 02:58:22 | 01/12/2026 02:58:38 |
| #18 | 01/12/2026 03:39:36 | 01/12/2026 03:40:19 | 01/12/2026 03:40:39 |
| #19 | 01/12/2026 03:55:07 | 01/12/2026 03:55:34 | 01/12/2026 03:56:33 |
| #20 | 01/12/2026 04:32:08 | 01/12/2026 04:33:22 | 01/12/2026 04:33:30 |
| #21 | 01/12/2026 04:44:41 | 01/12/2026 04:45:37 | 01/12/2026 04:45:46 |
| #22 | 01/12/2026 12:40:55 | Em revisão | — |

Todas as 19 aprovações válidas identificadas foram realizadas por integrantes diferentes dos autores e ocorreram antes dos respectivos merges.

As datas demonstram a sequência incremental das atividades.

### 4.3 Pull Requests de refatoração

| PR | Técnicas principais | Evidências |
|---|---|---|
| #7 | Remove Dead Code, Remove Parameter e remoção de comentários. | [Relatórios](evidencias/02-dead-code-comments/) |
| #8 | Move Method e reutilização de métodos existentes. | [Relatórios](evidencias/03-centralizacao-mappers/) |
| #9 | Move Method, Rename Method, Introduce Parameter Object e Extract Method. | [Relatórios](evidencias/04-unificacao-servicos/) |
| #10 | Extract Class, Move Method, Extract Method, Hide Delegate e Replace Magic Number with Symbolic Constant. | [Relatórios](evidencias/05-large-class-message-chains/) |
| #11 | Move Method, Introduce Parameter Object, Replace Type Code with Class e utilização de DTOs. | [Relatórios](evidencias/06-controller-primitive-obsession/) |

As cinco PRs de refatoração estrutural contemplaram os nove code smells catalogados.

O requisito de pelo menos seis PRs no total foi superado, considerando o conjunto de atividades desenvolvidas.

Os detalhes técnicos estão disponíveis em [Análise de Code Smells](01-analise-de-smells.md).

### 4.4 Template de Pull Request

Foi configurado um template para padronizar as descrições das PRs, contemplando:

- Identificação do code smell.
- Técnica de refatoração aplicada.
- Testes relacionados.
- Verificação do linter.
- Cobertura de testes.
- Evidências das alterações.

**Evidências:**

- [Template de Pull Request](../.github/pull_request_template.md)
- [Commit de inclusão do template](https://github.com/HianRick/pisciclean-backend-cleancode/commit/20cbd9e)

### 4.5 Resumo quantitativo

| Indicador | Quantidade |
|---|---:|
| Pull Requests registradas | 22 |
| Pull Requests mergeadas | 21 |
| Mergeadas diretamente na main | 20 |
| Mergeadas em branch intermediária | 1 |
| Em revisão no momento da coleta | 1 (#22) |
| Com aprovação registrada | 19 |
| Sem aprovação registrada | 2 (#1 e #14) |
| Com comentário substantivo identificado | 13 |
| Sem comentário substantivo identificado | 8 |
| PRs de refatoração estrutural | 5 |

Os indicadores de aprovação e comentários consideram as 21 PRs mergeadas. A PR #22 não está incluída por estar em revisão no momento da coleta.

## 5. Code Review

As revisões consideraram a legibilidade, separação de responsabilidades, preservação dos comportamentos existentes, adequação dos testes, segurança, documentação e resultados das ferramentas de qualidade.

### 5.1 Classificação dos comentários

| Classificação | Descrição |
|---|---|
| `[BLOQUEANTE]` | Problema que deve ser corrigido antes da aprovação e integração da PR. |
| `[NÃO BLOQUEANTE]` | Sugestão de melhoria que deve ser avaliada e tratada, sem impedir necessariamente a aprovação. |

A classificação foi identificada nos comentários registrados originalmente no GitHub.

### 5.2 Registro dos comentários e correções

| PR | Revisor | Arquivo | Classificação | Apontamento | Tratamento |
|---|---|---|---|---|---|
| #2 | Patricia | `.husky/pre-commit` | Não bloqueante | Ativar o Checkstyle bloqueante após as refatorações. | Encaminhado para a etapa final e posteriormente implementado. |
| #3 | Patricia | `ServicoServiceTest.java` | Não bloqueante | Encadear assertions relacionadas. | Assertions reorganizadas. |
| #4 | Patricia | `MensagemMapperTest.java` | Não bloqueante | Adicionar limite superior à validação do timestamp. | Utilização de `isBetween(antes, depois)`. |
| #5 | Patricia | `ConversaServiceTest.java` | Não bloqueante | Verificar que o repository não seja consultado quando a conversa não existe. | Inclusão de `verify(mensagemRepository, never())`. |
| #6 | Patricia | `ClienteControllerTest.java` | Não bloqueante | Verificar a delegação da atualização ao serviço. | Inclusão de `verify(clienteService).updateCliente(...)`. |
| #7 | Katleen | `ClienteRepository.java` | Não bloqueante | Método `existsByLogin` sem utilização. | Remoção do método. |
| #8 | Katleen | `ConversaMapper.java` | Não bloqueante | Organização inadequada dos atributos, construtor e indentação. | Reorganização da classe. |
| #9 | Katleen | `MensagemService.java` | Não bloqueante | Duplicação da busca e validação de propriedade. | Extração do método `buscarConversaDoCliente`. |
| #10 | Hian | `ResumoChatGenerator.java` | Não bloqueante | Textos fixos sem constantes simbólicas. | Extração de constantes textuais. |
| #11 | Hian | `ClienteService.java` | Bloqueante | Exposição da senha na resposta do cadastro. | Criação do ClienteCadastroOutputDTO e adaptação dos testes. |
| #12 | Katleen | `README.md` | Bloqueante | Caminho incorreto do baseline e ausência do índice. | Correção do caminho e criação de `docs/README.md`. |
| #13 | Katleen | `DIAGNOSTICO.md` | Bloqueante | Referências incorretas, duplicações e nomes de branches. | Atualização das referências e remoção das inconsistências. |
| #15 | Patricia | `.github/workflows/ci.yml` | Não bloqueante | Ausência de limite de duração dos jobs. | Inclusão de `timeout-minutes`. |

### 5.3 Evidências dos comentários e commits de correção

| PR | Comentário original | Resposta ou confirmação | Correção |
|---|---|---|---|
| #2 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2#discussion_r4732012986) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2#discussion_r4732316161) | [Configuração final](../pom.xml) |
| #3 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3#discussion_r4732036419) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3#discussion_r4732402976) | [f0e0b06](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f0e0b06) |
| #4 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4#discussion_r4732055560) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4#discussion_r4732443460) | [f8db8b0](https://github.com/HianRick/pisciclean-backend-cleancode/commit/f8db8b0) |
| #5 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5#discussion_r4732164648) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5#discussion_r4732470938) | [736ec77](https://github.com/HianRick/pisciclean-backend-cleancode/commit/736ec77) |
| #6 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6#discussion_r4732185528) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6#discussion_r4732490637) | [9e92ea0](https://github.com/HianRick/pisciclean-backend-cleancode/commit/9e92ea0) |
| #7 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7#discussion_r4742734244) | — | [322743c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/322743c) |
| #8 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8#discussion_r4742907912) | — | [00b606c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/00b606c) |
| #9 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9#discussion_r4743034651) | — | [a848322](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a848322) |
| #10 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10#discussion_r4747314015) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10#discussion_r4747458924) | [b226247](https://github.com/HianRick/pisciclean-backend-cleancode/commit/b226247) |
| #11 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747583335) e [Confirmação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747703619) | [140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4) |
| #12 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12#discussion_r4747845472) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12#discussion_r4748105434) | [9f7c59d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/9f7c59d) |
| #13 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13#discussion_r4747875510) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13#discussion_r4748284088) | [8b3d65d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/8b3d65d) |
| #15 | [Comentário](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747814312) | [Resposta](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15#discussion_r4747863884) | [84cf89f](https://github.com/HianRick/pisciclean-backend-cleancode/commit/84cf89f) |

O apontamento do PR #2 foi implementado posteriormente, após a redução das violações do Checkstyle e a configuração das supressões justificadas.

As evidências dessa implementação estão disponíveis na pasta [07-validacao-final](evidencias/07-validacao-final/).

### 5.4 Exemplos de code review

#### Comentário não bloqueante — PR #7

Durante a revisão da remoção de código morto, Katleen identificou que o método `existsByLogin` do ClienteRepository não era utilizado.

O método foi removido, complementando o tratamento do CS-06 — Dead Code.

| Informação | Registro |
|---|---|
| Autora | Patricia |
| Revisora | Katleen |
| Classificação | Não bloqueante |
| Correção | Remoção do método sem utilização |
| Commit | [322743c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/322743c) |
| Aprovação | 30/11/2026 22:48:35 UTC |
| Merge | 30/11/2026 22:49:29 UTC |

[Comentário original](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7#discussion_r4742734244)

#### Comentário bloqueante — PR #11

Durante a revisão do desacoplamento do ClienteController, Hian identificou que o DTO inicialmente utilizado na resposta do cadastro ainda continha a senha do cliente.

A correção envolveu a criação do `ClienteCadastroOutputDTO`, atualização do mapper, serviço e controller, além da adaptação dos testes para verificar a ausência da senha no JSON retornado.

| Informação | Registro |
|---|---|
| Autora | Patricia |
| Revisor | Hian |
| Classificação | Bloqueante |
| Smell relacionado | CS-08 — Inappropriate Intimacy |
| Correção | Separação dos DTOs de entrada e saída |
| Commit | [140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4) |
| Aprovação | 01/12/2026 01:00:23 UTC |
| Merge | 01/12/2026 01:00:33 UTC |

**Evidências:**

- [Comentário bloqueante](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882)
- [Resposta da autora](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747583335)
- [Confirmação da correção pelo revisor](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747703619)
- [Pull Request e aprovação](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

Essa alteração representa uma correção pontual de segurança, documentada no diagnóstico e no Changelog.

#### Comentário não bloqueante — PR #15

Durante a revisão do workflow, Patricia sugeriu estabelecer limites de duração para os jobs, evitando execuções prolongadas.

Foram configurados os seguintes limites:

| Job | Timeout |
|---|---:|
| build | 15 minutos |
| commitlint | 5 minutos |

Segundo a resposta do autor, os limites consideraram os tempos observados na primeira execução: 57 segundos para o build e 11 segundos para o commitlint.

A alteração foi registrada no commit [84cf89f](https://github.com/HianRick/pisciclean-backend-cleancode/commit/84cf89f), aprovada e integrada antes do merge.

### 5.5 Resumo dos comentários

Para a contabilização, foi considerado um apontamento principal classificado por PR.

| Indicador | Quantidade |
|---|---:|
| PRs com apontamento principal substantivo | 13 |
| Apontamentos principais não bloqueantes | 10 |
| Apontamentos principais bloqueantes | 3 |
| PRs sem apontamento substantivo identificado | 8 |
| PRs com commits de correção identificados na coleta | 12 |
| Apontamentos encaminhados para implementação posterior | 1 |

Os três apontamentos principais bloqueantes, registrados nos PRs #11, #12 e #13, receberam correções antes dos respectivos merges.

O apontamento do PR #2, encaminhado para implementação posterior, foi tratado na etapa de ativação do Checkstyle bloqueante.

A resolução formal das discussões de code review foi confirmada na interface do GitHub.

### 5.6 Exceções identificadas

| PR | Situação |
|---|---|
| #1 | Mergeada na main sem revisão ou aprovação registrada. |
| #2 | Comentário substantivo registrado, com implementação do bloqueio do Checkstyle realizada em etapa posterior. |
| #11 | Sugestão adicional não bloqueante para renomear `toCadastroDTO` para `toCadastroOutputDTO`, cuja implementação não foi confirmada. |
| #14 | Mergeada em uma branch intermediária sem revisão ou aprovação registrada. |
| #16 | Aprovação registrada, mas sem comentário substantivo identificado na coleta. |
| #17 | Aprovação registrada, mas sem comentário substantivo identificado na coleta. |
| #18 a #21 | Aprovação registrada, mas sem comentário substantivo. Integradas cerca de um minuto após a abertura, na consolidação final da documentação. |

O PR #14 foi sucedido pelo PR #17, que integrou corretamente a documentação à main e recebeu aprovação de outro integrante.

Entretanto, essa integração posterior não modifica a ausência de aprovação no PR #14.

No PR #16, também foi identificada uma revisão descartada de Katleen. A aprovação válida antes do merge foi realizada por Patricia.

Essas ocorrências foram preservadas como parte do histórico real do projeto, sem criação retroativa de evidências.

## 6. Participação dos integrantes

Conforme os requisitos da disciplina, cada integrante deve ser autor de pelo menos duas PRs e revisor de pelo menos duas PRs de colegas.

### 6.1 Distribuição das atividades

| Integrante | Atividades |
|---|---|
| Patricia Morais | Cinco etapas principais de refatoração, documentação, atualização do README e diagnóstico, revisão dos testes e das configurações de qualidade. |
| Hian Rick | Diagnóstico inicial, integração contínua, supressões do Checkstyle e revisão das refatorações e documentação. |
| Katleen Martins | Configuração inicial das ferramentas, testes de caracterização e revisão das refatorações e documentação. |

### 6.2 Autoria e revisão das Pull Requests

| Integrante | PRs de autoria | PRs aprovadas de colegas | PRs com comentários substantivos |
|---|---|---|---|
| Patricia | #7, #8, #9, #10, #11, #12, #13, #14, #17, #18, #19, #20 e #21 | #2, #3, #4, #5, #6, #15 e #16 | #2, #3, #4, #5, #6 e #15 |
| Hian | #1, #15, #16 e #22 | #10, #11 e #17 | #10 e #11 |
| Katleen | #2, #3, #4, #5 e #6 | #7, #8, #9, #12, #13, #18, #19, #20 e #21 | #7, #8, #9, #12 e #13 |

### 6.3 Consolidação da participação

| Integrante | PRs de autoria | PRs aprovadas | PRs com comentários substantivos | Mínimo quantitativo |
|---|---:|---:|---:|---|
| Patricia | 13 | 7 | 6 | Atendido |
| Hian | 4 | 3 | 2 | Atendido |
| Katleen | 5 | 9 | 5 | Atendido |
| **Total** | **22** | **19** | **13** | — |

Foram contabilizadas PRs distintas, desconsiderando aprovações descartadas, aprovações repetidas e comentários realizados pelos próprios autores.

Os três integrantes atingiram o mínimo quantitativo de autoria e revisão de PRs.

Também foram identificados comentários substantivos de cada integrante em pelo menos duas PRs distintas de colegas.

Os valores correspondem às PRs #1 a #22. A aprovação e os comentários da PR #22 não estão incluídos, pois ela estava em revisão no momento da coleta.

O atendimento integral dos requisitos qualitativos de revisão deve considerar as exceções registradas na seção 5.6.

## 7. Integração contínua e hooks

A integração contínua foi implementada por meio do PR #15, complementando as verificações locais realizadas pelos hooks do Git.

### 7.1 Verificações locais

| Hook | Ferramenta | Finalidade |
|---|---|---|
| `pre-commit` | Checkstyle | Verificar os padrões de código antes do commit. |
| `commit-msg` | Commitlint | Validar as mensagens de commit. |

Hook pre-commit:

```bash
./mvnw -q -B checkstyle:check
```

Hook commit-msg:

```bash
npx --no -- commitlint --edit "$1"
```

Após as refatorações e a configuração das supressões justificadas, o Checkstyle foi configurado em modo bloqueante:

```xml
<checkstyle.fail>true</checkstyle.fail>
```

Com essa configuração, violações não suprimidas podem impedir a criação do commit quando o hook estiver instalado e ativo.

### 7.2 GitHub Actions

O workflow executa verificações nas Pull Requests direcionadas à main e nos pushes realizados nessa branch.

| Job | Responsabilidade | Ambiente | Timeout |
|---|---|---|---|
| build | Compilação, testes, Checkstyle e JaCoCo. | Java 17 e Maven Wrapper | 15 minutos |
| commitlint | Validação das mensagens dos commits das PRs. | Node.js 20 | 5 minutos |

Comando do job de build:

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O relatório do JaCoCo é configurado para publicação como artefato `jacoco-report`.

O OWASP Dependency Check permanece configurado no projeto, mas sua execução é ignorada nesse fluxo. Portanto, o sucesso do pipeline não comprova a ausência de vulnerabilidades nas dependências.

### 7.3 Integração das verificações em duas etapas

| Verificação | Ambiente local | Integração contínua |
|---|---|---|
| Linter | Checkstyle no pre-commit | Checkstyle no job build |
| Mensagens de commit | Commitlint no commit-msg | Job commitlint |
| Testes automatizados | Maven | Job build |
| Cobertura de código | JaCoCo | Job build e publicação do relatório |

O linter e o Commitlint estão configurados em duas etapas do fluxo de desenvolvimento.

### 7.4 Fluxo de desenvolvimento e integração

```mermaid
flowchart TD
    A[Alteracao em uma branch]
    B[Hooks locais]
    C[Commit e push]
    D[Pull Request]
    E[GitHub Actions]
    F[SonarQube Cloud]
    G[Code Review]
    H{Checks e review aprovados?}
    I[Corrigir apontamentos]
    J[Merge na main]
    K[Execucao do CI na main]

    A --> B --> C --> D
    D --> E
    D --> F
    D --> G
    E --> H
    F --> H
    G --> H
    H -->|Nao| I
    I --> A
    H -->|Sim| J --> K
```

O diagrama representa o fluxo previsto para as alterações.

A obrigatoriedade administrativa dos checks e das aprovações depende das regras de proteção configuradas no GitHub.

### 7.5 SonarQube Cloud

O SonarQube Cloud foi utilizado como ferramenta complementar nas análises das Pull Requests.

Durante a unificação das mensagens, foram realizados ajustes nos métodos `equals`, `hashCode` e `toString` do record MensagemInput, acompanhados da inclusão de testes específicos.

| Commit | Alteração |
|---|---|
| [a79c174](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a79c174) | Correção de apontamentos do SonarQube. |
| [7522f26](https://github.com/HianRick/pisciclean-backend-cleancode/commit/7522f26) | Inclusão dos testes de MensagemInput. |
| [a29c08d](https://github.com/HianRick/pisciclean-backend-cleancode/commit/a29c08d) | Atualização das evidências. |

Nas PRs finais ([#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) a [#21](https://github.com/HianRick/pisciclean-backend-cleancode/pull/21)), todas registraram **Quality Gate passed** ([print da PR #21](evidencias/08-configuracoes-repositorio/sonar-quality-gate.png)).

### 7.6 Supressões e ativação do Checkstyle bloqueante

O PR #16 introduziu o arquivo `checkstyle-suppressions.xml` e atualizou as configurações necessárias para carregar as exceções justificadas.

| Arquivo ou grupo | Regras suprimidas | Justificativa |
|---|---|---|
| `Mensagem.java` | MemberName, MethodName e ParameterName | Preservação dos contratos existentes. |
| Repositories | MethodName | Convenções de consultas derivadas do Spring Data JPA. |
| `ServicoDTO.java` | ParameterNumber | Preservação da estrutura de transporte dos dados. |
| `ServicoService.java` | ParameterNumber | Manutenção da injeção explícita das dependências necessárias. |

As exceções foram delimitadas por arquivos e regras, podendo também abranger futuras ocorrências das mesmas regras nesses componentes.

Após a integração das supressões, foi criada a branch `chore/016-checkstyle-bloqueante` para ativar a falha obrigatória por violações não suprimidas e registrar as evidências finais.

### 7.7 Resultados da validação final

A validação foi realizada em 01/12/2026.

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
| Violações iniciais do Checkstyle | 34 |
| Violações após as refatorações | 13 |
| Redução por refatoração | 61,8% |
| Violações não suprimidas | 0 |
| Checkstyle bloqueante | Ativado |
| Resultado do build local | BUILD SUCCESS |

A redução de 34 para 13 violações corresponde às melhorias estruturais. As ocorrências remanescentes receberam supressões justificadas.

O Spotless, previsto no diagnóstico, não foi adotado. A formatação global ao final do projeto produziria um diff amplo sem relação direta com as refatorações. A consistência de estilo ficou a cargo do Checkstyle e do formatador da IDE.

**Evidências:**

- [PR #15 — Integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [PR #16 — Supressões](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)
- [Workflow de CI](../.github/workflows/ci.yml)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Configuração das supressões](../checkstyle-suppressions.xml)
- [Validação final](evidencias/07-validacao-final/)
- [Ferramentas de Qualidade](03-ferramentas.md)

## 8. Proteção das branches

As regras foram conferidas em 01/12/2026 nas configurações do repositório (Settings → Branches).

### 8.1 Proteção da branch original

| Regra ou verificação | Situação |
|---|---|
| Preservação do commit registrado no diagnóstico | Confirmada (`6c43824`) |
| Impedir alterações e pushes diretos | Confirmada (Lock branch) |
| Impedir exclusão | Confirmada |
| Impedir force push | Confirmada |
| Aplicar as regras também a administradores | Não configurada |

### 8.2 Proteção da branch main

| Regra | Situação |
|---|---|
| Exigir Pull Request | Confirmada |
| Exigir pelo menos uma aprovação de outro integrante | Confirmada (1 aprovação) |
| Invalidar aprovações após novas alterações | Confirmada (dismiss stale reviews) |
| Exigir resolução das discussões | Confirmada |
| Exigir aprovação dos checks | Confirmada: **Build, testes e Checkstyle** e **Commitlint** |
| Exigir atualização da branch antes do merge | Não configurada; as atualizações foram feitas manualmente (Update branch) |
| Impedir force push | Confirmada |
| Impedir exclusão | Confirmada |
| Aplicar as regras também a administradores | Não configurada |

Mesmo sem a regra para administradores, todas as alterações na `main` foram integradas por Pull Request, conforme o histórico da seção 9.

### 8.3 Checks de qualidade

| Check ou mecanismo | Situação |
|---|---|
| Build | Check obrigatório no GitHub Actions |
| Testes automatizados | Integrados ao build |
| Checkstyle | Integrado ao build, em modo bloqueante |
| Commitlint | Check obrigatório, em job específico |
| JaCoCo | Integrado ao build e publicado como artefato |
| SonarQube Cloud | Quality Gate comentado nas PRs (não obrigatório) |
| Spotless | Não adotado |

**Evidências:**

- [Proteção da main: PR e aprovações](evidencias/08-configuracoes-repositorio/protecao-main-1.png)
- [Proteção da main: checks e conversas](evidencias/08-configuracoes-repositorio/protecao-main-2.png)
- [Proteção da original: Lock branch](evidencias/08-configuracoes-repositorio/protecao-original.png)
- [Execução em PR com os dois checks](evidencias/08-configuracoes-repositorio/actions-pr.png)
- [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

## 9. Histórico de desenvolvimento

O histórico do Git permite acompanhar a evolução incremental e identificar as contribuições realizadas desde a versão original.

Os dados desta seção foram atualizados em 01/12/2026, considerando o commit `3ae9eb1`: a main após o merge do PR #21 (`ad30f7c`) acrescida dos commits do PR #22, coletados antes do seu merge.

### 9.1 Histórico de commits

Comando utilizado:

```powershell
git --no-pager log --oneline --graph --no-decorate origin/original..3ae9eb1
```

Saída obtida:

```text
* 3ae9eb1 docs: atualiza conferencias finais no diagnostico e no bloco 06
* 1ea5ffd docs: confirma protecoes das branches, issues e quality gate
* dd54dbd docs: registra checks obrigatorios, quality gate e modelos de ia
* 4b09bbb docs: registra evidencias do cloc e das configuracoes do repositorio
* 7ec77a3 docs: corrige cobertura de linhas para 413/454 conforme CI
*   ad30f7c Merge pull request #21 from HianRick/docs/018-complementa-evidencias-finais
|\
| * db50eed docs: complementa registros da validacao final
|/
*   fecb68f Merge pull request #20 from HianRick/docs/017-consolida-resultados-finais
|\
| * adbe9c4 docs: consolida resultados finais e simplifica documentacao
|/
*   c3dfe70 Merge pull request #19 from HianRick/chore/016-checkstyle-bloqueante
|\
| * 2a79cd7 chore: ativa checkstyle bloqueante e registra evidencias finais
|/
*   8170a69 Merge pull request #18 from HianRick/docs/015-evidencias-repositorio
|\
| * 254f4de docs: complementa evidencias de autoria e code review
|/
*   223a4fc Merge pull request #16 from HianRick/chore/014-checkstyle-supressoes
|\
| *   d82fb46 Merge remote-tracking branch 'origin/main' into chore/014-checkstyle-supressoes
| |\
| |/
|/|
* |   7fdd346 Merge pull request #17 from HianRick/docs/014-integra-documentacao-final
|\ \
| * | e44fde2 docs: integra documentacao final e restaura referencias
|/ /
* |   2023d87 Merge pull request #13 from HianRick/patriciamrs-patch-2
|\ \
| * | 8b3d65d docs: corrige referencias e inconsistencias do diagnostico
| * |   69e1cb6 Merge remote-tracking branch 'origin/main' into patriciamrs-patch-2
| |\ \
| |/ /
|/| |
* | |   49fed42 Merge pull request #12 from HianRick/patriciamrs-patch-1
|\ \ \
| * | | 9f7c59d docs: corrige estrutura do projeto e adiciona indice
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
| * | 84cf89f ci: adiciona timeout aos jobs do workflow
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
| * | | b226247 refactor: extrai constantes textuais do ResumoChatGenerator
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
| * | | | a848322 refactor: centraliza validacao de propriedade da conversa
* | | | |   2491a3f Merge pull request #8 from HianRick/refactor/008-centraliza-mappers
|\ \ \ \ \
| * | | | | 00b606c style: ajusta organizacao e indentacao do ConversaMapper
* | | | | |   01f1a6c Merge pull request #7 from HianRick/refactor/007-dead-code-comments
|\ \ \ \ \ \
| |_|_|_|_|/
|/| | | | |
| * | | | | 322743c refactor: remove metodo nao utilizado do ClienteRepository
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
| *   4076ba6 Merge remote-tracking branch 'origin/main' into feat/006-test
| |\
| |/
|/|
* |   336e5fd test: adiciona testes do ConversaService e MensagemService (#5)
|\ \
| * \   6b81fa6 Merge remote-tracking branch 'origin/main' into feat/005-test
| |\ \
| |/ /
|/| |
* | |   abdda5a test: adiciona testes do ClienteService e mappers (#4)
|\ \ \
| * \ \   f15453e Merge remote-tracking branch 'origin/main' into feat/004-test
| |\ \ \
| |/ / /
|/| | |
* | | |   ca91341 test: adiciona testes do ServicoService (#3)
|\ \ \ \
| * \ \ \   c9ec05d Merge remote-tracking branch 'origin/main' into feat/003-test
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
| * d2b0e1d chore: configura Checkstyle, JaCoCo, commitlint e hooks
|/
* 20cbd9e docs: adiciona template de pull request
* 770aabb Adicionei arquivos CHANGELOG E LICENSE
* 7489514 Merge pull request #1 from HianRick/docs/diagnostico-inicial
* 364547c docs: adicionar diagnóstico inicial e plano de refatoração
```

O histórico demonstra o desenvolvimento incremental, incluindo diagnóstico, configuração das ferramentas, implementação dos testes, refatorações, correções de review, documentação e integração contínua.

A opção `--no-decorate` omite as referências de branches locais, que variam conforme o ambiente de cada integrante. O commit de merge do próprio PR #22 não aparece na saída, pois a coleta foi feita antes da integração.

### 9.2 Quantidade de commits por autor

Comando utilizado:

```powershell
git shortlog -sn origin/original..3ae9eb1
```

Saída obtida:

```text
    50  patricia
    11  Katleenmm
    10  Patricia Morais
     9  “Katleenmm”
     6  HianRick
     6  Your Name
     4  Hian
```

Foram contabilizados 96 commits, incluindo commits de merge.

Também foi utilizado o comando:

```powershell
git shortlog -sne origin/original..3ae9eb1
```

A consulta permitiu associar os registros `patricia` e `Patricia Morais`, assim como `Hian` e `HianRick`.

Os registros relacionados a Katleen foram agrupados considerando os nomes de autoria e as contribuições identificadas.

### 9.3 Commits com identificação genérica

Seis commits foram registrados com a identidade `Your Name` e o endereço genérico `you@example.com`.

Comando utilizado:

```powershell
git --no-pager log origin/original..3ae9eb1 --author="you@example.com" --oneline --no-decorate
```

Resultado:

```text
d82fb46 Merge remote-tracking branch 'origin/main' into chore/014-checkstyle-supressoes
86bcf14 chore: adiciona supressoes justificadas ao checkstyle
84cf89f ci: adiciona timeout aos jobs do workflow
b36f3e8 ci: adiciona timeout aos jobs do workflow
dea478f docs: registra workflow de CI no changelog
2138571 ci: adiciona workflow de testes, checkstyle e commitlint
```

| Commit | Alteração | PR |
|---|---|---|
| `d82fb46` | Atualização da branch de supressões. | #16 |
| `86bcf14` | Supressões justificadas do Checkstyle. | #16 |
| `84cf89f` | Inclusão de timeout nos jobs. | #15 |
| `b36f3e8` | Inclusão de timeout nos jobs. | #15 |
| `dea478f` | Registro do CI no Changelog. | #15 |
| `2138571` | Configuração do workflow de CI. | #15 |

As duas PRs são de autoria de Hian Rick, que confirmou a autoria dos seis commits. A identidade genérica decorreu da ausência de `user.name` e `user.email` configurados no Git da máquina utilizada.

Não foi realizada uma reescrita retroativa do histórico.

### 9.4 Consolidação dos commits

| Integrante | Registros no shortlog | Quantidade |
|---|---|---:|
| Patricia Morais | `patricia` (50) e `Patricia Morais` (10) | 60 |
| Katleen Martins | `Katleenmm` (11) e `“Katleenmm”` (9) | 20 |
| Hian Rick | `HianRick` (6), `Hian` (4) e `Your Name` (6) | 16 |
| **Total** | | **96** |

A quantidade de commits complementa a análise de participação, mas não substitui os critérios de autoria e revisão das PRs.

### 9.5 Commits de integração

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
| #18 | [8170a69](https://github.com/HianRick/pisciclean-backend-cleancode/commit/8170a69) | Evidências de autoria e code review |
| #19 | [c3dfe70](https://github.com/HianRick/pisciclean-backend-cleancode/commit/c3dfe70) | Checkstyle bloqueante |
| #20 | [fecb68f](https://github.com/HianRick/pisciclean-backend-cleancode/commit/fecb68f) | Consolidação dos resultados finais |
| #21 | [ad30f7c](https://github.com/HianRick/pisciclean-backend-cleancode/commit/ad30f7c) | Registros da validação final |

O PR #14 não consta entre os commits de integração direta à main, pois foi mergeado em uma branch intermediária. Seu conteúdo foi recuperado posteriormente pelo PR #17.

### 9.6 Atualização do levantamento

A primeira coleta, associada ao commit `223a4fc`, registrou 17 PRs e 83 commits. Após ela, foram integradas as PRs #18 a #21 e aberta a PR #22 (conferência final).

Os quantitativos desta seção e das seções 4 e 6 foram atualizados para 22 PRs e 96 commits, coletados no commit `3ae9eb1`, antes do merge da PR #22.

## 10. Atendimento aos requisitos do repositório

| Requisito | Situação | Evidência |
|---|---|---|
| Repositório público | Confirmado | [Repositório](https://github.com/HianRick/pisciclean-backend-cleancode) |
| Branch original criada | Atendido | Branch original |
| Preservação do commit original | Confirmada | Hash `6c43824b5ad28168fea1ef32f2d9c9f144392468` |
| Proteção da original contra push | Confirmada (Lock branch) | Seção 8.1 |
| Main contendo a versão refatorada | Atendido | PRs #7 a #11 |
| Conventional Commits | Adotado, com exceções históricas | Histórico de commits |
| Commitlint no hook commit-msg | Configurado | `.husky/commit-msg` |
| Commitlint no CI | Implementado | PR #15 |
| Linter no pre-commit | Configurado | `.husky/pre-commit` |
| Linter no CI | Implementado | PR #15 |
| Formatação do código | Formatador da IDE e verificação pelo Checkstyle | Decisão registrada |
| Formatador automatizado Spotless | Não adotado | Documento 03 |
| Uma PR por etapa principal de refatoração | Cinco etapas documentadas | PRs #7 a #11 |
| Pelo menos seis PRs no total | Atendido | 22 PRs |
| Pelo menos duas PRs de autoria por integrante | Atendido | Patricia: 13; Hian: 4; Katleen: 5 |
| Pelo menos duas revisões por integrante | Mínimo quantitativo atendido | Patricia: 7; Hian: 3; Katleen: 9 aprovações |
| Aprovação de outro integrante em cada PR | Parcialmente atendido | 19 de 21 PRs mergeadas (exceções: #1 e #14) |
| Comentários substantivos classificados em cada PR | Parcialmente atendido | 13 de 21 PRs mergeadas (exceções na seção 5.6) |
| Pelo menos duas PRs com comentários substantivos por integrante | Atendido | Patricia: 6; Hian: 2; Katleen: 5 |
| Resolução formal das discussões | Confirmada | Histórico de code reviews das Pull Requests |
| Template de Pull Request | Implementado | `.github/pull_request_template.md` |
| Proteção administrativa da main | Confirmada | Seção 8.2 |
| Checks obrigatórios | Confirmados (Build e Commitlint) | Seção 8.2 |
| Histórico incremental | Atendido | Datas, commits e merges |
| Saída do git log --oneline --graph | Registrada | Seção 9.1 |
| Saída do git shortlog -sn | Registrada | Seção 9.2 |
| Documentação das refatorações | Integrada | PR #17 |
| Evidências do Checkstyle e JaCoCo | Organizadas por etapa | Diretório de evidências |
| Integração contínua | Implementada | PR #15 |
| Supressões justificadas | Implementadas | PR #16 |
| Checkstyle bloqueante | Ativado | `pom.xml` e validação final |
| Resultados finais dos Quality Gates |  Quality Gate passed (#16 a #21) |  Seção 7.5 |

Os três integrantes atingiram os requisitos quantitativos individuais de autoria e revisão.

As exceções identificadas no processo de revisão foram registradas de forma transparente na seção 5.6.

## Evidências

### Repositório

- [Repositório do projeto](https://github.com/HianRick/pisciclean-backend-cleancode)
- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)
- [Commit de referência da coleta](https://github.com/HianRick/pisciclean-backend-cleancode/commit/3ae9eb1)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Issues](https://github.com/HianRick/pisciclean-backend-cleancode/issues)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)

### Configurações

- [Template de Pull Request](../.github/pull_request_template.md)
- [Checkstyle](../checkstyle.xml)
- [Supressões do Checkstyle](../checkstyle-suppressions.xml)
- [Commitlint](../commitlint.config.js)
- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração Maven](../pom.xml)
- [Dependências npm](../package.json)
- [Workflow de CI](../.github/workflows/ci.yml)

### Configurações do repositório

- [Proteção da main: PR e aprovações](evidencias/08-configuracoes-repositorio/protecao-main-1.png)
- [Proteção da main: checks e conversas](evidencias/08-configuracoes-repositorio/protecao-main-2.png)
- [Proteção da original](evidencias/08-configuracoes-repositorio/protecao-original.png)
- [Execuções do CI](evidencias/08-configuracoes-repositorio/actions-lista.png)
- [Quality Gate do SonarQube Cloud](evidencias/08-configuracoes-repositorio/sonar-quality-gate.png)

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

### Evidências finais de qualidade

- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Resultado final dos testes e build](evidencias/07-validacao-final/checkstyle-terminal2.png)

### Comandos utilizados no levantamento

Verificação da preservação da versão original:

```powershell
git fetch origin
git log -1 origin/original
git rev-parse origin/original
```

Histórico incremental:

```powershell
git --no-pager log --oneline --graph --no-decorate origin/original..3ae9eb1
git shortlog -sn origin/original..3ae9eb1
git shortlog -sne origin/original..3ae9eb1
```

Reprodução da coleta anterior, associada ao commit `223a4fc`:

```powershell
git --no-pager log --oneline --graph origin/original..223a4fc
git shortlog -sn origin/original..223a4fc
```

Identificação dos commits genéricos:

```powershell
git --no-pager log origin/original..3ae9eb1 --author="you@example.com" --oneline --no-decorate
```

Comparação entre as versões:

```powershell
git diff --stat origin/original..origin/main
git diff origin/original..origin/main
```

Levantamento das Pull Requests:

```powershell
gh pr list --state all --limit 100 --json number,title,author,state,createdAt,mergedAt,reviewDecision
```

Levantamento histórico das revisões:

```powershell
1..22 | ForEach-Object {
    gh pr view $_ --json number,title,author,reviews,baseRefName,url
}
```

Levantamento dos comentários realizados nas alterações:

```powershell
gh api repos/HianRick/pisciclean-backend-cleancode/pulls/comments --paginate --jq '.[] | {pr: .pull_request_url, revisor: .user.login, arquivo: .path, comentario: .body, link: .html_url, data: .created_at}'
```

### Documentação complementar

- [README principal](../README.md)
- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Arquitetura e Dependências](04-arquitetura-e-dependencias.md)
- [Documentação do Projeto](06-documentacao.md)
- [Changelog](../CHANGELOG.md)

## Roteiro de 1 minuto

O desenvolvimento foi organizado utilizando Git e GitHub, mantendo a branch original preservada no commit registrado no diagnóstico e a main destinada à versão refatorada.

No levantamento final, foram registradas 22 Pull Requests e 96 commits. Os três integrantes atingiram o mínimo de duas PRs de autoria e duas revisões de colegas.

Os comentários foram classificados como bloqueantes ou não bloqueantes. Um exemplo foi a identificação da exposição da senha na resposta do cadastro, corrigida por meio da criação de um DTO específico de saída.

Também configuramos o GitHub Actions para automatizar os testes, o Checkstyle, a geração dos relatórios do JaCoCo e a validação das mensagens de commit.

Na etapa final, ativamos o Checkstyle bloqueante e executamos 80 testes com sucesso, obtendo zero violações não suprimidas.

O histórico do repositório e as evidências permitem acompanhar as etapas do desenvolvimento, as revisões e as melhorias realizadas.