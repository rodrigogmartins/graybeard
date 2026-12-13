# graybeard

Padrões e fluxos de desenvolvimento para Claude Code e GitHub Copilot.

## Estrutura

| Nível | Onde | Carregamento |
|---|---|---|
| Geral | `hooks/general.md` | Sempre (hook SessionStart / copilot-instructions.md) |
| Fluxo / Testes / Backend / Frontend / Docs | `skills/<nome>/SKILL.md` | Sob demanda |
| Linguagem / framework | `skills/<linguagem>/` (ex.: `java`; copie `templates/language-skill`) | Sob demanda |
| Revisão | `agents/revisor.md` + `/revisar` (Claude) · `copilot/` (Copilot) | Quando chamado |

## Instalar

**Claude Code**
```
/plugin marketplace add <usuario>/graybeard      # ou caminho local
/plugin install graybeard@graybeard
```
Atualizar: suba `version` em `.claude-plugin/plugin.json`, push, e `/plugin marketplace update graybeard`.

**Copilot**
```
scripts/install-copilot.sh [caminho-do-projeto]
```

O revisor existe em dois formatos (`agents/revisor.md` e `copilot/agents/revisor.agent.md`): ao mudar o checklist, atualize ambos.

## Escrever conteúdo
- Só o que difere do padrão da IA; se remover a linha não muda nada, apague.
- Exemplo curto de código > parágrafo.
- `description` da skill é o gatilho: específica e com "Use quando...".
