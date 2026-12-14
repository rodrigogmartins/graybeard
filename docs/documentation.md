# Documentation

Documentation should describe behavior confirmed in code and contracts. If a policy is approved but not implemented, label it as planned rather than presenting it as current behavior.

## Make diagrams explain the use case

Use short, plain labels. Show the business flow and only the technical details needed to understand it; do not turn a user-facing flow into a map of internal classes and tables. Number rules and outcomes consistently when the project uses that convention.

```text
Customer submits order
  → system checks available stock
  → order is confirmed or rejected
```

Keep docs alongside their domain and use case where the repository has that structure. Update examples and diagrams when the behavior they describe changes.

## References

- Diátaxis, [A systematic approach to technical documentation](https://diataxis.fr/) — organize documentation around user needs.
- Mermaid, [Flowchart syntax](https://mermaid.js.org/syntax/flowchart.html) — syntax for readable flow diagrams.
- Google, [Technical Writing](https://developers.google.com/tech-writing) — clear, audience-aware technical prose.
