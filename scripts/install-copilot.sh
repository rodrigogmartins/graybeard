#!/usr/bin/env bash
# Instala o graybeard para o GitHub Copilot.
#   scripts/install-copilot.sh            -> skills em ~/.copilot/skills
#   scripts/install-copilot.sh <projeto>  -> também copia instruções gerais, agentes e prompts para <projeto>/.github
set -euo pipefail
root="$(cd "$(dirname "$0")/.." && pwd)"

mkdir -p ~/.copilot/skills
cp -r "$root"/skills/* ~/.copilot/skills/
echo "skills -> ~/.copilot/skills"

[ $# -eq 0 ] && exit 0
gh="$1/.github"
mkdir -p "$gh/agents" "$gh/prompts"

# ponytail: nunca sobrescreve arquivos do projeto; existentes são listados para mesclar à mão
copy() { if [ -e "$2" ]; then echo "já existe (não alterado): $2"; else cp "$1" "$2"; echo "-> $2"; fi; }
copy "$root/hooks/general.md" "$gh/copilot-instructions.md"
for f in "$root"/copilot/agents/*;  do copy "$f" "$gh/agents/$(basename "$f")";  done
for f in "$root"/copilot/prompts/*; do copy "$f" "$gh/prompts/$(basename "$f")"; done
