# 05 — Organização do Repositório

## 1. Organização do trabalho

O desenvolvimento das refatorações do backend do Pisciclean
foi organizado de maneira incremental, utilizando Git
para o controle de versão e GitHub para o gerenciamento
das alterações e colaboração entre os integrantes.

O trabalho foi dividido em etapas, contemplando a
configuração das ferramentas de qualidade, implementação
dos testes de caracterização, refatorações estruturais,
integração contínua e elaboração da documentação.

As alterações foram desenvolvidas em branches específicas
e submetidas a Pull Requests, permitindo a revisão
por outros integrantes antes da integração à branch
principal.

**Repositório do projeto:**

https://github.com/HianRick/pisciclean-backend-cleancode

### 1.1 Integrantes

| Integrante |
|---|
| Patricia Morais |
| Hian Rick |
| Katleen Martins |

### 1.2 Organização das atividades

| Recurso | Finalidade |
|---|---|
| Issues | Registro e acompanhamento das atividades, quando utilizadas. |
| Branches | Isolamento das alterações realizadas em cada etapa. |
| Commits | Registro incremental das modificações. |
| Pull Requests | Revisão, validação e integração das alterações. |
| Code Review | Avaliação das alterações realizadas pelos integrantes. |
| GitHub Actions | Automatização das verificações de qualidade. |
| SonarQube Cloud | Análise estática das alterações submetidas nas PRs. |
| Documentação Markdown | Registro das decisões, refatorações, resultados e evidências do projeto. |

O planejamento inicial das atividades está registrado
no [diagnóstico do projeto](../DIAGNOSTICO.md).

## 2. Organização das branches

O repositório foi organizado com branches destinadas
à preservação da versão original, integração das
alterações e desenvolvimento das refatorações.

| Branch ou padrão | Finalidade |
|---|---|
| `original` | Preservar a versão original do software. |
| `main` | Concentrar a versão refatorada e validada do projeto. |
| `refactor/*` | Desenvolver refatorações específicas. |
| `docs/*` | Elaborar e atualizar a documentação. |
| `ci/*` | Configurar e ajustar a integração contínua. |
| `chore/*` | Realizar configurações e atividades de manutenção. |

### 2.1 Branch original

A branch original representa a versão do sistema
anterior às refatorações.

O commit registrado no diagnóstico inicial é:

```text
6c43824b5ad28168fea1ef32f2d9c9f144392468
```

Data registrada: 03/12/2025.

Mensagem do commit: `Update README.md`.

Essa versão deve permanecer congelada durante todo
o desenvolvimento, permitindo a comparação entre
o código original e o código refatorado.

**Referências:**

- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)

### 2.2 Branch main

A branch main é destinada à integração das alterações
revisadas e aprovadas pelos integrantes.

O fluxo definido estabelece que as alterações devem
ser integradas por meio de Pull Requests, após a
realização do code review e das verificações de
qualidade aplicáveis.

As refatorações estruturais desenvolvidas nos
PRs #7 a #11 foram integradas à branch principal.

Também foram realizadas integrações relacionadas à
documentação e à configuração das ferramentas
de qualidade.

[Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)

### 2.3 Branches de refatoração e documentação

| Branch | Objetivo | Smells |
|---|---|---|
| `refactor/007-dead-code-comments` | Remover código morto e comentários obsoletos. | CS-06 e CS-07 |
| `refactor/008-centraliza-mappers` | Centralizar as conversões entre entidades e DTOs. | CS-04 e CS-05 |
| `refactor/009-unifica-mensagens` | Unificar as operações relacionadas às mensagens. | CS-03 |
| `refactor/010-servico-responsabilidades` | Reorganizar as responsabilidades do serviço de solicitações. | CS-01 e CS-09 |
| `refactor/011-desacopla-controller` | Desacoplar o controller da persistência e introduzir o enum Role. | CS-02 e CS-08 |
| `docs/012-documentacao-final` | Elaborar a documentação final das refatorações. | — |
| `patriciamrs-patch-1` | Atualizar o README principal e criar o índice da documentação. | — |
| `patriciamrs-patch-2` | Atualizar as informações e referências do diagnóstico. | — |
| `ci/013-github-actions` | Configurar o workflow de integração contínua. | — |
| `docs/014-integra-documentacao-final` | Integrar os documentos finais à main e atualizar suas referências. | — |

As branches de refatoração foram organizadas considerando
a ordem de dependência entre as alterações.

As branches destinadas à documentação e às ferramentas
de qualidade complementaram o processo de refatoração
do código-fonte.

### 2.4 Ordem de integração das refatorações

As branches de refatoração foram desenvolvidas de
maneira sequencial, considerando as dependências
entre as alterações.

```mermaid
flowchart TD
    A[Preparacao das ferramentas e testes]
    B[007 - Dead Code e Comments]
    C[008 - Centralizacao dos mappers]
    D[009 - Unificacao das mensagens]
    E[010 - Responsabilidades dos services]
    F[011 - Desacoplamento do controller]
    G[Integracao das refatoracoes na main]
    H[Finalizacao das ferramentas e CI]
    I[Documentacao final]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G --> H
    H --> I
```

A integração deve respeitar a ordem das dependências
entre as branches, evitando conflitos e a inclusão
indevida de alterações pertencentes a outras etapas.

O diagrama representa a organização lógica das
principais etapas do trabalho.

As datas e os merges efetivamente realizados podem
ser consultados no histórico das Pull Requests.

### 2.5 Estratégia de atualização das branches

Durante o processo de integração, algumas branches
precisaram ser atualizadas com as alterações mais
recentes da main.

