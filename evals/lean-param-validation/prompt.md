---
tags: [simplicity, java]
max_turns: 40
timeout_seconds: 600
allowed_tools: [Read, Glob, Grep, Skill, Write, Edit]
---

Validate the price calculation parameters: quantity between 1 and 1000 and discountPercent between 0 and 100. Invalid parameters must return 400. At the end, show the HTTP response for quantity=0.
