---
name: java
description: Java/Spring Boot/Maven standards - packages by domain and use case, no var, records/DTOs/enums in their own files, NamedParameterJdbcTemplate, RestClient, JUnit 5/Mockito/AssertJ tests named givenX_whenY_thenZ. Use when writing, reviewing or testing Java code (*.java) or Spring configuration (pom.xml, application.yaml).
---

# Java guidelines

They complement the general instructions, the backend skill and each
project's own instructions. The architectural model and the boundaries
between layers are defined by the project. Do not assume all Java code
must follow a specific architecture.

## Code and organization

In server code, also load the `backend` skill.

- Use clear names, explicit types and small methods with one responsibility. Do not use `var` in new or changed code.
- Keep public use-case methods as short orchestrators. Extract logic into private methods when it reads better; do not extract mere pass-throughs or trivial operations.
- Organize `domain` first by business domain, then by use case. Each use case keeps its services, types, repositories, interfaces and other exclusive components in its own package or in cohesive subpackages. Do not copy an existing layout that goes against this standard.
- When a use-case package holds a secondary operation with its own responsibility, put that operation's exclusive components in a subpackage named after the action or flow; keep only the main case's components and the shared ones in the parent package. Do not create subpackages just to split files with no cohesion.
- Expose each use case through a service with one public operation that represents the action; keep internal steps private when extracting them reads better. Do not create private methods that only forward the call, and do not split operations artificially when they are the same use case.
- Components shared by use cases belong to the smallest domain that owns them; cross-cutting concepts with no owning domain belong to `cross`, in specific packages such as `cross.pagination`. Do not duplicate rules, models or repositories to force isolation.
- Connect use cases through their services and public contracts, without coupling consumers to another use case's internals. When shared dependencies already exist, weigh their responsibility before moving them or creating abstractions.
- Keep exceptions in the `exceptions` package of the smallest owning domain or use case; distinct exceptions are not merged just because their names match. Organize tests and docs by the same domain and use case, respecting tests that span more than one flow.
- Declare records, DTOs and enums in their own files, in the matching domain or use-case package. Do not declare these types inside controllers, services, repositories, clients, handlers or other models, even when private or used in one place.
- When delegating work to agents, state the rule of keeping records, DTOs and enums in their own files and check it before delivery.
- Before moving components, check consumers, visibility, contracts, transactions, framework configuration, tests and docs. Preserve behavior and avoid generic packages such as `utils` or `common`.
- Do not keep generic management packages (`management`) to group independent actions. When splitting a service, update consumers and split the tests by use case; truly cross-cutting scenarios stay in the owning domain, under a name that describes the flow.

## Stack and persistence

- Use Java 21, Spring Boot and Maven; respect the versions actually set in `pom.xml`.
- Use `NamedParameterJdbcTemplate` and named parameters for SQL, following the existing pattern.
- Check the schema and the actual provisioning mechanism before changing SQL. Do not assume a migrations tool without confirming it in the repository.
- Do not delete or rewrite applied scripts or migrations, or recreate databases, without weighing history, data and environment.
- Preserve constraints, field limits, normalization and uniqueness rules.
- Use Lombok and `RestClient` following the existing patterns. Respect qualifiers, timeouts and specific clients.
- Runtime configuration belongs in `application.yaml` and properties classes. Required configuration must keep failing at startup when missing or invalid.
- The application's own configuration always uses `@ConfigurationProperties` with a record, one class per prefix or feature (not one per property), even for a single property. Validate in the compact constructor, or with `@Validated` when `spring-boot-starter-validation` is already present. `@Value` only for SpEL expressions or in tests.
- Do not reintroduce insecure default credentials.
- Before adding dependencies, check the existing `pom.xml`, Java and Spring. Do not add interfaces, factories, builders or layers without a concrete need.

## Java tests

Also load the `tests` skill (general testing rules).

- Use JUnit 5, Mockito and AssertJ when the project already has them. Unit tests make no real calls to the network, database or external services.
- Use `givenCondition_whenAction_thenExpectedResult` names and `// Arrange`, `// Act`, `// Assert` sections, following the project's pattern. Declare types explicitly.
- Add integration tests for rules and edge cases involving persistence, atomicity or integration between layers. Use the existing test tools and profiles.
- In integration tests, check transactions and Spring startup, as well as the use case's results.
- On structural changes, run the available architecture checks and the tests of affected consumers.