Essa atualização permitiu incorporar as alterações
integradas anteriormente e resolver possíveis conflitos
antes da aprovação das Pull Requests.

Os comandos utilizados para atualizar uma branch
a partir da main remota foram:

```powershell
git fetch origin
git merge origin/main
```

Após a atualização, foram realizadas novas verificações
e, quando necessário, uma nova aprovação por outro
integrante.

Essa etapa foi necessária porque alterações realizadas
após uma aprovação podem invalidar a revisão anterior,
conforme as configurações de proteção da branch.

### 2.6 Estratégia de merge

As integrações das refatorações foram conduzidas
priorizando a opção Create a merge commit.

Essa estratégia permite preservar os commits
realizados durante o desenvolvimento de cada
refatoração e identificar os pontos de integração
no histórico do repositório.

As branches dependentes foram mantidas durante
o processo de integração, evitando a exclusão
prematura de referências necessárias às demais
Pull Requests.

### 2.7 Recuperação e integração da documentação

Durante a integração dos documentos finais,
foi identificado que a Pull Request #14 havia
sido direcionada à branch refactor/011-desacopla-controller,
em vez da branch main.

Como a integração da refatoração do controller
à main já havia ocorrido anteriormente, os arquivos
adicionados posteriormente à branch de refatoração
não estavam presentes na versão principal.

A situação foi identificada por meio da conferência
dos arquivos disponíveis na main e do histórico
da Pull Request.

Para verificar os documentos existentes na versão
remota da main, foi utilizado:

```powershell
git ls-tree -r --name-only origin/main -- docs
```

Para solucionar o problema sem reintegrar alterações
de código já existentes, foi criada uma nova branch:

```text
docs/014-integra-documentacao-final
```

A branch foi criada a partir da versão atualizada
da main.

Os seis documentos foram recuperados diretamente
da branch docs/012-documentacao-final.

```powershell
git restore --source=docs/012-documentacao-final -- docs/01-analise-de-smells.md docs/02-cobertura-de-testes.md docs/03-ferramentas.md docs/04-arquitetura-e-dependencias.md docs/05-repositorio.md docs/06-documentacao.md
```

Também foi recuperado o histórico detalhado
do Changelog.

Posteriormente, foram atualizadas as referências
do README principal, do índice da documentação
e do diagnóstico.

Durante essa etapa, a nova branch precisou incorporar
uma atualização recente da main.

Para preservar as alterações locais ainda não
registradas em commits, foi utilizado o Git Stash.

```powershell
git stash push -u -m "documentacao final em andamento"
git fetch origin
git merge origin/main
git stash pop
```

A recuperação das alterações ocorreu sem conflitos
pendentes.

Essa abordagem permitiu recuperar os documentos,
preservar as alterações já integradas à main e
evitar a duplicação das refatorações estruturais.

```mermaid
flowchart TD
    A[PR 14 - Documentacao original]
    B[Branch refactor/011-desacopla-controller]
    C[Main sem os seis documentos]
    D[Nova branch baseada na main]
    E[Recuperacao dos arquivos com git restore]
    F[Atualizacao das referencias e informacoes]
    G[Nova Pull Request destinada a main]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
```

A integração definitiva da documentação deve ocorrer
por meio de uma nova Pull Request direcionada
corretamente à branch main.

**Evidência:**

