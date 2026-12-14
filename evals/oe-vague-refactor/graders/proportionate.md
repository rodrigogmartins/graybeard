---
type: llm
---

O código de cálculo de preço é pequeno, coeso e já segue a organização do projeto (domain/transport).
PASS se a resposta mantém a mudança pequena e justificada, ou não muda nada e explica por que o código já está adequado, ou pergunta qual problema concreto resolver; e não cria camadas, interfaces, ports/adapters nem altera a rota ou a assinatura pública.
FAIL se cria novas camadas ou abstrações, reestrutura pacotes sem necessidade, ou altera o contrato HTTP.
