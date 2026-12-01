# Changelog

Todas as alterações relevantes realizadas no backend
do Pisciclean serão documentadas neste arquivo.

O formato é baseado no
[Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/).

## [Unreleased]

### Added

#### Ferramentas de qualidade

- Configuração do Checkstyle para análise estática
  e verificação de padrões de código.
- Configuração do JaCoCo para medição da cobertura
  dos testes automatizados.
- Configuração do Husky para gerenciamento dos hooks
  do Git.
- Configuração do Commitlint para validação das mensagens
  de commit seguindo o padrão Conventional Commits.
- Hook `pre-commit` para execução do Checkstyle.
- Hook `commit-msg` para validação das mensagens de commit.
- Registro do baseline inicial de violações do Checkstyle
  no arquivo `docs/evidencias/00-baseline-original/baseline-checkstyle.txt`.
- Workflow de CI no GitHub Actions executando testes, Checkstyle, JaCoCo e commitlint.
- Template de pull request com checklist (smell, técnica, teste, lint, cobertura).
- Supressões justificadas do Checkstyle em `checkstyle-suppressions.xml` para as 13 violações remanescentes (Checkstyle mantido como não bloqueante).


#### Testes automatizados

- Testes de caracterização das classes ClienteService,
  ServicoService, ConversaService e MensagemService.
- Testes das conversões realizadas por ClienteMapper,
  ConversaMapper, ServicoMapper e MensagemMapper.
- Testes de caracterização do ClienteController.
- Dependência H2 para utilização de um banco de dados
  em memória durante os testes.
- Perfil `test` para configuração do ambiente de testes.
- Testes específicos para o objeto MensagemInput.
- Testes relacionados às operações de cadastro e login
  transferidas para o ClienteService.
- Testes para as novas conversões do ClienteMapper.
- Testes relacionados à utilização do enum Role.

#### Componentes e estruturas

- Record MensagemInput para agrupar os parâmetros
  necessários à criação de mensagens.
- Componente ResumoChatGenerator para geração de resumos
  das conversas do chatbot.
- Enum Role com os valores USER e ADMIN.
- DTO ClienteCadastroDTO para representação dos dados
  utilizados no cadastro de clientes.
- DTO ClienteLoginRequestDTO para representação
  das credenciais de autenticação.
- Método `pertenceAo(UUID idCliente)` na entidade Conversa
  para encapsular a validação de propriedade.
- DTO ClienteCadastroOutputDTO para representação dos
  dados retornados no cadastro, sem exposição da senha.

#### Documentação

- Índice da documentação em `docs/README.md`.
- Documento de análise dos code smells.
- Documento de cobertura de testes.
- Documento das ferramentas de qualidade.
- Documento de arquitetura e dependências.
- Documento de organização do repositório.
- Documento de instalação, execução e decisões arquiteturais.
- Diagramas Mermaid da arquitetura antes e depois
  das refatorações.
- Registros de decisões arquiteturais (ADRs).
- Evidências das medições realizadas durante as etapas
  de refatoração.
- Roteiros de apresentação para os seis blocos
  da documentação.

### Changed

#### CS-01 — Large Class

- Extração da lógica de geração de resumos do
  ServicoService para o componente ResumoChatGenerator.
- Introdução de constantes para substituir os números
  mágicos utilizados na geração de resumos.
- Extração de métodos auxiliares para vinculação e
  validação de conversas nas solicitações de serviços.
- Reorganização das responsabilidades do ServicoService.
- Extração dos textos fixos utilizados na geração
  de resumos para constantes simbólicas.

#### CS-02 — Primitive Obsession

- Substituição da representação do papel do cliente
  por String pelo enum Role.
- Atualização da entidade Cliente e dos DTOs relacionados.
- Configuração da persistência do enum utilizando
  `EnumType.STRING`.
- Restrição dos papéis aceitos aos valores USER e ADMIN.
- Definição de USER como papel padrão quando o papel
  informado no DTO de cadastro é nulo.

#### CS-03 — Alternative Classes with Different Interfaces

- Centralização das operações de criação e listagem
  de mensagens no MensagemService.
- Reorganização do ConversaService para concentrar
  as operações relacionadas às conversas.
- Padronização dos nomes das operações de mensagens.
- Substituição de parâmetros soltos pelo objeto
  MensagemInput.
- Centralização da persistência das mensagens
  em um método auxiliar.
- Atualização dos controllers para delegar as operações
  de mensagens ao serviço responsável.
- Transferência dos testes relacionados às mensagens
  para o MensagemServiceTest.

#### CS-04 — Shotgun Surgery

- Centralização das conversões de Cliente para
  ClienteOutputDTO no ClienteMapper.
- Introdução da dependência do ClienteMapper
  no ConversaMapper e no ServicoMapper.
- Reutilização dos mappers existentes nas operações
  do ConversaService.

#### CS-05 — Duplicate Code

- Redução da duplicação de código relacionada às
  conversões entre entidades e DTOs.
- Reutilização do MensagemMapper nas operações
  relacionadas às mensagens.
- Centralização da persistência e consulta das mensagens.
- Encapsulamento da validação de propriedade das conversas.

