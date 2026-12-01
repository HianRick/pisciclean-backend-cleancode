# Documentação — Pisciclean Backend

Esta documentação apresenta o processo de análise, refatoração e melhoria da qualidade do backend do Pisciclean, realizado na disciplina de Clean Code do curso de Engenharia de Software.

## Índice

| Documento | Descrição |
|---|---|
| [01 — Análise de Code Smells](01-analise-de-smells.md) | Catálogo de smells, técnicas de refatoração, exemplos antes e depois e resultados. |
| [02 — Cobertura de Testes](02-cobertura-de-testes.md) | Estratégia de testes, cobertura, comparação dos resultados e limitações. |
| [03 — Ferramentas de Qualidade](03-ferramentas.md) | Ferramentas de qualidade, integração contínua, automação e utilização de inteligência artificial. |
| [04 — Arquitetura e Dependências](04-arquitetura-e-dependencias.md) | Diagramas, organização arquitetural, responsabilidades, acoplamento e dependências. |
| [05 — Organização do Repositório](05-repositorio.md) | Branches, commits, Pull Requests, participação dos integrantes e code reviews. |
| [06 — Documentação do Projeto](06-documentacao.md) | Instalação, execução, licença e registros de decisões arquiteturais. |

## Resultados consolidados

| Indicador | Resultado |
|---|---:|
| Code smells catalogados | 9 |
| Categorias de code smells contempladas | 5 |
| Grupos de técnicas de refatoração aplicados | 4 |
| Testes automatizados executados com sucesso | 80 |
| Cobertura de instruções | 91% |
| Cobertura de linhas | 90,9% |
| Cobertura de branches | 86% |
| Violações iniciais do Checkstyle | 34 |
| Violações após as refatorações | 13 |
| Violações não suprimidas na validação final | 0 |

As refatorações reduziram as violações do Checkstyle em aproximadamente 61,8%. As 13 ocorrências remanescentes receberam supressões justificadas, permitindo a ativação do Checkstyle bloqueante.

## Documentos complementares

- [README principal](../README.md)
- [Diagnóstico inicial e plano de refatoração](../DIAGNOSTICO.md)
- [Changelog](../CHANGELOG.md)
- [Licença MIT](../LICENSE)

## Evidências

- [Evidências de todas as etapas](evidencias/)
- [Baseline original](evidencias/00-baseline-original/)
- [Validação final](evidencias/07-validacao-final/)
- [Relatório final do JaCoCo](evidencias/07-validacao-final/jacoco.png)
- [Relatório final do Checkstyle](evidencias/07-validacao-final/checkstyle-summary.png)
- [Resultado final dos testes e build](evidencias/07-validacao-final/checkstyle-terminal2.png)
- [Histórico de Pull Requests](https://github.com/HianRick/pisciclean-backend-cleancode/pulls?q=is%3Apr)
- [GitHub Actions](https://github.com/HianRick/pisciclean-backend-cleancode/actions)