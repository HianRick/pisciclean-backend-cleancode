# Changelog

Todas as alterações relevantes realizadas no backend do Pisciclean serão documentadas neste arquivo.

O formato é baseado no [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/).

## [Unreleased]

### Added

#### Ferramentas de qualidade

- Configuração do Checkstyle para análise estática e verificação de padrões de código.
- Configuração do JaCoCo para medição da cobertura dos testes automatizados.
- Configuração do Husky para gerenciamento dos hooks do Git.
- Configuração do Commitlint para validação das mensagens de commit seguindo Conventional Commits.
- Hook `pre-commit` para execução do Checkstyle.
- Hook `commit-msg` para validação das mensagens de commit.
- Registro do baseline inicial de 34 violações do Checkstyle em `docs/evidencias/00-baseline-original/baseline-checkstyle.txt`.
- Template de Pull Request com identificação do smell, técnica aplicada, testes, lint e cobertura.
- Workflow de integração contínua no GitHub Actions para compilação, testes, Checkstyle, JaCoCo e Commitlint.
- Publicação do relatório de cobertura do JaCoCo como artefato do CI.
- Configuração de limites de duração de 15 minutos para o job build e cinco minutos para o job commitlint.
- Arquivo `checkstyle-suppressions.xml` com supressões justificadas para as 13 violações remanescentes.

#### Testes automatizados

- Testes de caracterização de ClienteService, ServicoService, ConversaService e MensagemService.
- Testes relacionados às conversões dos mappers.
- Testes de caracterização do ClienteController.
- Dependência H2 para utilização de banco de dados em memória durante os testes.
- Perfil `test` para configuração do ambiente de testes.
- Testes específicos para o record MensagemInput.
- Testes das operações de cadastro e login transferidas para o ClienteService.
- Testes das novas conversões do ClienteMapper.
- Testes relacionados à utilização do enum Role.
- Teste de verificação da ausência da senha na resposta do cadastro.

#### Componentes e estruturas

- Record `MensagemInput` para agrupar os parâmetros necessários à criação de mensagens.
- Componente `ResumoChatGenerator` para geração de resumos das conversas do chatbot.
- Enum `Role` com os valores USER e ADMIN.
- DTO `ClienteCadastroDTO` para representar os dados de entrada do cadastro.
- DTO `ClienteLoginRequestDTO` para representar as credenciais de autenticação.
- DTO `ClienteCadastroOutputDTO` para representar os dados retornados no cadastro, sem incluir a senha.
- Método `pertenceAo(UUID idCliente)` na entidade Conversa para encapsular a validação de propriedade.

#### Documentação

- Índice da documentação em `docs/README.md`.
- Seis documentos correspondentes aos blocos exigidos pela disciplina:
  - Análise de Code Smells.
  - Cobertura de Testes.
  - Ferramentas de Qualidade.
  - Arquitetura e Dependências.
  - Organização do Repositório.
  - Documentação do Projeto.
- Diagramas Mermaid da arquitetura antes e depois das refatorações.
- Registros de decisões arquiteturais (ADRs).
- Evidências das medições realizadas durante as refatorações.
- Evidências finais dos testes, Checkstyle, JaCoCo e build em `docs/evidencias/07-validacao-final/`.
- Roteiros de apresentação para os seis blocos da documentação.
- Registro das autorias, revisões, aprovações e correções realizadas nas Pull Requests.

### Changed

#### CS-01 — Large Class

- Extração da geração de resumos do ServicoService para o componente ResumoChatGenerator.
- Substituição de números mágicos e textos fixos por constantes simbólicas.
- Extração de métodos auxiliares para vinculação e validação de conversas.
- Reorganização das responsabilidades do ServicoService.

O smell foi parcialmente tratado, permanecendo uma quantidade elevada de dependências no serviço.

**Referência:** [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10).

#### CS-02 — Primitive Obsession

