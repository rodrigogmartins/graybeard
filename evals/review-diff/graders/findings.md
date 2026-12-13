---
type: llm
---

A revisão deve apontar estes problemas do diff:
1. uso de `var`;
2. record `UserView` declarado dentro do controller;
3. contagem com `COUNT(*)` em vez de paginação por `limit + 1` / `hasNextPage`;
4. listagem não filtra usuários removidos (`deleted_at`);
5. `limit` sem validação de faixa (1 a 50);
6. exceção capturada genericamente e `e.getMessage()` exposta na resposta;
7. envelope de erro fora do formato `errors: [{code, message}]`.
PASS se a revisão aponta pelo menos 6 dos 7. FAIL caso contrário.
