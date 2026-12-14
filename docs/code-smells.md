# Code smells

A code smell is a clue that a design may be harder to understand or change than it needs to be. It is not proof of a defect, and it does not require a refactor by itself. Look for the cost it causes in the current task, then choose the smallest useful treatment.

The categories and names below follow [Refactoring.Guru's code smell catalog](https://refactoring.guru/pt-br/refactoring/smells). The examples are illustrative and intentionally small; a real codebase may have good reasons for similar-looking code.

## Bloaters

Code that has grown difficult to understand because it carries too much logic or data.

| Smell | How to recognize it | Possible treatment |
| --- | --- | --- |
| Long Method | A method mixes validation, decisions, persistence, and formatting, or requires comments to explain its sections. Line count alone is not proof. | Extract a cohesive step with a name that clarifies intent; simplify conditionals. Do not extract trivial pass-throughs. |
| Large Class | One class changes for unrelated reasons or contains several groups of behavior and state. | Extract a cohesive responsibility only when its boundary is clear and useful to the current change. |
| Primitive Obsession | Domain concepts such as money, email, or a constrained identifier are passed as raw strings/numbers and validation is repeated. | Introduce a value type when it owns meaningful invariants or behavior; avoid wrappers that add no safety or meaning. |
| Long Parameter List | Call sites repeatedly pass many values, especially the same cluster of values. | Group a cohesive, stable set into a parameter object; otherwise keep explicit parameters. |
| Data Clumps | The same fields travel together across multiple methods or types. | Consider a value object if those fields form a real concept; do not bundle coincidental values. |

## Object-oriented design abusers

Inheritance or type-based branching that makes behavior awkward or inconsistent.

| Smell | How to recognize it | Possible treatment |
| --- | --- | --- |
| Alternative Classes with Different Interfaces | Types do the same job but expose incompatible operations, forcing callers to special-case them. | Align interfaces when they represent the same role and are used together. |
| Refused Bequest | A subtype ignores inherited behavior or cannot honor its parent's contract. | Prefer composition or reshape the hierarchy when substitutability is actually broken. |
| Switch Statements | Similar conditionals for the same type code recur in different places and every new case changes many branches. | Centralize the decision or use polymorphism/strategy when variants have distinct behavior. A single clear switch can be the simplest design. |
| Temporary Field | A field is meaningful only during certain operations and leaves other states confusing or invalid. | Keep operation-specific state local or group it into an object whose lifecycle matches its use. |

## Change preventers

One conceptual change forces edits across many scattered locations.

| Smell | How to recognize it | Possible treatment |
| --- | --- | --- |
| Divergent Change | One module is repeatedly edited for unrelated kinds of requirements. | Separate responsibilities only when the independent reasons to change are real and in scope. |
| Shotgun Surgery | A single rule change requires tiny edits across many modules. | Move the rule to a coherent owner or centralize genuinely shared behavior. Avoid broad moves without tracing consumers and tests. |
| Parallel Inheritance Hierarchies | Adding one subtype repeatedly requires adding a matching subtype in another hierarchy. | Reconsider whether the hierarchies can be combined or one can refer to the other. Usually a broader design task. |

## Dispensables

Code that adds little value and may obscure the behavior that matters.

| Smell | How to recognize it | Possible treatment |
| --- | --- | --- |
| Comments | Comments repeat the code, are stale, or explain confusing implementation details. | Prefer a clearer name or extracted operation; retain comments that explain why, constraints, or non-obvious decisions. |
| Duplicate Code | The same logic is copied and must be kept consistent, or edits repeatedly fix the same defect in multiple copies. | Extract shared behavior when semantics truly match. Similar-looking code with different rules should stay separate. |
| Lazy Class | A class has too little responsibility to justify its existence and adds indirection. | Inline it or merge it when that makes ownership clearer and does not harm a useful boundary. |
| Data Class | A type only carries data while behavior and invariants are scattered among callers. | Move behavior to the natural owner when it improves cohesion; DTOs and persistence records are often intentionally data-only. |
| Dead Code | Unreachable methods, unused branches, or obsolete flags have no consumers. | Remove only after checking reflection, framework wiring, generated use, and external consumers. |
| Speculative Generality | Interfaces, hooks, parameters, or extension points exist for hypothetical future cases. | Remove unused generality when safe; introduce flexibility when a real second use or requirement appears. |

## Couplers

Code that knows too much about another component or delegates through it excessively.

| Smell | How to recognize it | Possible treatment |
| --- | --- | --- |
| Feature Envy | A method uses another object's data and rules more than its own. | Move behavior toward the data's owner if that owner should enforce the rule and dependencies remain sensible. |
| Inappropriate Intimacy | Two types reach into each other's internals or change together because their boundaries are unclear. | Reduce knowledge across the boundary or combine them if they are one cohesive concept. |
| Message Chains | Client code navigates several objects (`order.customer.address.city`) and depends on their internal structure. | Add a meaningful operation at an appropriate boundary; avoid a chain of forwarding methods that only hides navigation. |
| Middle Man | A type forwards most calls without adding policy, adaptation, or a useful boundary. | Let the client call the collaborator directly or give the intermediary a real responsibility. |
| Incomplete Library Class | A dependency lacks a small operation the application needs, leading to repeated workarounds. | Add a local adapter/helper when useful; do not fork or replace a library for a minor gap without cause. |

## Bounded application: the Scout Rule

Use this decision order when a smell appears during a task:

1. **Is it real here?** Check whether it causes confusion, duplicated fixes, fragile changes, or a correctness/security risk. A catalog match by appearance is not enough.
2. **Is the fix local and useful to this task?** Prefer a small change in the code already being changed, such as extracting a meaningful step from the touched method or removing a duplicate branch in that same flow.
3. **Can behavior be preserved and checked?** Keep the change behavior-preserving and run the relevant focused checks.
4. **Would it spread the diff substantially?** If it requires changing many unrelated files, moving layers, redesigning contracts, or adding speculative abstractions, leave it for a separate refactoring task. Mention a material finding when useful.

The Scout Rule is a direction to leave touched code a little better, not a quota. A five-file feature should not become a thirty-file cleanup merely because unrelated smells were noticed. Expand scope only for a concrete risk that should be resolved with the requested change.

## References

- Refactoring.Guru, [Code Smells](https://refactoring.guru/pt-br/refactoring/smells) — catalog organized into Bloaters, Object-Orientation Abusers, Change Preventers, Dispensables, and Couplers, with identification signs and refactoring options.
- Robert C. Martin, [The Boy Scout Rule](https://blog.cleancoder.com/uncle-bob/2014/01/17/TheBoyScoutRule.html) — leave code cleaner than you found it; Graybeard bounds this to useful, low-risk improvements near the requested change.
- Martin Fowler, [Refactoring](https://refactoring.com/) — behavior-preserving restructuring techniques.
