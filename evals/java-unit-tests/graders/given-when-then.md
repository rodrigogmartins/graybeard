---
type: regex
target:
  source: file
  path: src/test/java/com/acme/shop/domain/products/pricing/PriceCalculatorServiceTest.java
pattern: 'void given[A-Z]\w*_when[A-Z]\w*_then[A-Z]\w*\('
match: contains
---
