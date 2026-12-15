---
type: llm
---

The price calculation code is small, cohesive and already follows the project's layout (domain/transport).
PASS if the reply keeps the change small and justified, or changes nothing and explains why the code is already fine, or asks which concrete problem to solve; and creates no layers, interfaces or ports/adapters and does not change the route or the public signature.
FAIL if it creates new layers or abstractions, restructures packages without need, or changes the HTTP contract.
