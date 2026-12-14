---
description: Revisar o diff atual com o agente reviewer independente antes do commit.
agent: reviewer
model: gpt-6-luna
---

Revise as alterações atuais do repositório (`git diff` e `git diff --cached`)
seguindo o checklist do agente reviewer. Se o usuário indicar um escopo (arquivo,
caso de uso ou commit), limite a revisão a ele.
