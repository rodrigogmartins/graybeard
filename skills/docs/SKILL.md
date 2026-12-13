---
name: docs
description: Padrões de documentação e diagramas - organização em docs/<dominio>/<caso-de-uso>, numeração RN/IC/FC/R em fluxos backend, estilo de diagramas e prompts reutilizáveis. Use ao criar, atualizar ou revisar documentação ou diagramas.
---

# Diretrizes de documentação

## Organização

- Organize diagramas em `docs/<dominio>/<caso-de-uso>/`, acompanhando a divisão do código, sem criar pastas vazias ou documentar funcionalidades não solicitadas.
- Siga as diretrizes de hierarquia visual, nomenclatura e estilo definidas em `docs/README.md`, quando esse arquivo existir no repositório.
- Defina explicitamente o modelo padrão do workspace em `.vscode/settings.json` e mantenha prompts reutilizáveis em `.github/prompts/` alinhados a esse modelo no front matter. Confirme sua disponibilidade na conta e na versão do VS Code de quem executará o prompt.

## Conteúdo

- Atualize README, exemplos de chamadas e demais materiais diretamente afetados, sem duplicar detalhes desnecessariamente.
- Documente o comportamento verificado no código. Identifique políticas aprovadas mas ainda não implementadas como ausentes, em vez de apresentá-las como comportamento existente.

## Diagramas

- Escreva diagramas em linguagem clara, com textos curtos orientados ao caso de uso. Inclua somente detalhes técnicos indispensáveis para entender o comportamento, sem apresentar classes, tabelas, serviços, configurações ou mecanismos internos como elementos do fluxo de negócio.
- Ao padronizar diagramas gerados automaticamente, não altere os identificados como construídos manualmente pelo time; limite a mudança ao escopo solicitado.
- Em diagramas backend, diferencie comandos de consultas simples de listagem. Para listagens simples, não crie blocos de regras de negócio ou informações de consulta: numere parâmetros aceitos pela rota no bloco de filtros (`FC1`, `FC2`...) e os dados de domínio retornados no bloco de retorno (`R1`, `R2`...). Confirme rota e tipo de retorno; não invente filtros ou campos, não liste campos técnicos como IDs e inclua somente falhas técnicas pertinentes.
- Em fluxos com regras de negócio, numere as regras como `RN1`, `RN2`... em sequência, com uma linha em branco entre elas. Associe recusas e falhas às regras envolvidas quando fizer sentido.
- Nesses fluxos, numere informações de consulta como `IC1`, `IC2`... em sequência, com uma linha em branco entre elas; indique abaixo de cada informação as regras que a utilizam. Inclua somente dados externos ao comando necessários para aplicar regras, não parâmetros da requisição, normalizações ou cálculos locais.