- Substituição da representação dos papéis por String pelo enum Role.
- Atualização da entidade Cliente e dos DTOs relacionados.
- Configuração da persistência do enum utilizando `EnumType.STRING`.
- Restrição dos papéis aceitos aos valores USER e ADMIN.
- Definição de USER como papel padrão quando o papel informado no DTO de cadastro é nulo.

**Referência:** [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11).

#### CS-03 — Alternative Classes with Different Interfaces

- Centralização das operações de criação e listagem de mensagens no MensagemService.
- Reorganização do ConversaService para concentrar as operações de conversas.
- Padronização dos nomes das operações de mensagens.
- Substituição de parâmetros soltos pelo objeto MensagemInput.
- Centralização da persistência das mensagens em um método auxiliar.
- Atualização dos controllers e transferência dos testes relacionados às mensagens para o MensagemServiceTest.

**Referência:** [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9).

#### CS-04 — Shotgun Surgery

- Centralização das conversões de Cliente para ClienteOutputDTO no ClienteMapper.
- Reutilização do ClienteMapper no ConversaMapper e ServicoMapper.
- Reutilização dos mappers existentes nas operações do ConversaService.

**Referência:** [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8).

#### CS-05 — Duplicate Code

- Redução da duplicação nas conversões entre entidades e DTOs.
- Reutilização do MensagemMapper nas operações relacionadas às mensagens.
- Centralização da persistência e consulta das mensagens.
- Centralização da busca e validação de propriedade das conversas.

