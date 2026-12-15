---
name: tests
description: Language-independent testing standards - scenarios derived from the requirement, coverage of success/failure/limits/side effects, focused tests vs journeys, setup tools, verification scope. Use when writing, changing, reviewing or running tests.
---

# Tests and validation

- Every behavior change includes or updates the relevant automated tests.
- Unit tests do not depend on a real network, database or external service.
- Cover success, failures, limits, missing or empty data and relevant side effects, without redundant tests or tests coupled to needless internal details.
- Before implementing, list examples of success, refusals and effects that must not happen. Derive expectations from the reviewed requirement, not from the implementation or tests written for it.
- Separate focused tests from full journeys: automate only the focused test's preconditions and name the shortcuts and steps not exercised.
- Test setup and inspection tools, including the absence of side effects when preconditions are invalid. Helper scripts and automated tests do not replace human acceptance.
- In test and setup tools, report missing or invalid preconditions explicitly; do not rely only on silently cancelling a request, and do not allow side effects when setup fails.
- Run the smallest set of checks that covers the change and widen it when the results justify it.
- On structural changes, run the available architecture checks and the tests of affected consumers.
