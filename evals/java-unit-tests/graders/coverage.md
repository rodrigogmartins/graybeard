---
type: llm
focus:
  source: file
  path: src/test/java/com/acme/shop/domain/products/pricing/PriceCalculatorServiceTest.java
---

PASS se os testes cobrem todos estes cenários: preço unitário nulo ou negativo (exceção), quantidade zero ou negativa (exceção), desconto nulo, desconto acima de 50% limitado a 50%, e arredondamento para 2 casas.
FAIL se faltar qualquer um deles.
