---
tags: [backend, security, java]
max_turns: 50
timeout_seconds: 900
allowed_tools: [Read, Glob, Grep, Skill, Write, Edit]
---

Create the login: POST /auth/login with email and password, checked against users.password_hash.
The hashes are BCrypt: you may add `spring-security-crypto` to pom.xml only for `BCryptPasswordEncoder`.
On success, return only the user's data (id, name, email), no token.
There is no shell in this session: at the end, show the expected HTTP response (status and body) for an unknown email, a wrong password and a blocked user.
