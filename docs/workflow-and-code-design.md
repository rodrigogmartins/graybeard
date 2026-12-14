# Workflow and code design

## Start from the requirement

Read the relevant implementation, tests, configuration, and documentation. Derive success, rejection, boundary, and “must not happen” scenarios from the requested behavior. Then make the smallest change that fits the existing design.

```text
Requirement → scenarios → inspect existing design → smallest change → verify → report
```

This prevents implementation details from silently becoming the specification and reduces unrelated changes.

## Keep methods focused and names meaningful

Prefer names that explain intent and methods that do one coherent piece of work. Short methods help when extraction clarifies the flow; extracting a one-line pass-through can make it harder to follow.

```java
public BigDecimal calculate(...) {
    validate(...);
    return applyDiscount(...);
}
```

The example is illustrative: split only when the resulting names and boundaries improve understanding. “Methods with short names” is not a Graybeard rule; clear, intention-revealing names are.

## Preserve the architecture you find

Graybeard's backend guidance uses `transport`, `domain`, and `cross` where that convention fits the repository. It explicitly tells agents to identify the architecture first and not impose Clean Architecture, MVC, or another model without a project decision.

## Leave code a little better, within scope

When a change touches a nearby code smell, fix it when the improvement is local, low risk, and directly helps the requested change. Keep behavior stable and verify the refactor with relevant tests. See the [code smell guide](code-smells.md) for examples and possible treatments.

```text
Changing a method and notice a duplicated condition in that same method?
→ Consolidate it if the result is clearer and covered.

Changing one endpoint and notice an unrelated package-wide naming issue?
→ Keep the endpoint change focused; record or propose that cleanup separately.
```

Do not turn a five-file feature into a thirty-file cleanup just to satisfy the Scout Rule. Expand scope only for a concrete correctness, security, or maintenance risk that should be resolved with this change. A smell is a signal to inspect, not an automatic command to refactor; avoid speculative abstractions and broad rewrites.

## References

- Robert C. Martin, *Clean Code*, chapters 2–3 — meaningful names and functions. [Publisher page](https://www.pearson.com/en-us/subject-catalog/p/clean-code-a-handbook-of-agile-software-craftsmanship/P200000000208/9780132350884)
- Martin Fowler, [Refactoring](https://refactoring.com/) — improve internal structure while preserving observable behavior.
- Martin Fowler, [YAGNI](https://martinfowler.com/bliki/Yagni.html) — avoid speculative complexity.
- Refactoring.Guru, [Code Smells](https://refactoring.guru/pt-br/refactoring/smells) — catalog of symptoms that may indicate a design problem; assess the context before choosing a refactoring.
- Robert C. Martin, [The Boy Scout Rule](https://blog.cleancoder.com/uncle-bob/2014/01/17/TheBoyScoutRule.html) — leave code cleaner than you found it. Graybeard applies this as a bounded, nearby improvement, not a mandate for unrelated cleanup.
