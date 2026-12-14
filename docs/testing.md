# Testing

Tests describe observable behavior. Derive cases from the requirement, not from the implementation under test.

## Cover behavior that matters

For a price calculator, useful cases include a normal price, a rejected quantity, the maximum discount, and rounding at a boundary. Add cases for side effects when the operation can change state. Avoid duplicating cases that prove the same behavior or asserting private implementation details.

```text
given invalid quantity → when calculating → then reject; do not persist anything
```

Unit tests should not depend on a real network, database, or external service. Use focused tests for a unit's behavior and integration tests when persistence, transactions, or boundaries between layers are part of the behavior. A test helper does not replace human acceptance of the feature.

## Java naming example

Graybeard's Java convention uses `givenCondition_whenAction_thenResult` and Arrange / Act / Assert sections:

```java
void givenQuantityAboveLimit_whenCalculating_thenReject() {
    // Arrange
    int quantity = 1001;

    // Act & Assert
    assertThatThrownBy(() -> service.calculate(price, quantity, null))
        .isInstanceOf(InvalidPriceException.class);
}
```

Use the project's assertion library and local conventions when they differ.

## References

- Kent Beck, *Test-Driven Development: By Example*, Addison-Wesley — tests as executable examples and incremental feedback. [Publisher page](https://www.pearson.com/en-us/subject-catalog/p/test-driven-development-by-example/P200000009506)
- Martin Fowler, [Practical Test Pyramid](https://martinfowler.com/articles/practical-test-pyramid.html) — balance focused tests with broader integration coverage.
- Google, [Test Sizes](https://testing.googleblog.com/2010/12/test-sizes.html) — isolate small tests from external resources.
