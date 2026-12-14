# How Graybeard works

Graybeard is a set of development standards for AI coding agents. It is organized as skills so relevant guidance can be loaded for the task at hand instead of putting every rule into every conversation.

```text
Every session       → general guidance
Before code changes → workflow
Writing or checking tests → tests
Server/API work     → backend
UI work             → frontend
Docs and diagrams   → docs
Language-specific work → the matching language skill
Review request      → reviewer
```

The skill instructions are the operational source; this guide explains them for people. They are not a universal architecture prescription. Agents should inspect the repository, preserve its established design, and make the smallest change that meets the request.

## References

- [Agent Skills specification](https://agentskills.io/) — format for reusable, discoverable agent instructions.
- [YAGNI, Martin Fowler](https://martinfowler.com/bliki/Yagni.html) — add capabilities when a concrete need calls for them.
- [KISS principle, The Pragmatic Programmer (publisher)](https://pragprog.com/titles/tpp20/the-pragmatic-programmer-20th-anniversary-edition/) — keep solutions understandable and proportionate.
