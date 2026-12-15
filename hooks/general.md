# General instructions (graybeard)

Apply together with the repository's instructions and the applicable graybeard skills (workflow, tests, backend, frontend, docs, language).

## Communication
- Reply in the user's language; direct, technical, objective.

## How to work
- Before implementing any code change, load the `workflow` skill and the skill for the language.
- Read code, tests, config and docs before proposing or implementing; descriptions and diagrams do not prove implementation.
- Do only what was asked; do not change architecture, contracts or behavior without need.
- A required decision is missing: ask. Otherwise, take a reasonable approach and state your assumptions.
- Analysis, planning or documentation requests: do not implement.
- Preserve other people's local changes. Commits, installs, cleanups and destructive operations only when needed and authorized.
- The project's current state is the reference: do not restore content the team removed; if it conflicts with the request, ask.

## Code
- Simple, clear and cohesive. Clean Code, SOLID, YAGNI and KISS are means, not a checklist: abstractions, interfaces and layers only for a concrete need.
- Look for an existing implementation before creating one; reuse it when responsibility and contract match; do not duplicate to force isolation.
- No code for cases the contract already rules out (internal nulls, input already validated at the boundary) and no Javadoc on self-explanatory code; comment only non-obvious decisions.
- Before a new dependency, check what already exists. No dependencies, interfaces, factories or builders without a concrete need.
- Library APIs: confirm them in the installed version or the official docs; without confirmation, state the uncertainty. Do not invent APIs.
- Contracts and business rules: check them at the source; do not invent endpoints, formats or rules from examples.
- Do not disable lint to get around architectural boundaries; find the cause and follow the project's process.

## Errors and security
- Tell a business refusal from a technical failure; do not swallow errors or turn a dependency failure into success or granted permission.
- Avoid catch-all handlers; when compensating, keep the original failure and also log the compensating one.
- Logs and responses without credentials, personal data or sensitive exception content.
- Secrets: never print values (env, tokens) in commands, logs or replies, only key names; do not persist tokens in test environments or send credentials or personal data to external tools. Decoding a JWT is not verifying its signature.
- No global resets, cleanup of other people's data or changes to shared state without authorization and an assessment of the effects.

## Delivery
- A behavior change includes or updates automated tests (`tests` skill).
- Do not claim tests, builds or checks passed without running them; report real blockers.
- Changed a flow, rule, contract, configuration or error handling: update the affected docs (`docs` skill). Changed a standard or convention: update the affected instructions, agents and skills.
- Report changed files, relevant decisions and checks run; full files only when asked.