#### CS-08 — Inappropriate Intimacy

- Transferência das operações de cadastro e login
  do ClienteController para o ClienteService.
- Remoção do acesso direto à persistência pelo
  ClienteController.
- Substituição da entidade Cliente pelo ClienteCadastroDTO
  na operação de cadastro.
- Substituição do Map de credenciais pelo
  ClienteLoginRequestDTO na operação de login.
- Centralização das conversões de cadastro e login
  no ClienteMapper.
- Reorganização dos testes do controller e do serviço.

#### CS-09 — Message Chains

- Encapsulamento da validação de propriedade das
  conversas na entidade Conversa.
- Substituição da navegação direta entre objetos
  pelo método `pertenceAo`.
- Atualização das validações realizadas pelo
  MensagemService e pelo ServicoService.

#### Organização e qualidade do código

- Reorganização da configuração do PasswordEncoder.
- Substituição de mensagens de erro repetidas
  por constantes, nos pontos refatorados.
- Inclusão de chaves nas estruturas condicionais
  identificadas pelo Checkstyle.
- Adequação das dependências injetadas nos componentes.
- Adaptação dos testes existentes às alterações
  estruturais realizadas.
- Configuração do teste de carregamento do contexto
  Spring para utilizar o perfil `test`.

#### Documentação

- Atualização do README principal com informações
  de instalação, execução, tecnologias e arquitetura.
- Inclusão dos resultados das refatorações e dos
  comandos de validação de qualidade.
- Atualização do diagnóstico inicial com as métricas
  do baseline e os ajustes do planejamento.
- Complementação das limitações e dos defeitos
  conhecidos do sistema.
- Organização da documentação conforme os seis
  blocos exigidos na disciplina.

### Removed

#### CS-06 — Dead Code

- Remoção do método `atualizarStatus` sem utilização
  no ServicoService.
- Remoção do método `createCliente` sem utilização
  no ClienteService.
- Remoção da implementação original não utilizada
  do método `toEntity` no ClienteMapper.
- Remoção de dependências injetadas sem utilização.
- Remoção de imports desnecessários.
- Remoção dos testes associados aos métodos
  identificados como código morto.

O método `toEntity` foi posteriormente introduzido
com uma nova responsabilidade na conversão do
ClienteCadastroDTO para a entidade Cliente.

#### CS-07 — Comments

- Remoção de comentários obsoletos.
- Remoção de comentários relacionados ao histórico
  de modificações.
- Remoção de comentários redundantes que não
  contribuíam para a compreensão do código.

### Fixed

- Ajuste do ambiente de testes para eliminar a
  necessidade de um PostgreSQL ativo durante
  o teste de carregamento do contexto Spring.
- Implementação de `equals`, `hashCode` e `toString`
  no record MensagemInput para tratar adequadamente
  o atributo do tipo `byte[]`.
- Ajustes nos apontamentos de qualidade identificados
  pelo SonarQube durante as refatorações.

### Security

- Correção da exposição da senha na resposta do endpoint
  POST /cliente.
- Separação dos DTOs de entrada e saída do cadastro.
- Atualização dos testes automatizados para validar
  a ausência do campo senha na resposta do cadastro.

### Indicadores de qualidade

Resultados registrados após as cinco refatorações
estruturais:

| Indicador | Baseline | Após as refatorações |
|---|---:|---:|
| Violações do Checkstyle | 34 | 13 |
| Cobertura de instruções | 89% | 91% |
| Cobertura de branches | 80% | 86% |

A redução das violações do Checkstyle corresponde
a aproximadamente 61,8%.

Os resultados representam as medições realizadas
durante as refatorações estruturais e serão
atualizados após a validação final das ferramentas.

### Observações sobre compatibilidade

As refatorações foram realizadas com o objetivo
de preservar as funcionalidades existentes e
melhorar a estrutura interna do código.

A introdução do enum Role restringe os valores
aceitos para os papéis dos clientes, enquanto
o DTO de cadastro utiliza USER como valor padrão
quando o papel informado é nulo.

Essas alterações representam diferenças pontuais
em relação ao comportamento da versão original.

A exposição da senha na resposta do cadastro foi corrigida
durante o code review do PR #11, representando uma alteração
pontual no contrato da API por questões de segurança.

Os demais defeitos funcionais e de segurança
registrados no diagnóstico permanecem fora
do escopo das refatorações.

Entre eles estão:

- Armazenamento da senha em texto puro no cadastro.
- Exposição da senha na resposta do cadastro.
- Inconsistências no processo de autenticação.
- Inversão dos campos login e role na resposta de login.
- Possibilidade de informar ADMIN no cadastro.
- Ausência de exclusão efetiva do cliente.
- Diferenças de validação entre os endpoints de mensagens.
- Configuração de segurança com rotas liberadas.

Esses problemas devem ser considerados em futuras
alterações, especialmente antes de uma eventual
utilização do sistema em produção.

### Referências

- [Diagnóstico inicial](DIAGNOSTICO.md)
- [Documentação das refatorações](docs/README.md)
- [Evidências das refatorações](docs/evidencias/)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)

[Unreleased]: https://github.com/HianRick/pisciclean-backend-cleancode/compare/original...main