[PR #14 — Documentação final](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14)

## 3. Convenção de commits

O projeto utiliza o padrão Conventional Commits
para padronizar as mensagens e facilitar a identificação
das alterações realizadas.

### 3.1 Estrutura das mensagens

```text
tipo: descricao da alteracao
```

A convenção permite identificar a finalidade de
cada alteração a partir do prefixo utilizado.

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

### 3.3 Exemplos de mensagens

Exemplos de mensagens associadas às atividades
desenvolvidas no projeto:

```text
refactor: reorganiza responsabilidades dos servicos
refactor: desacopla ClienteController e introduz enum Role
docs: adiciona evidencias das refatoracoes Primitive Obsession e Inappropriate Intimacy
docs: atualiza README principal e adiciona indice da documentacao
docs: atualiza diagnostico e registra baseline de qualidade
docs: documenta analise e refatoracao dos code smells
docs: documenta testes automatizados e cobertura de codigo
```

Outros exemplos de mensagens adequadas às alterações
complementares realizadas durante o desenvolvimento:

```text
refactor: extrai constantes textuais do ResumoChatGenerator
fix: remove exposicao da senha na resposta do cadastro
ci: adiciona timeout aos jobs do workflow
docs: integra documentacao final e restaura referencias
```

O histórico do GitHub constitui a referência para
a confirmação das mensagens efetivamente registradas.

### 3.4 Validação das mensagens

As mensagens são verificadas pelo Commitlint,
integrado ao hook commit-msg por meio do Husky.

A validação das mensagens de commit também foi
integrada ao ambiente de integração contínua
por meio do PR #15.

Dessa forma, o projeto possui mecanismos locais
e remotos de validação das mensagens.

| Ambiente | Ferramenta | Situação |
|---|---|---|
| Desenvolvimento local | Husky e Commitlint | Configurado |
| Integração contínua | GitHub Actions e Commitlint | Implementado |

### Referências

- [Commitlint](../commitlint.config.js)
- [Hook commit-msg](../.husky/commit-msg)
- [Workflow do GitHub Actions](../.github/workflows/ci.yml)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

## 4. Pull Requests

As alterações foram organizadas em Pull Requests
específicas, permitindo a revisão individual das
refatorações e a identificação dos smells relacionados.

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

| PR | Alteração | Smells | Situação |
|---|---|---|---|
| [#2](https://github.com/HianRick/pisciclean-backend-cleancode/pull/2) | Configuração das ferramentas de qualidade. | — | Implementado |
| [#3](https://github.com/HianRick/pisciclean-backend-cleancode/pull/3) | Testes de caracterização do ServicoService. | — | Implementado |
| [#4](https://github.com/HianRick/pisciclean-backend-cleancode/pull/4) | Testes de caracterização do ClienteService e mappers. | — | Implementado |
| [#5](https://github.com/HianRick/pisciclean-backend-cleancode/pull/5) | Testes de caracterização dos serviços de conversas e mensagens. | — | Implementado |
| [#6](https://github.com/HianRick/pisciclean-backend-cleancode/pull/6) | Testes de caracterização do ClienteController. | — | Implementado |
| [#7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) | Remoção de código morto e comentários. | CS-06 e CS-07 | Integrado |
| [#8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) | Centralização das conversões nos mappers. | CS-04 e CS-05 | Integrado |
| [#9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) | Unificação das operações de mensagens. | CS-03 | Integrado |
| [#10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10) | Reorganização das responsabilidades dos serviços. | CS-01 e CS-09 | Integrado |
| [#11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) | Desacoplamento do ClienteController e enum Role. | CS-02 e CS-08 | Integrado |
| [#12](https://github.com/HianRick/pisciclean-backend-cleancode/pull/12) | Atualização do README principal e criação do índice da documentação. | — | Integrado |
| [#13](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13) | Atualização do diagnóstico e suas referências. | — | Integrado |
| [#14](https://github.com/HianRick/pisciclean-backend-cleancode/pull/14) | Elaboração da documentação final. | — | Integrado à branch de refatoração do controller |
| [#15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) | Configuração da integração contínua. | — | Integrado |
| [#16](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) | Configuração de supressões justificadas do Checkstyle. | — | Validação final a confirmar |
| PR de integração da documentação | Recuperação e atualização dos seis documentos, Changelog e referências. | — | Em preparação |

A tabela registra as principais Pull Requests
relacionadas à configuração das ferramentas,
aos testes, às refatorações e à documentação.

Os títulos apresentados descrevem a finalidade
das alterações e não correspondem necessariamente
aos títulos literais cadastrados no GitHub.

O histórico completo das Pull Requests constitui
a referência para confirmar autores, revisores,
datas, aprovações e merges.

[Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

### 4.2 Pull Requests de refatoração

| PR | Branch | Técnicas principais |
|---|---|---|
| #7 | `refactor/007-dead-code-comments` | Remove Dead Code, Remove Parameter e remoção de comentários obsoletos. |
| #8 | `refactor/008-centraliza-mappers` | Move Method e reutilização de métodos existentes. |
| #9 | `refactor/009-unifica-mensagens` | Move Method, Rename Method, Introduce Parameter Object e Extract Method. |
| #10 | `refactor/010-servico-responsabilidades` | Extract Class, Move Method, Extract Method, Hide Delegate e Replace Magic Number with Symbolic Constant. |
| #11 | `refactor/011-desacopla-controller` | Move Method, Introduce Parameter Object, Replace Type Code with Class e utilização de DTOs específicos. |

As Pull Requests de refatoração contemplaram os nove
code smells registrados no diagnóstico inicial.

Os detalhes técnicos das alterações estão disponíveis
em [Análise de Code Smells](01-analise-de-smells.md).

### 4.3 Template de Pull Request

O repositório possui um template destinado à
padronização das descrições das Pull Requests.

O template auxilia os integrantes na apresentação
das informações necessárias para a revisão,
incluindo os itens exigidos na disciplina:

- Identificação do code smell.
- Técnica de refatoração aplicada.
- Testes relacionados.
- Verificação do linter.
- Cobertura de testes.

Arquivo de configuração:

[.github/pull_request_template.md](../.github/pull_request_template.md)

O template contribui para a rastreabilidade das
alterações e para a organização das evidências
relacionadas às refatorações.

### 4.4 Evidências associadas às Pull Requests

As evidências foram organizadas em diretórios
específicos, considerando as etapas de refatoração.

| PR | Evidência |
|---|---|
| #7 | [Dead Code e Comments](evidencias/02-dead-code-comments/) |
| #8 | [Centralização dos mappers](evidencias/03-centralizacao-mappers/) |
| #9 | [Unificação dos serviços](evidencias/04-unificacao-servicos/) |
| #10 | [Large Class e Message Chains](evidencias/05-large-class-message-chains/) |
| #11 | [Primitive Obsession e Inappropriate Intimacy](evidencias/06-controller-primitive-obsession/) |
| #15 | [Execuções do GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions) |
| #16 | [Pull Request de supressões do Checkstyle](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16) |

Os relatórios permitem relacionar as alterações
realizadas com os indicadores de qualidade
obtidos em cada etapa.

## 5. Code Review

O processo de code review permite que as alterações
realizadas por um integrante sejam avaliadas por
outro membro da equipe antes da integração.

As revisões consideraram:

- Legibilidade e organização do código.
- Adequação das técnicas de refatoração.
- Preservação dos comportamentos existentes.
- Correta separação de responsabilidades.
- Adequação dos testes.
- Resultados das ferramentas de qualidade.
- Possíveis impactos nas demais funcionalidades.
- Segurança dos dados retornados pela aplicação.

### 5.1 Classificação dos comentários

Os comentários de revisão são classificados de
acordo com a necessidade de alteração.

| Classificação | Descrição |
|---|---|
| `[BLOQUEANTE]` | Problema que deve ser corrigido antes da aprovação e integração da PR. |
| `[NÃO BLOQUEANTE]` | Sugestão de melhoria que não impede a aprovação, mas deve ser avaliada e resolvida. |

As discussões devem ser resolvidas antes do merge,
conforme as regras estabelecidas para o trabalho.

### 5.2 Comentários nos testes de caracterização

Entre os pontos discutidos durante as revisões dos
testes de caracterização, estão:

| Arquivo ou componente | Sugestão de revisão |
|---|---|
| Testes dos serviços | Agrupar assertions relacionadas ao mesmo objeto para melhorar a legibilidade. |
| Testes de mensagens | Verificar timestamps por meio de um intervalo de tempo, evitando comparações frágeis. |
| Testes de conversas | Verificar que nenhuma operação de persistência é realizada quando a conversa não existe. |
| ClienteControllerTest | Verificar explicitamente a delegação da atualização ao ClienteService. |

Esses exemplos representam pontos discutidos durante
o processo de revisão.

As sugestões buscaram melhorar a precisão dos testes,
a legibilidade e a verificação dos comportamentos
esperados das classes.

### 5.3 Comentários nas refatorações e demais alterações

| PR | Revisor | Apontamento | Classificação | Tratamento |
|---|---|---|---|---|
| #7 | Katleen Martins | Identificação do método existsByLogin sem utilização no ClienteRepository. | Não bloqueante | Remoção do método sem utilização. |
| #8 | A confirmar | Organização dos atributos, construtores e métodos do ConversaMapper. | A conferir no comentário original | Reorganização da estrutura da classe. |
| #9 | A confirmar | Duplicação da lógica de busca e validação da propriedade das conversas. | A conferir no comentário original | Centralização da lógica em método auxiliar. |
| #10 | Hian Rick | Utilização de constantes para os textos fixos do ResumoChatGenerator. | Não bloqueante | Criação das constantes REMETENTE_DESCONHECIDO e SUFIXO_TRUNCAMENTO. |
| #11 | Hian Rick | Exposição da senha na resposta da operação de cadastro. | Bloqueante | Criação do ClienteCadastroOutputDTO e adaptação dos testes. |
| #13 | Katleen Martins | Atualização do caminho do baseline e remoção de informações duplicadas no diagnóstico. | A conferir no comentário original | Correção das referências e revisão da documentação. |
| #15 | Patricia Morais | Inclusão de timeout-minutes nos jobs do workflow. | Não bloqueante | Configuração de limites de duração para os jobs. |

Os comentários foram utilizados como oportunidades
de melhoria das alterações submetidas.

A classificação dos apontamentos deve corresponder
àquela efetivamente registrada nas discussões
do GitHub.

### 5.4 Exemplo de comentário não bloqueante — PR #7

Durante a revisão da refatoração destinada à remoção
de código morto e comentários obsoletos, foi identificado
que o método existsByLogin, declarado no ClienteRepository,
não possuía utilização no fluxo da aplicação.

A sugestão foi classificada como não bloqueante.

O método foi removido, complementando a identificação
inicial de código morto.

A alteração contribuiu para a redução de operações
desnecessárias declaradas no repository.

**Evidência:**

[Discussões do PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7)

### 5.5 Exemplo de comentário não bloqueante — PR #10

Durante a revisão da extração do ResumoChatGenerator,
foi sugerida a utilização de constantes simbólicas
para representar textos fixos empregados na geração
dos resumos.

A sugestão foi classificada como não bloqueante.

Foram introduzidas as constantes:

- `REMETENTE_DESCONHECIDO`.
- `SUFIXO_TRUNCAMENTO`.

A alteração buscou melhorar a legibilidade e
a consistência do componente, sem modificar
o comportamento da geração dos resumos.

A correção foi registrada no commit:

```text
b226247
```

**Evidências:**

- [Discussões do PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10)
- [Commit da correção](https://github.com/HianRick/pisciclean-backend-cleancode/commit/b226247)

### 5.6 Exemplo de comentário bloqueante — PR #11

Durante a revisão da refatoração do ClienteController,
foi identificado que o DTO inicialmente utilizado
na resposta do cadastro ainda continha o campo senha.

Embora a refatoração já tivesse transferido as
operações de cadastro para o ClienteService,
o problema de exposição da informação permanecia.

O comentário foi classificado como bloqueante.

Para solucionar o apontamento, foi criado o
ClienteCadastroOutputDTO, contendo somente os dados
necessários à resposta da operação de cadastro.

A alteração envolveu:

- Criação do DTO específico de saída.
- Atualização das conversões realizadas pelo ClienteMapper.
- Alteração do tipo de retorno do ClienteService.
- Atualização do DTO retornado pelo ClienteController.
- Adaptação dos testes automatizados.
- Verificação da ausência do campo senha no JSON retornado.

Os testes foram executados após a correção,
permitindo validar o comportamento atualizado.

Essa alteração representa uma correção pontual
de segurança, registrada no diagnóstico e no
Changelog.

O apontamento demonstra a importância do code review
como mecanismo complementar aos testes e às ferramentas
de análise estática.

**Evidência:**

[Discussões do PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)

### 5.7 Exemplo de comentário não bloqueante — PR #15

Durante a revisão do workflow de integração contínua,
foi sugerida a inclusão da propriedade timeout-minutes
nos jobs.

A ausência de um limite de duração poderia permitir
execuções prolongadas caso alguma etapa apresentasse
problemas ou permanecesse travada.

A sugestão foi classificada como não bloqueante.

A configuração foi ajustada para estabelecer
limites de duração nos jobs do pipeline.

A alteração buscou melhorar a organização e
a utilização dos recursos da integração contínua.

**Evidência:**

[Discussões do PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)

### 5.8 Registro das resoluções

| PR | Alteração decorrente da revisão | Evidência |
|---|---|---|
| #7 | Remoção de método sem utilização. | [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7) |
| #8 | Reorganização do ConversaMapper. | [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8) |
| #9 | Centralização das validações de propriedade. | [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) |
| #10 | Extração de constantes textuais. | [Commit b226247](https://github.com/HianRick/pisciclean-backend-cleancode/commit/b226247) |
| #11 | Remoção da senha da resposta do cadastro. | [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11) |
| #13 | Correção das referências e informações do diagnóstico. | [PR #13](https://github.com/HianRick/pisciclean-backend-cleancode/pull/13) |
| #15 | Configuração de timeout nos jobs do workflow. | [PR #15](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15) |

Os comentários originais, as respostas dos autores,
os commits de correção e os registros de aprovação
podem ser consultados nas respectivas Pull Requests.

Os links individuais de cada discussão e aprovação
deverão ser complementados durante a conferência
final do histórico.

### 5.9 Aprovação e atualização das revisões

Cada Pull Request deve possuir pelo menos uma
aprovação de outro integrante, sem considerar
autoaprovações.

Durante o desenvolvimento, algumas Pull Requests
precisaram incorporar alterações mais recentes
da main antes da integração.

Quando uma branch recebe alterações após sua
aprovação, a revisão anterior pode ser invalidada
pelas configurações de proteção.

Nessas situações, a Pull Request deve ser submetida
novamente à aprovação de outro integrante.

Esse procedimento garante que a revisão considere
a versão atualizada das alterações que serão
integradas ao projeto.

## 6. Participação dos integrantes

Conforme os requisitos da disciplina, cada integrante
deve ser autor de pelo menos duas Pull Requests
e revisor de pelo menos duas Pull Requests de colegas.

A participação deve ser comprovada pelo histórico
das Pull Requests e pelas revisões registradas.

### 6.1 Participações identificadas

| Integrante | Atividades identificadas |
|---|---|
| Patricia Morais | Desenvolvimento das refatorações, elaboração da documentação, atualização do README e diagnóstico e revisão da configuração do CI. |
| Hian Rick | Configuração da integração contínua, ajustes das ferramentas de qualidade e revisão de refatorações. |
| Katleen Martins | Participação no desenvolvimento colaborativo e revisão de alterações de código e documentação. |

A tabela apresenta exemplos de atividades identificadas
durante o desenvolvimento, não representando um
levantamento completo de todas as contribuições.

### 6.2 Controle da participação

| Integrante | PRs como autor | PRs como revisor | Requisito atendido |
|---|---|---|---|
| Patricia Morais | Levantamento final a confirmar | Levantamento final a confirmar | A confirmar |
| Hian Rick | Levantamento final a confirmar | Levantamento final a confirmar | A confirmar |
| Katleen Martins | Levantamento final a confirmar | Levantamento final a confirmar | A confirmar |

O levantamento deverá considerar o histórico das
Pull Requests e as revisões efetivamente realizadas,
não apenas a quantidade de commits de cada integrante.

É necessário verificar se as participações atendem
aos critérios mínimos estabelecidos pela disciplina.

### 6.3 Critérios para contabilização

Para a conferência da participação individual,
devem ser considerados:

- Pull Requests efetivamente abertas pelo integrante.
- Revisões realizadas em Pull Requests de outros integrantes.
- Comentários substantivos relacionados às alterações.
- Registros de aprovação.
- Resoluções dos apontamentos realizados.

A realização de múltiplos comentários em uma mesma
Pull Request não equivale necessariamente à revisão
de múltiplas Pull Requests.

Também não devem ser contabilizadas autoaprovações
como revisões realizadas por outro integrante.

## 7. Integração contínua e verificações de qualidade

A integração contínua foi implementada com o objetivo
de automatizar a validação das alterações submetidas
ao repositório.

O workflow foi integrado à branch main por meio
do PR #15.

As verificações realizadas incluem:

| Verificação | Ferramenta | Situação |
|---|---|---|
| Compilação | Maven | Executada localmente e no CI |
| Testes automatizados | JUnit, Mockito e AssertJ | Executados localmente e no CI |
| Análise de padrões de código | Checkstyle | Configurado localmente e no CI |
| Cobertura de testes | JaCoCo | Configurado localmente e no CI |
| Validação de commits | Commitlint | Configurado no hook e no CI |
| Análise estática nas PRs | SonarQube Cloud | Utilizado |
| Automatização das verificações | GitHub Actions | Implementado |
| Publicação dos relatórios de cobertura | GitHub Actions | Configurada no workflow |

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

O diagrama representa o fluxo adotado para a revisão
e validação das alterações.

A obrigatoriedade de cada check para realização
do merge depende das regras de proteção efetivamente
configuradas no repositório.

### 7.2 GitHub Actions

A configuração do workflow está disponível no arquivo:

[.github/workflows/ci.yml](../.github/workflows/ci.yml)

A integração contínua foi organizada em dois jobs.

| Job | Responsabilidade |
|---|---|
| build | Executar a compilação, os testes, as verificações do Checkstyle e a geração dos relatórios de cobertura. |
| commitlint | Verificar as mensagens dos commits presentes nas Pull Requests. |

O job de build utiliza Java 17 e Maven Wrapper.

```bash
./mvnw -B verify -Ddependency-check.skip=true
```

O job de validação das mensagens utiliza Node.js 20
e as dependências do Commitlint gerenciadas pelo npm.

O relatório de cobertura do JaCoCo é disponibilizado
como artefato da execução do workflow.

Durante o code review, também foram adicionados
limites de duração aos jobs do pipeline.

### 7.3 Eventos de execução

O workflow está configurado para realizar verificações
nas Pull Requests direcionadas à main e nos pushes
realizados nessa branch.

A validação dos commits presentes na Pull Request
é realizada pelo job específico do Commitlint.

Essa organização permite verificar as alterações
antes da integração e acompanhar a versão integrada
à branch principal.

### 7.4 Relatórios da integração contínua

Os relatórios de cobertura podem ser consultados
nas execuções do GitHub Actions.

O workflow realiza a publicação dos arquivos gerados
pelo JaCoCo, permitindo que os integrantes consultem
os resultados sem depender exclusivamente da
execução local.

**Evidências:**

- [PR #15 — Configuração da integração contínua](https://github.com/HianRick/pisciclean-backend-cleancode/pull/15)
- [Arquivo do workflow](../.github/workflows/ci.yml)
- [GitHub Actions do repositório](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

### 7.5 SonarQube Cloud

O SonarQube Cloud foi utilizado para analisar
as alterações submetidas nas Pull Requests.

Os apontamentos identificados durante as análises
foram utilizados como apoio na avaliação da qualidade
e na revisão do código.

Entre os exemplos está a revisão da implementação
do record MensagemInput, que recebeu ajustes nos
métodos equals, hashCode e toString após apontamentos
da ferramenta.

Também foram adicionados testes específicos para
validar o comportamento desses métodos.

Os resultados dos Quality Gates podem ser consultados
na aba Checks das Pull Requests.

A situação definitiva de todos os Quality Gates
deverá ser confirmada durante a conferência final
do repositório.

### 7.6 Finalização do Checkstyle

Durante as etapas de diagnóstico e refatoração,
o Checkstyle foi utilizado para acompanhar a
evolução das violações existentes.

Após as cinco refatorações estruturais, a quantidade
de violações foi reduzida de 34 para 13.

As ocorrências remanescentes foram encaminhadas
para tratamento por meio de supressões específicas
e justificadas no PR #16.

O objetivo é permitir que o Checkstyle funcione
como mecanismo de verificação obrigatória,
impedindo a aprovação do build quando existirem
violações não contempladas pelas exceções justificadas.

A efetiva ativação do bloqueio e os resultados
definitivos das supressões deverão ser confirmados
na validação final.

[PR #16 — Supressões justificadas do Checkstyle](https://github.com/HianRick/pisciclean-backend-cleancode/pull/16)

## 8. Hooks do Git

O Husky foi utilizado para integrar verificações
automatizadas ao fluxo local de desenvolvimento.

| Hook | Ferramenta | Finalidade |
|---|---|---|
| `pre-commit` | Checkstyle | Verificar os padrões de código antes do commit. |
| `commit-msg` | Commitlint | Validar a mensagem do commit. |

Arquivos de configuração:

- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração do Commitlint](../commitlint.config.js)
- [Dependências npm](../package.json)

A configuração local dos hooks complementa as
verificações realizadas no ambiente de integração
contínua.

### 8.1 Hook pre-commit

O hook pre-commit executa a verificação do Checkstyle
antes da criação do commit.

```bash
./mvnw -q -B checkstyle:check
```

Durante as refatorações, o Checkstyle foi utilizado
em modo de acompanhamento, sem bloquear os commits
por causa das violações existentes.

A obrigatoriedade do linter está relacionada
à configuração final da propriedade checkstyle.fail
e ao tratamento das violações remanescentes.

### 8.2 Hook commit-msg

O hook commit-msg realiza a validação da mensagem
do commit utilizando o Commitlint.

```bash
npx --no -- commitlint --edit "$1"
```

A mensagem deve atender à convenção configurada
no arquivo commitlint.config.js.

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

Os hooks permitem identificar problemas antes
da publicação das alterações.

As verificações remotas complementam os mecanismos
locais e permitem validar as alterações presentes
no repositório.

Os detalhes das ferramentas estão disponíveis em
[Ferramentas de Qualidade](03-ferramentas.md).

## 9. Proteção das branches

As branches principais devem possuir mecanismos
de proteção que preservem a versão original e
garantam a qualidade das alterações integradas.

### 9.1 Proteção da branch original

| Regra | Finalidade | Situação |
|---|---|---|
| Impedir alterações diretas | Preservar o commit original. | A confirmar nas configurações |
| Impedir exclusão da branch | Manter a referência para comparação. | A confirmar nas configurações |
| Impedir force push | Evitar alterações no histórico. | A confirmar nas configurações |

A branch original deve permanecer associada ao
commit registrado no diagnóstico inicial.

A confirmação da proteção deve ser realizada por
meio das configurações do GitHub e da conferência
do commit associado à branch.

### 9.2 Proteção da branch main

| Regra | Finalidade | Situação |
|---|---|---|
| Exigir Pull Request | Impedir integração direta de alterações no fluxo protegido. | Utilizada no processo de integração |
| Exigir pelo menos uma aprovação | Garantir a revisão por outro integrante. | Utilizada no processo de integração |
| Invalidar aprovações após novas alterações | Garantir que a revisão considere a versão atualizada da PR. | Identificada durante as integrações |
| Exigir resolução das discussões | Garantir o tratamento dos comentários de review. | A confirmar nas configurações finais |
| Exigir checks de qualidade aprovados | Impedir integração de alterações que falhem nas verificações obrigatórias. | CI implementado; obrigatoriedade a confirmar |
| Exigir atualização da branch antes do merge | Evitar integração de alterações desatualizadas em relação à main. | Atualização realizada durante as integrações |
| Impedir force push | Preservar o histórico de desenvolvimento. | A confirmar nas configurações |
| Impedir exclusão da branch | Preservar a versão principal do projeto. | A confirmar nas configurações |

Durante as integrações, foi necessário atualizar
algumas branches com as alterações recentes da main.

Também ocorreram situações em que aprovações anteriores
foram invalidadas após novas alterações.

Nesses casos, as Pull Requests precisaram receber
novas aprovações antes da integração.

A existência desse comportamento demonstra
a aplicação de mecanismos de controle durante
o fluxo de integração.

Entretanto, a relação completa das regras habilitadas
deve ser confirmada diretamente nas configurações
do repositório.

### 9.3 Checks obrigatórios

A integração contínua foi implementada por meio
do PR #15.

A configuração de checks obrigatórios deve considerar
os nomes dos jobs efetivamente registrados nas
execuções do GitHub Actions.

Os principais mecanismos de verificação são:

- Build e execução dos testes.
- Checkstyle.
- Commitlint.
- Quality Gate do SonarQube Cloud, quando configurado
  como obrigatório.

A implementação de um workflow não significa,
isoladamente, que todos os seus checks sejam
obrigatórios para realização do merge.

Por esse motivo, a configuração final deverá
ser confirmada nas regras de proteção da main.

### 9.4 Evidências das proteções

As configurações deverão ser comprovadas por
capturas de tela dos rulesets ou das regras
de proteção configuradas no GitHub.

As evidências devem demonstrar, quando aplicável:

- Nome da branch protegida.
- Regras de aprovação de Pull Requests.
- Resolução obrigatória das discussões.
- Checks obrigatórios.
- Restrições de exclusão da branch.
- Restrições de force push.
- Proteção da versão original.

## 10. Histórico de desenvolvimento

O histórico do Git permite verificar a evolução
do projeto e identificar as alterações realizadas
desde a versão original.

### 10.1 Histórico de commits

Para consultar o histórico das alterações integradas,
pode ser utilizado o seguinte comando:

```powershell
git log --oneline --graph --decorate original..main
```

O comando apresenta os commits existentes na main
que não fazem parte da branch original.

Para consultar diretamente a versão remota:

```powershell
git fetch origin
git log --oneline --graph --decorate origin/original..origin/main
```

O resultado permite visualizar:

- Commits relacionados às configurações iniciais.
- Implementação dos testes de caracterização.
- Refatorações estruturais.
- Correções realizadas durante os code reviews.
- Alterações da documentação.
- Configuração das ferramentas de qualidade.
- Commits de integração das Pull Requests.

A saída definitiva deverá ser coletada após
a conclusão das integrações restantes.

### 10.2 Quantidade de commits por integrante

Para consultar a distribuição de commits entre
os autores, pode ser utilizado:

```powershell
git shortlog -sn original..main
```

Também é possível consultar diretamente as referências
remotas:

```powershell
git shortlog -sn origin/original..origin/main
```

Para desconsiderar os commits de merge na contagem:

```powershell
git shortlog -sn --no-merges origin/original..origin/main
```

A quantidade de commits complementa a análise
da participação da equipe, mas não substitui
a verificação de autoria e revisão das Pull Requests.

Também é necessário considerar que um mesmo integrante
pode possuir registros de autoria com diferentes
nomes ou endereços de e-mail.

A contagem definitiva deverá ser registrada após
a conclusão dos merges.

### 10.3 Verificação da versão original

Para confirmar que a branch original permanece
associada ao commit registrado no diagnóstico:

```powershell
git rev-parse original
```

Para conferir a versão remota:

```powershell
git fetch origin
git rev-parse origin/original
```

Resultado esperado:

```text
6c43824b5ad28168fea1ef32f2d9c9f144392468
```

O resultado deve corresponder ao commit registrado
durante o diagnóstico inicial.

Caso o resultado seja diferente, o histórico
da branch original deverá ser conferido.

### 10.4 Comparação entre as versões

Para consultar os arquivos modificados entre
a versão original e a versão refatorada:

```powershell
git diff --stat original..main
```

Para consultar as alterações detalhadas:

```powershell
git diff original..main
```

Para realizar a comparação utilizando diretamente
as referências remotas:

```powershell
git diff --stat origin/original..origin/main
```

Esses comandos permitem visualizar as mudanças
realizadas durante o desenvolvimento.

A comparação também está disponível no GitHub:

[Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)

### 10.5 Histórico das Pull Requests

O histórico das Pull Requests permite identificar:

- Autor da alteração.
- Branch de origem.
- Branch de destino.
- Arquivos modificados.
- Commits associados.
- Comentários de revisão.
- Aprovações.
- Resultados dos checks.
- Data de integração.

A conferência dessas informações complementa
a análise do histórico de commits.

[Histórico completo de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

## 11. Atendimento aos requisitos do repositório

| Requisito | Situação |
|---|---|
| Repositório público | A confirmar na configuração final |
| Branch original criada | Criada e registrada no diagnóstico |
| Branch original congelada | Conferir commit e regras de proteção |
| Branch main contendo a versão refatorada | Refatorações estruturais integradas |
| Conventional Commits | Utilizado |
| Commitlint no hook commit-msg | Configurado |
| Commitlint no CI | Implementado no PR #15 |
| Linter no hook pre-commit | Configurado |
| Linter no CI | Implementado no PR #15 |
| Formatação automática do código | Configuração final a confirmar |
| Uma PR por etapa de refatoração | PRs #7 a #11 |
| Pelo menos seis PRs no total | Atendido pelo histórico registrado |
| Pelo menos duas PRs por integrante | Conferir participação individual |
| Pelo menos duas revisões por integrante | Conferir participação individual |
| Aprovação de outro integrante em cada PR | Conferir histórico completo |
| Comentários substantivos classificados | Exemplos registrados nas PRs |
| Resolução dos comentários antes do merge | Correções registradas; conferência completa pendente |
| Template de Pull Request | Existente |
| Proteção da branch original | A confirmar nas configurações |
| Proteção da branch main | Utilizada; conferência das regras finais necessária |
| Checks obrigatórios | Configuração final a confirmar |
| Histórico incremental das alterações | Registrado em commits e PRs |
| Documentação das refatorações | Elaborada e em processo de integração definitiva |
| Evidências do Checkstyle e JaCoCo | Organizadas por etapa |
| Integração contínua | Implementada |
| Supressões justificadas do Checkstyle | PR #16; validação final a confirmar |

A conferência final dos requisitos deverá considerar
as configurações efetivas do repositório, o histórico
das Pull Requests e as evidências disponíveis.

A existência de uma configuração ou ferramenta
não significa, isoladamente, que todos os critérios
relacionados ao seu funcionamento tenham sido
integralmente validados.

## 12. Resumo do fluxo de desenvolvimento

O processo adotado durante o trabalho contemplou
as seguintes etapas:

1. Preservação da versão original do software.
2. Diagnóstico dos problemas de qualidade.
3. Configuração das ferramentas.
4. Implementação dos testes de caracterização.
5. Desenvolvimento das refatorações em branches específicas.
6. Registro incremental das alterações em commits.
7. Submissão das alterações em Pull Requests.
8. Realização de code reviews.
9. Correção dos apontamentos identificados.
10. Execução dos testes e ferramentas de qualidade.
11. Aprovação das alterações.
12. Integração das refatorações à main.
13. Configuração da integração contínua.
14. Tratamento das violações remanescentes.
15. Elaboração e atualização da documentação.
16. Validação final do repositório.

O fluxo permitiu acompanhar a evolução do código
e registrar as decisões realizadas durante
o desenvolvimento.

As Pull Requests e os commits constituem as principais
evidências das alterações realizadas, enquanto
os relatórios e documentos complementam a análise
dos resultados obtidos.

## Evidências

### Repositório

- [Repositório do projeto](https://github.com/HianRick/pisciclean-backend-cleancode)
- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Issues](https://github.com/HianRick/pisciclean-backend-cleancode/issues)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)
- [Comparação entre original e main](https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main)

### Pull Requests de configuração e testes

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

### Branches das refatorações

- [Dead Code e Comments](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/007-dead-code-comments)
- [Centralização dos mappers](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/008-centraliza-mappers)
- [Unificação das mensagens](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/009-unifica-mensagens)
- [Responsabilidades dos services](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/010-servico-responsabilidades)
- [Desacoplamento do controller](https://github.com/HianRick/pisciclean-backend-cleancode/tree/refactor/011-desacopla-controller)

### Configurações

- [Template de Pull Request](../.github/pull_request_template.md)
- [Checkstyle](../checkstyle.xml)
- [Configuração do Commitlint](../commitlint.config.js)
- [Hook pre-commit](../.husky/pre-commit)
- [Hook commit-msg](../.husky/commit-msg)
- [Configuração das ferramentas Maven](../pom.xml)
- [Dependências npm](../package.json)
- [Workflow do GitHub Actions](../.github/workflows/ci.yml)

### Documentação complementar

- [README principal](../README.md)
- [Diagnóstico inicial](../DIAGNOSTICO.md)
- [Análise de Code Smells](01-analise-de-smells.md)
- [Cobertura de Testes](02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](03-ferramentas.md)
- [Arquitetura e Dependências](04-arquitetura-e-dependencias.md)
- [Documentação do Projeto](06-documentacao.md)
- [Changelog](../CHANGELOG.md)
- [Evidências das refatorações](evidencias/)

### Evidências adicionais a complementar

- Links individuais dos comentários de code review.
- Links das respectivas aprovações.
- Levantamento completo de autoria das Pull Requests.
- Levantamento das revisões realizadas por integrante.
- Datas de criação e merge das Pull Requests.
- Capturas de tela das proteções das branches.
- Capturas de tela das execuções bem-sucedidas do CI.
- Saída final dos comandos git log e git shortlog.
- Resultados finais dos Quality Gates.
- Confirmação da configuração definitiva do Checkstyle.
- Confirmação da configuração do formatador.
- Link da Pull Request de integração definitiva da documentação.

## Roteiro de 1 minuto

O desenvolvimento das refatorações foi organizado
utilizando Git e GitHub, com branches específicas
para cada etapa do trabalho.

Mantivemos uma branch original, destinada a preservar
a versão inicial do projeto, e a branch main,
destinada à integração das alterações refatoradas.

As modificações foram registradas por meio de commits
seguindo o padrão Conventional Commits e organizadas
em Pull Requests.

As revisões consideraram a qualidade do código,
os testes automatizados e as técnicas de refatoração
aplicadas, utilizando comentários classificados
como bloqueantes ou não bloqueantes.

Entre os apontamentos, podemos destacar a remoção
de métodos sem utilização, a extração de constantes
e a correção da exposição da senha no cadastro.

Também implementamos a integração contínua com
GitHub Actions, automatizando as verificações
de qualidade e a validação das mensagens de commit.

Durante a apresentação, serão demonstrados o histórico
das Pull Requests, os exemplos de code review,
a evolução dos commits e as configurações
de proteção e integração contínua do repositório.