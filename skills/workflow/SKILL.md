---
name: workflow
description: Fluxo de desenvolvimento obrigatório (escopo, cenários derivados do requisito, menor alteração, testes e docs, relato). Use SEMPRE antes de implementar qualquer feature, correção, refatoração ou mudança de comportamento em código, inclusive pequenas.
---

# Fluxo de desenvolvimento

1. Entenda o escopo e examine a implementação, os testes, a configuração e a documentação relevantes.
2. Derive do requisito os cenários de sucesso, recusas e efeitos que não devem ocorrer; não os infira da implementação existente.
3. Identifique a arquitetura e os padrões já adotados. Implemente a menor alteração que atenda ao requisito sem modificar contratos ou comportamentos não solicitados.
4. Ao tocar no código, observe code smells como sinais para investigar, não como violações automáticas. Exemplos: método longo com etapas distintas; classe com responsabilidades sem coesão; blocos duplicados que mudam juntos; muitos parâmetros que sempre viajam juntos; condicionais repetidas para o mesmo tipo; cadeia longa de getters; código morto; abstração ou generalidade sem segundo uso real. Consulte [Code smells](../../docs/code-smells.md) para sinais e opções de refatoração.
5. Corrija um smell próximo somente quando a melhoria for local, de baixo risco e ajudar diretamente a mudança. Não amplie uma tarefa pequena em refatoração transversal: deixe melhorias independentes para outra alteração, salvo risco concreto de segurança, correção ou manutenção que justifique tratá-las agora.
6. Preserve comportamento durante refatorações e use testes existentes ou focais para verificar isso. Evite adicionar abstrações ou reorganizar arquivos só para eliminar um smell nominal.
7. Atualize os testes e a documentação diretamente afetados e execute as verificações pertinentes.
8. Informe arquivos alterados, decisões relevantes e verificações executadas; identifique claramente qualquer bloqueio ou incerteza restante.
