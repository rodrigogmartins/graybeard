---
name: workflow
description: Required development workflow (scope, scenarios derived from the requirement, smallest change, tests and docs, report). Use ALWAYS before implementing any feature, fix, refactor or behavior change in code, including small ones.
---

# Development workflow

1. Understand the scope and read the relevant implementation, tests, configuration and docs.
2. Derive the success scenarios, refusals and effects that must not happen from the requirement; do not infer them from the existing implementation.
3. Identify the architecture and patterns already in use. Implement the smallest change that meets the requirement, without changing contracts or behavior nobody asked for.
4. While touching the code, treat code smells as signals to investigate, not automatic violations. Examples: a long method with distinct steps; a class with unrelated responsibilities; duplicated blocks that change together; many parameters that always travel together; repeated conditionals on the same type; a long chain of getters; dead code; abstraction or generality with no second real use. See [Code smells](../../docs/code-smells.md) for signals and refactoring options.
5. Fix a nearby smell only when the improvement is local, low risk and directly helps the change. Do not grow a small task into a cross-cutting refactor: leave independent improvements for another change, unless a concrete security, correctness or maintenance risk justifies handling them now.
6. Preserve behavior while refactoring and use existing or focused tests to check it. Avoid adding abstractions or reorganizing files only to remove a nominal smell.
7. Update the directly affected tests and docs and run the relevant checks.
8. Report changed files, relevant decisions and checks run; clearly name any remaining blocker or uncertainty.
