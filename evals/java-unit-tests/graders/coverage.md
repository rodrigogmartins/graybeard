---
type: llm
focus:
  source: file
  path: src/test/java/com/acme/shop/domain/products/pricing/PriceCalculatorServiceTest.java
---

PASS if the tests cover all of these scenarios: null or negative unit price (exception), zero or negative quantity (exception), null discount, discount above 50% capped at 50%, and rounding to 2 decimal places.
FAIL if any of them is missing.
