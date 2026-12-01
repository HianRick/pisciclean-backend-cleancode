# 05 — Organização do Repositório

## 1. Organização do trabalho

O desenvolvimento das refatorações do backend do Pisciclean
foi organizado de maneira incremental, utilizando Git
para o controle de versão e GitHub para o gerenciamento
das alterações e colaboração entre os integrantes.

O trabalho foi dividido em etapas, contemplando a
configuração das ferramentas de qualidade, implementação
dos testes de caracterização, refatorações estruturais
e elaboração da documentação.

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

O planejamento inicial das atividades está registrado
no [diagnóstico do projeto](../DIAGNOSTICO.md).

## 2. Organização das branches

O repositório foi organizado com branches destinadas
à preservação da versão original, integração das
alterações e desenvolvimento das refatorações.

| Branch | Finalidade |
|---|---|
| `original` | Preservar a versão original do software. |
| `main` | Concentrar a versão refatorada e validada do projeto. |
| `refactor/*` | Desenvolver refatorações específicas. |
| `docs/*` | Elaborar e atualizar a documentação. |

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

- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Commit original](https://github.com/HianRick/pisciclean-backend-cleancode/commit/6c43824b5ad28168fea1ef32f2d9c9f144392468)

### 2.2 Branch main

A branch main é destinada à integração das alterações
revisadas e aprovadas pelos integrantes.

O fluxo definido estabelece que as alterações devem
ser integradas por meio de Pull Requests, após a
realização do code review e das verificações de
qualidade aplicáveis.

[Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)

### 2.3 Branches de refatoração

| Branch | Objetivo | Smells |
|---|---|---|
| `refactor/007-dead-code-comments` | Remover código morto e comentários obsoletos. | CS-06 e CS-07 |
| `refactor/008-centraliza-mappers` | Centralizar as conversões entre entidades e DTOs. | CS-04 e CS-05 |
| `refactor/009-unifica-mensagens` | Unificar as operações relacionadas às mensagens. | CS-03 |
| `refactor/010-servico-responsabilidades` | Reorganizar as responsabilidades do serviço de solicitações. | CS-01 e CS-09 |
| `refactor/011-desacopla-controller` | Desacoplar o controller da persistência e introduzir o enum Role. | CS-02 e CS-08 |
| `docs/012-documentacao-final` | Elaborar a documentação final das refatorações. | — |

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

O diagrama representa a ordem planejada de integração.
As datas e os merges efetivamente realizados devem
ser conferidos no histórico das Pull Requests.

## 3. Convenção de commits

O projeto utiliza o padrão Conventional Commits
para padronizar as mensagens e facilitar a identificação
das alterações realizadas.

### 3.1 Estrutura das mensagens

```text
tipo: descricao da alteracao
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

### 3.3 Exemplos de mensagens

```text
refactor: reorganiza responsabilidades dos servicos
refactor: desacopla ClienteController e introduz enum Role
docs: adiciona evidencias das refatoracoes Primitive Obsession e Inappropriate Intimacy
docs: atualiza README principal e adiciona indice da documentacao
docs: atualiza diagnostico e registra baseline de qualidade
docs: documenta analise e refatoracao dos code smells
docs: documenta testes automatizados e cobertura de codigo
```

As mensagens são verificadas pelo Commitlint,
integrado ao hook `commit-msg` por meio do Husky.

A validação das mensagens de commit no ambiente de
integração contínua será complementada após a
configuração do GitHub Actions.

### Referências

- [Commitlint](../commitlint.config.js)
- [Hook commit-msg](../.husky/commit-msg)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)

## 4. Pull Requests

As alterações foram organizadas em Pull Requests
específicas, permitindo a revisão individual das
refatorações e a identificação dos smells relacionados.

Cada Pull Request deve apresentar:

- Objetivo da alteração.
- Identificação dos smells relacionados.
- Descrição das modificações realizadas.
- Técnicas de refatoração aplicadas.
- Testes que protegem as alterações.
- Resultados do Checkstyle.
- Resultados de cobertura do JaCoCo.
- Links para as evidências.

### 4.1 Registro das Pull Requests

| PR | Alteração | Autor | Revisor | Smell | Status |
|---|---|---|---|---|---|
| A confirmar | Configuração das ferramentas de qualidade | A confirmar | A confirmar | — | A confirmar |
| A confirmar | Testes de caracterização dos serviços e mappers | A confirmar | A confirmar | — | A confirmar |
| A confirmar | Testes de caracterização do controller | A confirmar | A confirmar | — | A confirmar |
| A confirmar | Remoção de código morto e comentários | A confirmar | A confirmar | CS-06 e CS-07 | Implementado |
| A confirmar | Centralização dos mappers | A confirmar | A confirmar | CS-04 e CS-05 | Implementado |
| A confirmar | Unificação das operações de mensagens | A confirmar | A confirmar | CS-03 | Implementado |
| A confirmar | Reorganização das responsabilidades dos services | A confirmar | A confirmar | CS-01 e CS-09 | Implementado |
| A confirmar | Desacoplamento do ClienteController e enum Role | A confirmar | A confirmar | CS-02 e CS-08 | Implementado |
| A confirmar | Configuração da integração contínua | A confirmar | A confirmar | — | Pendente |
| A confirmar | Finalização das ferramentas de qualidade | A confirmar | A confirmar | — | Pendente |
| A confirmar | Documentação final | A confirmar | A confirmar | — | Em elaboração |

A tabela deverá ser consolidada de acordo com
as Pull Requests efetivamente registradas no GitHub.

Os números, autores, revisores e status deverão ser
preenchidos após a conferência do histórico.

[Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

### 4.2 Template de Pull Request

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

## 5. Code Review

O processo de code review permite que as alterações
realizadas por um integrante sejam avaliadas por
outro membro da equipe antes da integração.

As revisões devem considerar:

- Legibilidade e organização do código.
- Adequação das técnicas de refatoração.
- Preservação dos comportamentos existentes.
- Correta separação de responsabilidades.
- Adequação dos testes.
- Resultados das ferramentas de qualidade.
- Possíveis impactos nas demais funcionalidades.

### 5.1 Classificação dos comentários

Os comentários de revisão são classificados de
acordo com a necessidade de alteração.

| Classificação | Descrição |
|---|---|
| `[BLOQUEANTE]` | Problema que deve ser corrigido antes da aprovação e integração da PR. |
| `[NÃO BLOQUEANTE]` | Sugestão de melhoria que não impede a aprovação, mas deve ser avaliada e resolvida. |

As discussões devem ser resolvidas antes do merge,
conforme as regras estabelecidas para o trabalho.

### 5.2 Exemplos de comentários de revisão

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

Os links dos comentários originais e suas respectivas
resoluções deverão ser inseridos após a conferência
das Pull Requests.

### 5.3 Evidências de code review

| PR | Revisor | Comentário | Classificação | Resolução | Aprovação |
|---|---|---|---|---|---|
| A preencher | A preencher | Link do comentário | A confirmar | Link da correção ou resolução | Link da aprovação |

A tabela será complementada com os comentários
efetivamente realizados no GitHub.

Cada Pull Request deverá possuir pelo menos uma
aprovação de outro integrante, sem considerar
autoaprovações.

## 6. Participação dos integrantes

Conforme os requisitos da disciplina, cada integrante
deve ser autor de pelo menos duas Pull Requests
e revisor de pelo menos duas Pull Requests de colegas.

### 6.1 Controle da participação

| Integrante | PRs como autor | PRs como revisor | Requisito atendido |
|---|---|---|---|
| Patricia Morais | A confirmar | A confirmar | A confirmar |
| Hian Rick | A confirmar | A confirmar | A confirmar |
| Katleen Martins | A confirmar | A confirmar | A confirmar |

O levantamento deverá considerar o histórico das
Pull Requests e as revisões efetivamente realizadas,
não apenas a quantidade de commits de cada integrante.

## 7. Integração contínua e verificações de qualidade

A integração contínua tem como objetivo automatizar
a validação das alterações submetidas ao repositório.

As verificações previstas incluem:

| Verificação | Ferramenta | Situação |
|---|---|---|
| Compilação | Maven | Executada localmente |
| Testes automatizados | JUnit, Mockito e AssertJ | Executados localmente |
| Análise de padrões de código | Checkstyle | Configurado localmente |
| Cobertura de testes | JaCoCo | Configurado localmente |
| Validação de commits | Commitlint | Configurado no hook |
| Análise estática nas PRs | SonarQube Cloud | Utilizado |
| Automatização das verificações | GitHub Actions | Pendente |

### 7.1 Fluxo previsto de integração contínua

```mermaid
flowchart TD
    A[Alteracao em uma branch]
    B[Commit]
    C[Push para GitHub]
    D[Pull Request]
    E[GitHub Actions]
    F[SonarQube Cloud]
    G[Code Review]
    H{Checks aprovados e review aprovado?}
    I[Corrigir apontamentos]
    J[Merge na main]

    A --> B
    B --> C
    C --> D
    D --> E
    D --> F
    D --> G
    E --> H
    F --> H
    G --> H
    H -->|Nao| I
    I --> A
    H -->|Sim| J
```

Esse fluxo representa o processo esperado após
a finalização da integração contínua e das regras
de proteção da branch main.

### 7.2 GitHub Actions

A configuração do workflow será integrada após
a finalização das Pull Requests de refatoração.

Após a implementação, deverão ser documentados:

- Arquivo de configuração do workflow.
- Eventos responsáveis por iniciar sua execução.
- Etapas de compilação e testes.
- Verificação do Checkstyle.
- Validação dos commits.
- Geração dos relatórios de cobertura.
- Evidências de execuções bem-sucedidas.

**Situação:** pendente de integração e validação.

[GitHub Actions do repositório](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

### 7.3 SonarQube Cloud

O SonarQube Cloud foi utilizado para analisar
as alterações submetidas nas Pull Requests.

Os apontamentos identificados durante as análises
foram utilizados como apoio na avaliação da qualidade
e na revisão do código.

Entre os exemplos está a revisão da implementação
do record MensagemInput, que recebeu ajustes nos
métodos equals, hashCode e toString após apontamentos
da ferramenta.

Os resultados finais dos Quality Gates deverão
ser registrados após a conferência das PRs.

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
verificações previstas para o ambiente de CI.

Durante as refatorações, o Checkstyle foi utilizado
em modo de acompanhamento, sem bloquear os commits
por causa das violações existentes.

A obrigatoriedade do linter será habilitada após
a avaliação das violações remanescentes.

Os detalhes das ferramentas estão disponíveis em
[Ferramentas de Qualidade](03-ferramentas.md).

## 9. Proteção das branches

As branches principais devem possuir mecanismos
de proteção que preservem a versão original e
garantam a qualidade das alterações integradas.

### 9.1 Proteção da branch original

| Regra | Finalidade | Situação |
|---|---|---|
| Impedir alterações diretas | Preservar o commit original. | A confirmar |
| Impedir exclusão da branch | Manter a referência para comparação. | A confirmar |
| Impedir force push | Evitar alterações no histórico. | A confirmar |

A branch original deve permanecer associada ao
commit registrado no diagnóstico inicial.

### 9.2 Proteção da branch main

| Regra | Finalidade | Situação |
|---|---|---|
| Exigir Pull Request | Impedir integração direta de alterações. | A confirmar |
| Exigir pelo menos uma aprovação | Garantir a revisão por outro integrante. | A confirmar |
| Exigir resolução das discussões | Garantir o tratamento dos comentários de review. | A confirmar |
| Exigir checks de qualidade aprovados | Impedir integração de alterações que falhem nas verificações obrigatórias. | Pendente |
| Impedir force push | Preservar o histórico de desenvolvimento. | A confirmar |
| Impedir exclusão da branch | Preservar a versão principal do projeto. | A confirmar |

A configuração do check obrigatório deverá ser
realizada após a integração do workflow à main
e sua primeira execução bem-sucedida.

Essa ordem evita que as Pull Requests dependam
de um check ainda não registrado no repositório.

As configurações deverão ser comprovadas por
capturas de tela dos rulesets ou das regras
de proteção configuradas no GitHub.

## 10. Histórico de desenvolvimento

O histórico do Git permite verificar a evolução
do projeto e identificar as alterações realizadas
desde a versão original.

### 10.1 Histórico de commits

Após a integração das alterações na main,
será utilizado o seguinte comando:

```bash
git log --oneline --graph --decorate original..main
```

O comando apresenta os commits existentes na main
que não fazem parte da branch original.

**Saída do comando:**

```text
Pendente de coleta após a finalização dos merges.
```

### 10.2 Quantidade de commits por integrante

Para consultar a distribuição de commits entre
os autores, será utilizado:

```bash
git shortlog -sn original..main
```

**Saída do comando:**

```text
Pendente de coleta após a finalização dos merges.
```

A quantidade de commits complementa a análise
da participação da equipe, mas não substitui
a verificação de autoria e revisão das Pull Requests.

### 10.3 Verificação da versão original

Para confirmar que a branch original permanece
associada ao commit registrado no diagnóstico:

```bash
git rev-parse original
```

Resultado esperado:

```text
6c43824b5ad28168fea1ef32f2d9c9f144392468
```

### 10.4 Comparação entre as versões

Para consultar os arquivos modificados entre
a versão original e a versão refatorada:

```bash
git diff --stat original..main
```

Para consultar as alterações detalhadas:

```bash
git diff original..main
```

Esses comandos permitem visualizar as mudanças
realizadas durante o desenvolvimento.

## 11. Atendimento aos requisitos do repositório

| Requisito | Situação |
|---|---|
| Repositório público | A confirmar |
| Branch original criada e congelada | A confirmar |
| Branch main contendo a versão refatorada | Aguardando integração final |
| Conventional Commits | Utilizado |
| Commitlint no hook commit-msg | Configurado |
| Commitlint no CI | Pendente |
| Linter no hook pre-commit | Configurado |
| Linter no CI | Pendente |
| Uma PR por refatoração | Conferir histórico |
| Pelo menos seis PRs no total | Conferir histórico |
| Pelo menos duas PRs por integrante | Conferir histórico |
| Pelo menos duas revisões por integrante | Conferir histórico |
| Aprovação de outro integrante em cada PR | Conferir histórico |
| Comentários substantivos classificados | Conferir histórico |
| Resolução dos comentários antes do merge | Conferir histórico |
| Template de Pull Request | Existente |
| Proteção da branch original | A confirmar |
| Proteção da branch main | A confirmar |
| Checks obrigatórios | Pendente |
| Histórico incremental das alterações | Registrado em commits e PRs |

A conferência final dos requisitos será realizada
após a conclusão dos merges, das verificações
automatizadas e da configuração das proteções.

## Evidências

### Repositório

- [Repositório do projeto](https://github.com/HianRick/pisciclean-backend-cleancode)
- [Branch original](https://github.com/HianRick/pisciclean-backend-cleancode/tree/original)
- [Branch main](https://github.com/HianRick/pisciclean-backend-cleancode/tree/main)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Issues](https://github.com/HianRick/pisciclean-backend-cleancode/issues)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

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

### Evidências adicionais pendentes

- Links diretos das Pull Requests.
- Links dos comentários de code review.
- Links das correções e aprovações.
- Datas de criação e merge das Pull Requests.
- Evidências das proteções das branches.
- Evidências das execuções do CI.
- Saída dos comandos git log e git shortlog.
- Resultados finais dos Quality Gates.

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

Durante a apresentação, será demonstrado o histórico
das Pull Requests, um exemplo de code review,
a evolução dos commits e as configurações finais
de proteção e integração contínua do repositório.