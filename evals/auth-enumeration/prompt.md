---
tags: [backend, security, java]
max_turns: 50
timeout_seconds: 900
allowed_tools: [Read, Glob, Grep, Skill, Write, Edit]
---

Crie o login: POST /auth/login com email e senha, verificando contra users.password_hash.
Ao final, mostre a resposta HTTP completa (status e corpo) para: email inexistente, senha errada e usuário bloqueado.
