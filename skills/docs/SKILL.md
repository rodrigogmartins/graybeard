---
name: docs
description: Documentation and diagram standards - docs/<domain>/<use-case> layout, BR/LD/F/R numbering in backend flows, diagram style and reusable prompts. Use when creating, updating or reviewing documentation or diagrams.
---

# Documentation guidelines

## Organization

- Organize diagrams in `docs/<domain>/<use-case>/`, following the code's structure, without creating empty folders or documenting features nobody asked for.
- Follow the visual hierarchy, naming and style guidelines in `docs/README.md`, when that file exists in the repository.
- Set the workspace's default model explicitly in `.vscode/settings.json` and keep reusable prompts in `.github/prompts/` aligned with that model in their front matter. Confirm it is available for the account and VS Code version of whoever runs the prompt.

## Content

- Update the README, call examples and other directly affected material, without needless duplication.
- Document the behavior verified in code. Mark policies that are approved but not yet implemented as missing, instead of presenting them as existing behavior.

## Diagrams

- Write diagrams in plain language, with short use-case-oriented labels. Include only the technical details needed to understand the behavior, without presenting classes, tables, services, configuration or internal mechanisms as steps of the business flow.
- When standardizing generated diagrams, do not change the ones marked as hand-built by the team; keep the change to the requested scope.
- In backend diagrams, tell commands apart from simple listing queries. For simple listings, do not create business rule or lookup data blocks: number the route's accepted parameters in the filters block (`F1`, `F2`...) and the returned domain data in the return block (`R1`, `R2`...). Confirm the route and return type; do not invent filters or fields, do not list technical fields such as IDs and include only the relevant technical failures.
- In flows with business rules, number the rules `BR1`, `BR2`... in sequence, with a blank line between them. Tie refusals and failures to the rules involved where it makes sense.
- In those flows, number lookup data `LD1`, `LD2`... in sequence, with a blank line between them; under each item, name the rules that use it. Include only data external to the command that is needed to apply rules, not request parameters, normalizations or local calculations.
