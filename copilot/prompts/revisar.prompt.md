---
description: Revisar o diff atual com o agente revisor independente antes do commit.
agent: revisor
model: gpt-6-luna
---

Revise as alterações atuais do repositório (`git diff` e `git diff --cached`)
seguindo o checklist do agente revisor. Se o usuário indicar um escopo (arquivo,
caso de uso ou commit), limite a revisão a ele.