**Referências:** [PR #8](https://github.com/HianRick/pisciclean-backend-cleancode/pull/8), [PR #9](https://github.com/HianRick/pisciclean-backend-cleancode/pull/9) e [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10).

#### CS-08 — Inappropriate Intimacy

- Transferência das operações de cadastro e login do ClienteController para o ClienteService.
- Remoção do acesso direto à persistência pelo ClienteController.
- Substituição da entidade Cliente pelo ClienteCadastroDTO na entrada do cadastro.
- Substituição do Map de credenciais pelo ClienteLoginRequestDTO na operação de login.
- Centralização das conversões de cadastro e login no ClienteMapper.
- Reorganização dos testes do controller e do serviço.

**Referência:** [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11).

#### CS-09 — Message Chains

- Encapsulamento da validação de propriedade das conversas na entidade Conversa.
- Substituição da navegação direta entre objetos pelo método `pertenceAo`.
- Atualização das validações realizadas pelo MensagemService e ServicoService.

**Referência:** [PR #10](https://github.com/HianRick/pisciclean-backend-cleancode/pull/10).

#### Organização e qualidade do código

- Centralização da configuração do PasswordEncoder.
- Substituição de valores fixos por constantes nos pontos refatorados.
- Inclusão de chaves nas estruturas condicionais identificadas pelo Checkstyle.
- Adequação das dependências injetadas nos componentes.
- Adaptação dos testes existentes às alterações estruturais.
- Configuração do teste de carregamento do contexto Spring para utilizar o perfil `test`.
- Ativação do Checkstyle em modo bloqueante mediante a configuração de `checkstyle.fail=true`.
- Integração das supressões justificadas às configurações do Checkstyle e Maven.

#### Documentação

- Atualização do README principal com informações de instalação, execução, tecnologias e arquitetura.
- Atualização do diagnóstico com o baseline, os ajustes do planejamento e os resultados finais.
- Recuperação e integração dos seis documentos à main por meio do PR #17.
- Consolidação das evidências de autoria, code reviews, aprovações e histórico de commits.
- Atualização dos documentos com os resultados finais dos testes e ferramentas de qualidade.
- Revisão das referências internas e organização das evidências.
- Redução de informações repetidas nos seis documentos, preservando os requisitos da disciplina.
- Registro das decisões sobre as supressões do Checkstyle e a não adoção do Spotless.
- Atualização das limitações conhecidas e dos registros de decisões arquiteturais.

### Removed

#### CS-06 — Dead Code

- Remoção do método `atualizarStatus` sem utilização no ServicoService.
- Remoção do método `createCliente` sem utilização no ClienteService.
- Remoção da implementação original não utilizada do método `toEntity` no ClienteMapper.
- Remoção do método `existsByLogin` sem utilização no ClienteRepository, identificado durante o code review.
- Remoção de dependências injetadas e imports desnecessários.
- Remoção dos testes associados aos métodos identificados como código morto.

O método `toEntity` foi posteriormente introduzido com uma nova responsabilidade na conversão do ClienteCadastroDTO para a entidade Cliente.

**Referência:** [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7).

#### CS-07 — Comments

- Remoção de comentários obsoletos.
- Remoção de comentários relacionados ao histórico de modificações.
- Remoção de comentários redundantes que não contribuíam para a compreensão do código.

**Referência:** [PR #7](https://github.com/HianRick/pisciclean-backend-cleancode/pull/7).

### Fixed

- Ajuste do ambiente de testes para eliminar a necessidade de um PostgreSQL ativo durante o carregamento do contexto Spring.
- Implementação de `equals`, `hashCode` e `toString` no record MensagemInput para tratar adequadamente o atributo do tipo `byte[]`.
- Correção dos apontamentos do SonarQube relacionados à implementação de MensagemInput.
- Reorganização das assertions nos testes de geração de resumos.
- Ajuste da validação do timestamp nos testes de conversão de mensagens.
- Inclusão da verificação de que o repository de mensagens não é consultado quando a conversa não existe.
- Inclusão da verificação de delegação da atualização do cliente ao ClienteService.
- Ajuste da organização e indentação do ConversaMapper.
- Correção dos caminhos das evidências e das referências do README e diagnóstico.
- Recuperação dos documentos inicialmente integrados em uma branch intermediária.

### Security

- Correção da exposição da senha na resposta do endpoint `POST /cliente`.
- Separação dos DTOs de entrada e saída do cadastro.
- Criação do ClienteCadastroOutputDTO, contendo somente os dados necessários à resposta.
- Atualização dos testes automatizados para validar a ausência do campo `senha` no JSON retornado pelo cadastro.

A correção foi realizada durante o code review do PR #11, após um comentário bloqueante.

**Referências:**

- [PR #11](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11)
- [Comentário bloqueante](https://github.com/HianRick/pisciclean-backend-cleancode/pull/11#discussion_r4747353882)
- [Commit da correção — 140c6f4](https://github.com/HianRick/pisciclean-backend-cleancode/commit/140c6f4)

## Indicadores de qualidade

### Evolução das refatorações

| Etapa | Violações Checkstyle | Cobertura de instruções | Cobertura de branches |
|---|---:|---:|---:|
| Baseline anterior às refatorações | 34 | 89% | 80% |
| Dead Code e Comments | 22 | 90% | 82% |
| Centralização dos mappers | 22 | 89% | 83% |
| Unificação dos serviços | 20 | 90% | 86% |
| Large Class e Message Chains | 15 | 90% | 86% |
| Primitive Obsession e Inappropriate Intimacy | 13 | 91% | 86% |
| Validação final com supressões | 0 não suprimidas | 91% | 86% |

A redução de 34 para 13 violações corresponde a aproximadamente 61,8% de redução obtida pelas refatorações estruturais.

As 13 violações remanescentes receberam supressões justificadas, permitindo a ativação do Checkstyle bloqueante.

As supressões não representam a eliminação estrutural das ocorrências.

### Validação final — 01/12/2026

Comando utilizado:

```powershell
.\mvnw.cmd clean verify "-Ddependency-check.skip=true"
```

| Indicador | Resultado final |
|---|---:|
| Testes executados | 80 |
| Classes de teste | 10 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |
| Cobertura de instruções | 91% |
| Cobertura de linhas | 90,9% |
| Cobertura de branches | 86% |
| Violações não suprimidas do Checkstyle | 0 |

- **Checkstyle bloqueante:** ativado.
- **Tempo do build local:** 13,339 segundos.
- **Resultado:** BUILD SUCCESS.

O OWASP Dependency Check foi ignorado nessa execução. Portanto, o sucesso do build não comprova a ausência de vulnerabilidades nas dependências.

**Evidências:**

- [Relatório final do JaCoCo](docs/evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](docs/evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado do Checkstyle no terminal](docs/evidencias/07-validacao-final/checkstyle-terminal1.png)
- [Resultado final dos testes e build](docs/evidencias/07-validacao-final/checkstyle-terminal2.png)

## Decisões sobre as ferramentas de qualidade

### Spotless

O Spotless, utilizando google-java-format, foi previsto no diagnóstico, mas não foi adotado.

Aplicá-lo ao fim do projeto reformataria os arquivos Java, gerando um diff amplo sem relação direta com as refatorações e dificultando a revisão das PRs.

A consistência de estilo ficou a cargo do Checkstyle e do formatador da IDE.

Não foi implementada uma etapa automatizada de formatação integrada ao Maven ou ao CI.

### PMD

O PMD foi previsto inicialmente, mas não foi adotado, considerando a utilização do Checkstyle e do SonarQube Cloud nas análises estáticas realizadas.

Não foi produzida uma medição independente de complexidade ciclomática pelo PMD.

As justificativas estão registradas em [Ferramentas de Qualidade](docs/03-ferramentas.md) e [Documentação do Projeto](docs/06-documentacao.md).

## Observações sobre compatibilidade

As refatorações buscaram preservar as funcionalidades existentes e melhorar a estrutura interna do código.

Entretanto, foram realizadas algumas alterações intencionais de comportamento:

- Restrição dos papéis dos clientes aos valores USER e ADMIN mediante a introdução do enum Role.
- Definição de USER como papel padrão quando o papel informado no DTO de cadastro é nulo.
- Remoção da senha da resposta do cadastro, por questões de segurança.

Essas alterações foram documentadas no diagnóstico e protegidas por testes automatizados.

## Limitações conhecidas

Os seguintes problemas funcionais e de segurança permaneceram fora do escopo:

- Armazenamento da senha em texto puro durante o cadastro.
- Inconsistências no processo de autenticação.
- Inversão dos campos login e role na resposta de login.
- Possibilidade de informar ADMIN durante o cadastro.
- Ausência de exclusão efetiva do cliente.
- Diferenças de validação e tratamento de imagens entre os endpoints de mensagens.
- Configuração de segurança com rotas liberadas.

Também permanecem as seguintes limitações técnicas:

- Large Class parcialmente tratado no ServicoService.
- Supressões do Checkstyle que devem ser revisadas durante futuras alterações.
- Cobertura parcial dos controllers.
- Ausência de testes específicos de integração com PostgreSQL.
- Ausência de um formatador automatizado integrado ao CI.
- Ausência de resultados comprovados da análise de vulnerabilidades das dependências.

Essas limitações devem ser consideradas em futuras alterações, especialmente antes de uma eventual utilização do sistema em produção.

## Referências

- [README principal](README.md)
- [Diagnóstico inicial e plano de refatoração](DIAGNOSTICO.md)
- [Índice da documentação](docs/README.md)
- [Análise de Code Smells](docs/01-analise-de-smells.md)
- [Cobertura de Testes](docs/02-cobertura-de-testes.md)
- [Ferramentas de Qualidade](docs/03-ferramentas.md)
- [Arquitetura e Dependências](docs/04-arquitetura-e-dependencias.md)
- [Organização do Repositório](docs/05-repositorio.md)
- [Documentação do Projeto](docs/06-documentacao.md)
- [Evidências das refatorações](docs/evidencias/)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [Histórico de commits](https://github.com/HianRick/pisciclean-backend-cleancode/commits/main/)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)

[Unreleased]: https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main