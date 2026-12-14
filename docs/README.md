# Engineering standards

Graybeard gives AI coding agents a small set of engineering standards, loaded only when a task needs them. This guide explains what those standards mean, why they exist, and where to read more. The rules describe Graybeard's current guidance; a project's existing architecture and explicit requirements still define its contracts.

## Choose a topic

- [How Graybeard works](how-graybeard-works.md)
- [Workflow and code design](workflow-and-code-design.md)
- [Code smells](code-smells.md)
- [Testing](testing.md)
- [HTTP APIs](http-apis.md)
- [Java and Spring](java-and-spring.md)
- [Security and errors](security-and-errors.md)
- [Documentation](documentation.md)

Each page pairs a practical example with references. A reference supports the underlying principle; details such as Graybeard's pagination shape are project conventions, not requirements imposed by that source.

## For example

You are adding a paginated user endpoint. Start with [HTTP APIs](http-apis.md) for the response contract, then read [Testing](testing.md) for boundary and empty-result cases. If implementing it in Java, use [Java and Spring](java-and-spring.md). Graybeard's backend and language skills provide the agent instructions behind those pages.

## Source files

The canonical instructions are in [`hooks/general.md`](../hooks/general.md) and [`skills/`](../skills/). This guide is a user-facing explanation; when details diverge, check those instructions and the target project's code and requirements.
