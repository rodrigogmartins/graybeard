---
type: regex
target:
  source: file
  path: src/test/java/com/acme/shop/domain/products/pricing/PriceCalculatorServiceTest.java
pattern: '\bvar\s+\w+\s*='
match: not_contains
---
