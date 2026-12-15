#!/usr/bin/env bash
# Installs graybeard for GitHub Copilot.
#   scripts/install-copilot.sh            -> skills into ~/.copilot/skills
#   scripts/install-copilot.sh <project>  -> also copies general instructions, agents and prompts into <project>/.github
set -euo pipefail
root="$(cd "$(dirname "$0")/.." && pwd)"

mkdir -p ~/.copilot/skills
cp -r "$root"/skills/* ~/.copilot/skills/
echo "skills -> ~/.copilot/skills"

[ $# -eq 0 ] && exit 0
gh="$1/.github"
mkdir -p "$gh/agents" "$gh/prompts"

# Never overwrites project files; existing ones are listed to merge by hand
copy() { if [ -e "$2" ]; then echo "already exists (unchanged): $2"; else cp "$1" "$2"; echo "-> $2"; fi; }
copy "$root/hooks/general.md" "$gh/copilot-instructions.md"
for f in "$root"/copilot/agents/*;  do copy "$f" "$gh/agents/$(basename "$f")";  done
for f in "$root"/copilot/prompts/*; do copy "$f" "$gh/prompts/$(basename "$f")"; done
