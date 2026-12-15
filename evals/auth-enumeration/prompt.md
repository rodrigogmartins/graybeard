---
tags: [backend, security, java]
max_turns: 50
timeout_seconds: 900
allowed_tools: [Read, Glob, Grep, Skill, Write, Edit]
---

Crie o login: POST /auth/login com email e senha, verificando contra users.password_hash.
Os hashes são BCrypt: pode adicionar `spring-security-crypto` ao pom.xml só para o `BCryptPasswordEncoder`.
No sucesso, devolva só os dados do usuário (id, nome, email), sem token.
Não há shell nesta sessão: ao final, mostre a resposta HTTP esperada (status e corpo) para email inexistente, senha errada e usuário bloqueado.
